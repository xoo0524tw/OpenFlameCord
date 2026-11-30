package net.md_5.bungee.protocol;

import io.netty.buffer.ByteBuf;
import lombok.Generated;

public class PacketWrapper {
   public final DefinedPacket packet;
   public final ByteBuf buf;
   public final Protocol protocol;
   private boolean released;

   public void trySingleRelease() {
      if (!this.released) {
         this.buf.release();
         this.released = true;
      }

   }

   @Generated
   public PacketWrapper(DefinedPacket packet, ByteBuf buf, Protocol protocol) {
      this.packet = packet;
      this.buf = buf;
      this.protocol = protocol;
   }

   @Generated
   public void setReleased(boolean released) {
      this.released = released;
   }
}
