package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;

public class LegacyPing extends DefinedPacket {
   private final boolean v1_5;

   public void read(ByteBuf buf) {
      throw new UnsupportedOperationException("Not supported yet.");
   }

   public void write(ByteBuf buf) {
      throw new UnsupportedOperationException("Not supported yet.");
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public boolean isV1_5() {
      return this.v1_5;
   }

   @Generated
   public String toString() {
      return "LegacyPing(v1_5=" + this.isV1_5() + ")";
   }

   @Generated
   public LegacyPing(boolean v1_5) {
      this.v1_5 = v1_5;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof LegacyPing)) {
         return false;
      } else {
         LegacyPing other = (LegacyPing)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return this.isV1_5() == other.isV1_5();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof LegacyPing;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.isV1_5() ? 79 : 97);
      return result;
   }
}
