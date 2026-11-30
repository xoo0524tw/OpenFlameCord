package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ClearTitles extends DefinedPacket {
   private boolean reset;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.reset = buf.readBoolean();
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      buf.writeBoolean(this.reset);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public boolean isReset() {
      return this.reset;
   }

   @Generated
   public void setReset(boolean reset) {
      this.reset = reset;
   }

   @Generated
   public String toString() {
      return "ClearTitles(reset=" + this.isReset() + ")";
   }

   @Generated
   public ClearTitles() {
   }

   @Generated
   public ClearTitles(boolean reset) {
      this.reset = reset;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ClearTitles)) {
         return false;
      } else {
         ClearTitles other = (ClearTitles)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return this.isReset() == other.isReset();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ClearTitles;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.isReset() ? 79 : 97);
      return result;
   }
}
