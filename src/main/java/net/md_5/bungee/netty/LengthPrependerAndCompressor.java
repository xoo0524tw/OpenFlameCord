package net.md_5.bungee.netty;

import com.arkflame.flamecord.natives.Natives;
import com.arkflame.flamecord.natives.compress.Compressor;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.io.IOException;
import java.util.List;
import lombok.Generated;
import net.md_5.bungee.protocol.DefinedPacket;

public class LengthPrependerAndCompressor extends MessageToMessageEncoder<ByteBuf> {
   private static final byte MAX_SUPPORTED_VARINT_LENGTH_LEN = 4;
   private static final byte FLAG_COMPRESS = 1;
   private static final byte FLAG_COMPOSE = 2;
   private static final byte FLAG_TWO_BUFFERS = 4;
   private Compressor compressor = null;
   private int threshold = 256;
   private int level = 6;
   private byte flags = 2;

   public LengthPrependerAndCompressor(boolean compose, boolean twoBuffers) {
      this.setCompose(compose);
      this.setTwoBuffers(twoBuffers);
   }

   protected void encode(ChannelHandlerContext ctx, ByteBuf msg, List<Object> out) throws Exception {
      int oldBodyLen = msg.readableBytes();
      byte flags = this.flags;
      if ((flags & 1) != 0) {
         if (oldBodyLen < this.threshold) {
            byte lengthLen = varintSize(oldBodyLen + 1);
            if ((flags & 4) != 0) {
               ByteBuf lenBuf = ctx.alloc().directBuffer(lengthLen);
               DefinedPacket.writeVarInt(oldBodyLen + 1, lenBuf);
               lenBuf.writeByte(0);
               out.add(lenBuf);
               out.add(msg.retain());
            } else if ((flags & 2) != 0) {
               ByteBuf pre = ctx.alloc().directBuffer(lengthLen + 1);
               DefinedPacket.writeVarInt(oldBodyLen + 1, pre);
               pre.writeByte(0);
               out.add(ctx.alloc().compositeDirectBuffer(2).addComponents(true, new ByteBuf[]{pre, msg.retain()}));
            } else {
               ByteBuf buf = ctx.alloc().directBuffer(lengthLen + 1 + oldBodyLen);
               DefinedPacket.writeVarInt(oldBodyLen + 1, buf);
               out.add(buf.writeByte(0).writeBytes(msg));
            }
         } else {
            ByteBuf buf = ctx.alloc().directBuffer(8196 + varintSize(oldBodyLen));
            buf.writerIndex(4);
            DefinedPacket.writeVarInt(oldBodyLen, buf);
            this.compressor.deflate(msg, buf);
            int writerIndex = buf.writerIndex();
            int compressedLen = writerIndex - 4;
            byte lengthLen = varintSize(compressedLen);
            int lengthStart = 4 - lengthLen;
            DefinedPacket.setVarInt(compressedLen, buf, lengthStart, lengthLen);
            buf.readerIndex(lengthStart);
            out.add(buf);
         }
      } else {
         byte lengthLen = varintSize(oldBodyLen);
         if ((flags & 4) != 0) {
            ByteBuf lenBuf = ctx.alloc().directBuffer(lengthLen);
            DefinedPacket.writeVarInt(oldBodyLen, lenBuf);
            out.add(lenBuf);
            out.add(msg.retain());
         } else if ((flags & 2) != 0) {
            ByteBuf pre = ctx.alloc().directBuffer(lengthLen);
            DefinedPacket.writeVarInt(oldBodyLen, pre);
            out.add(ctx.alloc().compositeDirectBuffer(2).addComponents(true, new ByteBuf[]{pre, msg.retain()}));
         } else {
            ByteBuf buf = ctx.alloc().directBuffer(lengthLen + oldBodyLen);
            DefinedPacket.writeVarInt(oldBodyLen, buf);
            out.add(buf.writeBytes(msg));
         }
      }

   }

   public void handlerRemoved(ChannelHandlerContext ctx) throws Exception {
      if (this.compressor != null) {
         try {
            this.compressor.close();
            this.compressor = null;
         } catch (IOException e) {
            e.printStackTrace();
         }
      }

   }

   public void setCompose(boolean compose) {
      if (compose) {
         this.flags = (byte)(this.flags | 2);
      } else {
         this.flags &= -3;
      }

   }

   public boolean isCompress() {
      return (this.flags & 1) != 0;
   }

   public void setCompress(boolean compress) {
      if (compress) {
         this.compressor = Natives.getCompressorFactory().create(this.level);
         this.flags = (byte)(this.flags | 1);
      } else {
         this.flags &= -2;
         if (this.compressor != null) {
            try {
               this.compressor.close();
               this.compressor = null;
            } catch (IOException e) {
               e.printStackTrace();
            }
         }
      }

   }

   public void setTwoBuffers(boolean twoBuffers) {
      if (twoBuffers) {
         this.flags = (byte)(this.flags | 4);
      } else {
         this.flags &= -5;
      }

   }

   private static byte varintSize(int value) {
      if ((value & -128) == 0) {
         return 1;
      } else if ((value & -16384) == 0) {
         return 2;
      } else if ((value & -2097152) == 0) {
         return 3;
      } else if ((value & -268435456) == 0) {
         return 4;
      } else {
         throw new IllegalArgumentException("Packet length " + value + " longer than supported (max. 268435455 for 4 byte varint)");
      }
   }

   @Generated
   public Compressor getCompressor() {
      return this.compressor;
   }

   @Generated
   public void setThreshold(int threshold) {
      this.threshold = threshold;
   }

   @Generated
   public void setLevel(int level) {
      this.level = level;
   }
}
