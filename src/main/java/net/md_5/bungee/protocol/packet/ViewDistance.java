package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;

public class ViewDistance extends DefinedPacket {
   private int distance;

   public void read(ByteBuf buf) {
      this.distance = DefinedPacket.readVarInt(buf);
   }

   public void write(ByteBuf buf) {
      DefinedPacket.writeVarInt(this.distance, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public int getDistance() {
      return this.distance;
   }

   @Generated
   public void setDistance(int distance) {
      this.distance = distance;
   }

   @Generated
   public String toString() {
      return "ViewDistance(distance=" + this.getDistance() + ")";
   }

   @Generated
   public ViewDistance() {
   }

   @Generated
   public ViewDistance(int distance) {
      this.distance = distance;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ViewDistance)) {
         return false;
      } else {
         ViewDistance other = (ViewDistance)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return this.getDistance() == other.getDistance();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ViewDistance;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getDistance();
      return result;
   }
}
