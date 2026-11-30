package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class SetCompression extends DefinedPacket {
   private int threshold;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.threshold = DefinedPacket.readVarInt(buf);
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      DefinedPacket.writeVarInt(this.threshold, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public int getThreshold() {
      return this.threshold;
   }

   @Generated
   public void setThreshold(int threshold) {
      this.threshold = threshold;
   }

   @Generated
   public String toString() {
      return "SetCompression(threshold=" + this.getThreshold() + ")";
   }

   @Generated
   public SetCompression() {
   }

   @Generated
   public SetCompression(int threshold) {
      this.threshold = threshold;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof SetCompression)) {
         return false;
      } else {
         SetCompression other = (SetCompression)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return this.getThreshold() == other.getThreshold();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof SetCompression;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getThreshold();
      return result;
   }
}
