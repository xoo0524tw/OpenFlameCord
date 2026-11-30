package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;

public class LegacyHandshake extends DefinedPacket {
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
   public String toString() {
      return "LegacyHandshake()";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof LegacyHandshake)) {
         return false;
      } else {
         LegacyHandshake other = (LegacyHandshake)o;
         return other.canEqual(this);
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof LegacyHandshake;
   }

   @Generated
   public int hashCode() {
      int result = 1;
      return 1;
   }
}
