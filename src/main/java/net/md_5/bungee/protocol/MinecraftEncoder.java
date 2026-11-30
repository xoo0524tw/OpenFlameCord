package net.md_5.bungee.protocol;

import dev._2lstudios.flamecord.FlameCord;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import lombok.Generated;

public class MinecraftEncoder extends MessageToByteEncoder<DefinedPacket> {
   private Protocol protocol;
   private boolean server;
   private int protocolVersion;

   protected void encode(ChannelHandlerContext ctx, DefinedPacket msg, ByteBuf out) throws Exception {
      try {
         Protocol.DirectionData prot = this.server ? this.protocol.TO_CLIENT : this.protocol.TO_SERVER;
         DefinedPacket.writeVarInt(prot.getId(msg.getClass(), this.protocolVersion), out);
         msg.write(out, this.protocol, prot.getDirection(), this.protocolVersion);
      } catch (IllegalArgumentException e) {
         FlameCord.getInstance().getLoggerWrapper().warning(e.getMessage());
      }

   }

   public boolean acceptOutboundMessage(Object msg) throws Exception {
      return msg instanceof DefinedPacket;
   }

   @Generated
   public MinecraftEncoder(Protocol protocol, boolean server, int protocolVersion) {
      this.protocol = protocol;
      this.server = server;
      this.protocolVersion = protocolVersion;
   }

   @Generated
   public Protocol getProtocol() {
      return this.protocol;
   }

   @Generated
   public void setProtocol(Protocol protocol) {
      this.protocol = protocol;
   }

   @Generated
   public int getProtocolVersion() {
      return this.protocolVersion;
   }

   @Generated
   public void setProtocolVersion(int protocolVersion) {
      this.protocolVersion = protocolVersion;
   }
}
