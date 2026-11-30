package dev._2lstudios.flamecord.packets;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class DefaultSpawnPosition extends DefinedPacket {
   private int posX;
   private int posY;
   private int posZ;
   private float angle;

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      long location;
      if (protocolVersion < 477) {
         location = ((long)this.posX & 67108863L) << 38 | ((long)this.posY & 4095L) << 26 | (long)this.posZ & 67108863L;
      } else {
         location = ((long)this.posX & 67108863L) << 38 | ((long)this.posZ & 67108863L) << 12 | (long)this.posY & 4095L;
      }

      buf.writeLong(location);
      if (protocolVersion >= 755) {
         buf.writeFloat(this.angle);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      throw new UnsupportedOperationException();
   }

   @Generated
   public DefaultSpawnPosition(int posX, int posY, int posZ, float angle) {
      this.posX = posX;
      this.posY = posY;
      this.posZ = posZ;
      this.angle = angle;
   }

   @Generated
   public DefaultSpawnPosition() {
   }

   @Generated
   public int getPosX() {
      return this.posX;
   }

   @Generated
   public int getPosY() {
      return this.posY;
   }

   @Generated
   public int getPosZ() {
      return this.posZ;
   }

   @Generated
   public float getAngle() {
      return this.angle;
   }

   @Generated
   public void setPosX(int posX) {
      this.posX = posX;
   }

   @Generated
   public void setPosY(int posY) {
      this.posY = posY;
   }

   @Generated
   public void setPosZ(int posZ) {
      this.posZ = posZ;
   }

   @Generated
   public void setAngle(float angle) {
      this.angle = angle;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof DefaultSpawnPosition)) {
         return false;
      } else {
         DefaultSpawnPosition other = (DefaultSpawnPosition)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getPosX() != other.getPosX()) {
            return false;
         } else if (this.getPosY() != other.getPosY()) {
            return false;
         } else if (this.getPosZ() != other.getPosZ()) {
            return false;
         } else {
            return Float.compare(this.getAngle(), other.getAngle()) == 0;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof DefaultSpawnPosition;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getPosX();
      result = result * 59 + this.getPosY();
      result = result * 59 + this.getPosZ();
      result = result * 59 + Float.floatToIntBits(this.getAngle());
      return result;
   }

   @Generated
   public String toString() {
      int var10000 = this.getPosX();
      return "DefaultSpawnPosition(posX=" + var10000 + ", posY=" + this.getPosY() + ", posZ=" + this.getPosZ() + ", angle=" + this.getAngle() + ")";
   }
}
