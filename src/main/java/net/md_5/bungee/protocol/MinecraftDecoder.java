package net.md_5.bungee.protocol;

import dev._2lstudios.flamecord.FlameCord;
import dev._2lstudios.flamecord.antibot.check.PacketsCheck;
import dev._2lstudios.flamecord.enums.PacketsCheckResult;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.netty.util.AttributeKey;
import java.util.List;
import lombok.Generated;

public class MinecraftDecoder extends MessageToMessageDecoder<ByteBuf> {
   public static final AttributeKey<String> LAST_DECODE_FAILED_PACKET = AttributeKey.valueOf("waterfall-last-decode-failed-packet");
   private Protocol protocol;
   private final boolean server;
   private int protocolVersion;
   private boolean copyBuffer;
   private boolean supportsForge = false;
   public static final boolean DEBUG = Boolean.getBoolean("waterfall.packet-decode-logging");
   private static final CorruptedFrameException PACKET_LENGTH_OVERSIZED = new CorruptedFrameException("A packet could not be decoded because it was too large. For more information, launch Waterfall with -Dwaterfall.packet-decode-logging=true");
   private static final CorruptedFrameException PACKET_LENGTH_UNDERSIZED = new CorruptedFrameException("A packet could not be decoded because it was smaller than allowed. For more information, launch Waterfall with -Dwaterfall.packet-decode-logging=true");
   private static final BadPacketException PACKET_NOT_READ_TO_END = new BadPacketException("Couldn't read all bytes from a packet. For more information, launch Waterfall with -Dwaterfall.packet-decode-logging=true");

   public MinecraftDecoder(Protocol protocol, boolean server, int protocolVersion) {
      this.protocol = protocol;
      this.server = server;
      this.protocolVersion = protocolVersion;
      this.copyBuffer = shouldCopyBuffer(protocol, protocolVersion);
   }

   @Override
   protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
      if (!ctx.channel().isActive() || !in.isReadable()) {
         return;
      }

      ctx.channel().attr(LAST_DECODE_FAILED_PACKET).set(null);
      Protocol.DirectionData direction = this.server ? this.protocol.TO_SERVER : this.protocol.TO_CLIENT;
      ByteBuf slice = in.retainedSlice();
      if (direction == this.protocol.TO_SERVER) {
         int readableBytes = in.readableBytes();
         int capacity = in.capacity();
         if (readableBytes > 2097152) {
            throw new FastDecoderException("Error decoding packet with too many readableBytes: " + readableBytes);
         }

         if (capacity > 2097152) {
            throw new FastDecoderException("Error decoding packet with too big capacity: " + capacity);
         }
      }

      if (direction == this.protocol.TO_SERVER) {
         PacketsCheck packetsCheck = FlameCord.getInstance().getCheckManager().getPacketsCheck();
         PacketsCheckResult result = packetsCheck.check(ctx.channel().remoteAddress(), in);
         switch (result) {
            case KICK:
               packetsCheck.getData(ctx.channel().remoteAddress()).printKick();
               in.skipBytes(in.readableBytes());
               ctx.close();
               return;
            case CANCEL:
               packetsCheck.getData(ctx.channel().remoteAddress()).printCancel();
               in.skipBytes(in.readableBytes());
               return;
         }
      }

      Object packetTypeInfo = null;
      boolean decodeSuccessful = false;

      try {
         int readable = in.readableBytes();
         if (readable == 0 && !this.server) {
            return;
         }

         int packetId = DefinedPacket.readVarInt(in);
         packetTypeInfo = packetId;
         if (packetId < 0 || packetId > Protocol.MAX_PACKET_ID) {
            throw new FastDecoderException("[" + ctx.channel().remoteAddress()
                  + "] <-> MinecraftDecoder received invalid packet #1, id " + packetId);
         }

         DefinedPacket packet = direction.createPacket(packetId, this.protocolVersion, this.supportsForge);
         if (packet != null) {
            packetTypeInfo = packet.getClass();
            ctx.channel().attr(LAST_DECODE_FAILED_PACKET).set(packet.getClass().getSimpleName());
            this.doLengthSanityChecks(in, packet, direction.getDirection(), packetId);
            packet.read(in, this.protocol, direction.getDirection(), this.protocolVersion);
            if (in.isReadable()) {
               if (!DEBUG) {
                  throw PACKET_NOT_READ_TO_END;
               }

               throw new BadPacketException("Packet " + this.protocol + ":" + direction.getDirection()
                     + "/" + packetId + " (" + packet.getClass().getSimpleName()
                     + ") larger than expected, extra bytes: " + in.readableBytes());
            }
         } else {
            in.skipBytes(in.readableBytes());
         }

         out.add(new PacketWrapper(packet, slice, this.protocol));
         slice = null;
         decodeSuccessful = true;
      } catch (BadPacketException | IndexOutOfBoundsException e) {
         if (!DEBUG) {
            throw e;
         }

         throw new FastDecoderException("Error decoding packet " + getPacketTypeString(packetTypeInfo)
               + " with contents:\n" + ByteBufUtil.prettyHexDump(slice), e, getPacketClassName(packetTypeInfo));
      } catch (Exception e) {
         if (!DEBUG) {
            throw e;
         }

         throw new FastDecoderException("Error decoding packet " + getPacketTypeString(packetTypeInfo)
               + " with contents:\n" + ByteBufUtil.prettyHexDump(slice), e, getPacketClassName(packetTypeInfo));
      } finally {
         if (decodeSuccessful) {
            ctx.channel().attr(LAST_DECODE_FAILED_PACKET).set(null);
         }

         if (slice != null) {
            slice.release();
         }
      }
   }

   public void setProtocol(Protocol protocol) {
      this.protocol = protocol;
      this.copyBuffer = shouldCopyBuffer(protocol, this.protocolVersion);
   }

   private static boolean shouldCopyBuffer(Protocol protocol, int protocolVersion) {
      return protocol == Protocol.GAME && protocolVersion < 764;
   }

   private static String getPacketTypeString(Object packetTypeInfo) {
      if (packetTypeInfo instanceof Integer) {
         return "id " + Integer.toHexString((Integer)packetTypeInfo);
      } else {
         return packetTypeInfo instanceof Class ? "class " + ((Class)packetTypeInfo).getSimpleName() : "unknown";
      }
   }

   private static String getPacketClassName(Object packetTypeInfo) {
      return packetTypeInfo instanceof Class ? ((Class)packetTypeInfo).getSimpleName() : null;
   }

   private void doLengthSanityChecks(ByteBuf buf, DefinedPacket packet, ProtocolConstants.Direction direction, int packetId) throws Exception {
      int expectedMinLen = packet.expectedMinLength(buf, direction, this.protocolVersion);
      int expectedMaxLen = packet.expectedMaxLength(buf, direction, this.protocolVersion);
      if (expectedMaxLen != -1 && buf.readableBytes() > expectedMaxLen) {
         throw this.handleOverflow(packet, expectedMaxLen, buf.readableBytes(), packetId);
      } else if (buf.readableBytes() < expectedMinLen) {
         throw this.handleUnderflow(packet, expectedMaxLen, buf.readableBytes(), packetId);
      }
   }

   private Exception handleOverflow(DefinedPacket packet, int expected, int actual, int packetId) {
      if (DEBUG) {
         throw new CorruptedFrameException("Packet " + String.valueOf(packet.getClass()) + " " + packetId + " Protocol " + this.protocolVersion + " was too big (expected " + expected + " bytes, got " + actual + " bytes)");
      } else {
         return PACKET_LENGTH_OVERSIZED;
      }
   }

   private Exception handleUnderflow(DefinedPacket packet, int expected, int actual, int packetId) {
      if (DEBUG) {
         throw new CorruptedFrameException("Packet " + String.valueOf(packet.getClass()) + " " + packetId + " Protocol " + this.protocolVersion + " was too small (expected " + expected + " bytes, got " + actual + " bytes)");
      } else {
         return PACKET_LENGTH_UNDERSIZED;
      }
   }

   @Generated
   public MinecraftDecoder(Protocol protocol, boolean server, int protocolVersion, boolean copyBuffer, boolean supportsForge) {
      this.protocol = protocol;
      this.server = server;
      this.protocolVersion = protocolVersion;
      this.copyBuffer = copyBuffer;
      this.supportsForge = supportsForge;
   }

   @Generated
   public Protocol getProtocol() {
      return this.protocol;
   }

   @Generated
   public void setProtocolVersion(int protocolVersion) {
      this.protocolVersion = protocolVersion;
   }

   @Generated
   public void setSupportsForge(boolean supportsForge) {
      this.supportsForge = supportsForge;
   }
}
