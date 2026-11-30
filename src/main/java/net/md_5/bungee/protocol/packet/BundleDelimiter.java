package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;

public class BundleDelimiter extends DefinedPacket {
   public void read(ByteBuf buf) {
   }

   public void write(ByteBuf buf) {
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String toString() {
      return "BundleDelimiter()";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof BundleDelimiter)) {
         return false;
      } else {
         BundleDelimiter other = (BundleDelimiter)o;
         return other.canEqual(this);
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof BundleDelimiter;
   }

   @Generated
   public int hashCode() {
      int result = 1;
      return 1;
   }
}
