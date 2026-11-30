package dev._2lstudios.flamecord.packets;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class PlayerPositionAndLook extends DefinedPacket {
   private double x;
   private double y;
   private double z;
   private float yaw;
   private float pitch;
   private int teleportId;
   private boolean onGround;

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion >= 768) {
         DefinedPacket.writeVarInt(this.teleportId, buf);
         buf.writeDouble(this.x);
         buf.writeDouble(this.y);
         buf.writeDouble(this.z);
         buf.writeDouble((double)0.0F);
         buf.writeDouble((double)0.0F);
         buf.writeDouble((double)0.0F);
         buf.writeFloat(this.yaw);
         buf.writeFloat(this.pitch);
         buf.writeInt(0);
      } else {
         buf.writeDouble(this.x);
         buf.writeDouble(this.y);
         buf.writeDouble(this.z);
         buf.writeFloat(this.yaw);
         buf.writeFloat(this.pitch);
         buf.writeByte(0);
         if (protocolVersion >= 107) {
            writeVarInt(this.teleportId, buf);
         }

         if (protocolVersion >= 755 && protocolVersion <= 761) {
            buf.writeBoolean(true);
         }
      }

   }

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.x = buf.readDouble();
      this.y = buf.readDouble();
      this.z = buf.readDouble();
      this.yaw = buf.readFloat();
      this.pitch = buf.readFloat();
      if (protocolVersion < 768) {
         this.onGround = buf.readBoolean();
      } else {
         short flags = buf.readUnsignedByte();
         this.onGround = (flags & 1) != 0;
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public double getX() {
      return this.x;
   }

   @Generated
   public double getY() {
      return this.y;
   }

   @Generated
   public double getZ() {
      return this.z;
   }

   @Generated
   public float getYaw() {
      return this.yaw;
   }

   @Generated
   public float getPitch() {
      return this.pitch;
   }

   @Generated
   public int getTeleportId() {
      return this.teleportId;
   }

   @Generated
   public boolean isOnGround() {
      return this.onGround;
   }

   @Generated
   public void setX(double x) {
      this.x = x;
   }

   @Generated
   public void setY(double y) {
      this.y = y;
   }

   @Generated
   public void setZ(double z) {
      this.z = z;
   }

   @Generated
   public void setYaw(float yaw) {
      this.yaw = yaw;
   }

   @Generated
   public void setPitch(float pitch) {
      this.pitch = pitch;
   }

   @Generated
   public void setTeleportId(int teleportId) {
      this.teleportId = teleportId;
   }

   @Generated
   public void setOnGround(boolean onGround) {
      this.onGround = onGround;
   }

   @Generated
   public String toString() {
      double var10000 = this.getX();
      return "PlayerPositionAndLook(x=" + var10000 + ", y=" + this.getY() + ", z=" + this.getZ() + ", yaw=" + this.getYaw() + ", pitch=" + this.getPitch() + ", teleportId=" + this.getTeleportId() + ", onGround=" + this.isOnGround() + ")";
   }

   @Generated
   public PlayerPositionAndLook() {
   }

   @Generated
   public PlayerPositionAndLook(double x, double y, double z, float yaw, float pitch, int teleportId, boolean onGround) {
      this.x = x;
      this.y = y;
      this.z = z;
      this.yaw = yaw;
      this.pitch = pitch;
      this.teleportId = teleportId;
      this.onGround = onGround;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PlayerPositionAndLook)) {
         return false;
      } else {
         PlayerPositionAndLook other = (PlayerPositionAndLook)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (Double.compare(this.getX(), other.getX()) != 0) {
            return false;
         } else if (Double.compare(this.getY(), other.getY()) != 0) {
            return false;
         } else if (Double.compare(this.getZ(), other.getZ()) != 0) {
            return false;
         } else if (Float.compare(this.getYaw(), other.getYaw()) != 0) {
            return false;
         } else {
            return Float.compare(this.getPitch(), other.getPitch()) == 0;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PlayerPositionAndLook;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      long $x = Double.doubleToLongBits(this.getX());
      result = result * 59 + (int)($x >>> 32 ^ $x);
      long $y = Double.doubleToLongBits(this.getY());
      result = result * 59 + (int)($y >>> 32 ^ $y);
      long $z = Double.doubleToLongBits(this.getZ());
      result = result * 59 + (int)($z >>> 32 ^ $z);
      result = result * 59 + Float.floatToIntBits(this.getYaw());
      result = result * 59 + Float.floatToIntBits(this.getPitch());
      return result;
   }
}
