package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;

public class EntityStatus extends DefinedPacket {
   public static final byte DEBUG_INFO_REDUCED = 22;
   public static final byte DEBUG_INFO_NORMAL = 23;
   private int entityId;
   private byte status;

   public void read(ByteBuf buf) {
      this.entityId = buf.readInt();
      this.status = buf.readByte();
   }

   public void write(ByteBuf buf) {
      buf.writeInt(this.entityId);
      buf.writeByte(this.status);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public int getEntityId() {
      return this.entityId;
   }

   @Generated
   public byte getStatus() {
      return this.status;
   }

   @Generated
   public void setEntityId(int entityId) {
      this.entityId = entityId;
   }

   @Generated
   public void setStatus(byte status) {
      this.status = status;
   }

   @Generated
   public String toString() {
      int var10000 = this.getEntityId();
      return "EntityStatus(entityId=" + var10000 + ", status=" + this.getStatus() + ")";
   }

   @Generated
   public EntityStatus() {
   }

   @Generated
   public EntityStatus(int entityId, byte status) {
      this.entityId = entityId;
      this.status = status;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof EntityStatus)) {
         return false;
      } else {
         EntityStatus other = (EntityStatus)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getEntityId() != other.getEntityId()) {
            return false;
         } else {
            return this.getStatus() == other.getStatus();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof EntityStatus;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getEntityId();
      result = result * 59 + this.getStatus();
      return result;
   }
}
