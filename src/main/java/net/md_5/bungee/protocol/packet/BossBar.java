package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class BossBar extends DefinedPacket {
   private UUID uuid;
   private int action;
   private BaseComponent title;
   private float health;
   private int color;
   private int division;
   private byte flags;

   public BossBar(UUID uuid, int action) {
      this.uuid = uuid;
      this.action = action;
   }

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.uuid = readUUID(buf);
      this.action = readVarInt(buf);
      switch (this.action) {
         case 0:
            this.title = readBaseComponent(buf, protocolVersion);
            this.health = buf.readFloat();
            this.color = readVarInt(buf);
            this.division = readVarInt(buf);
            this.flags = buf.readByte();
         case 1:
         default:
            break;
         case 2:
            this.health = buf.readFloat();
            break;
         case 3:
            this.title = readBaseComponent(buf, protocolVersion);
            break;
         case 4:
            this.color = readVarInt(buf);
            this.division = readVarInt(buf);
            break;
         case 5:
            this.flags = buf.readByte();
      }

   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeUUID(this.uuid, buf);
      writeVarInt(this.action, buf);
      switch (this.action) {
         case 0:
            writeBaseComponent(this.title, buf, protocolVersion);
            buf.writeFloat(this.health);
            writeVarInt(this.color, buf);
            writeVarInt(this.division, buf);
            buf.writeByte(this.flags);
         case 1:
         default:
            break;
         case 2:
            buf.writeFloat(this.health);
            break;
         case 3:
            writeBaseComponent(this.title, buf, protocolVersion);
            break;
         case 4:
            writeVarInt(this.color, buf);
            writeVarInt(this.division, buf);
            break;
         case 5:
            buf.writeByte(this.flags);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public UUID getUuid() {
      return this.uuid;
   }

   @Generated
   public int getAction() {
      return this.action;
   }

   @Generated
   public BaseComponent getTitle() {
      return this.title;
   }

   @Generated
   public float getHealth() {
      return this.health;
   }

   @Generated
   public int getColor() {
      return this.color;
   }

   @Generated
   public int getDivision() {
      return this.division;
   }

   @Generated
   public byte getFlags() {
      return this.flags;
   }

   @Generated
   public void setUuid(UUID uuid) {
      this.uuid = uuid;
   }

   @Generated
   public void setAction(int action) {
      this.action = action;
   }

   @Generated
   public void setTitle(BaseComponent title) {
      this.title = title;
   }

   @Generated
   public void setHealth(float health) {
      this.health = health;
   }

   @Generated
   public void setColor(int color) {
      this.color = color;
   }

   @Generated
   public void setDivision(int division) {
      this.division = division;
   }

   @Generated
   public void setFlags(byte flags) {
      this.flags = flags;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getUuid());
      return "BossBar(uuid=" + var10000 + ", action=" + this.getAction() + ", title=" + String.valueOf(this.getTitle()) + ", health=" + this.getHealth() + ", color=" + this.getColor() + ", division=" + this.getDivision() + ", flags=" + this.getFlags() + ")";
   }

   @Generated
   public BossBar() {
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof BossBar)) {
         return false;
      } else {
         BossBar other = (BossBar)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getAction() != other.getAction()) {
            return false;
         } else if (Float.compare(this.getHealth(), other.getHealth()) != 0) {
            return false;
         } else if (this.getColor() != other.getColor()) {
            return false;
         } else if (this.getDivision() != other.getDivision()) {
            return false;
         } else if (this.getFlags() != other.getFlags()) {
            return false;
         } else {
            Object this$uuid = this.getUuid();
            Object other$uuid = other.getUuid();
            if (this$uuid == null) {
               if (other$uuid != null) {
                  return false;
               }
            } else if (!this$uuid.equals(other$uuid)) {
               return false;
            }

            Object this$title = this.getTitle();
            Object other$title = other.getTitle();
            if (this$title == null) {
               if (other$title != null) {
                  return false;
               }
            } else if (!this$title.equals(other$title)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof BossBar;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getAction();
      result = result * 59 + Float.floatToIntBits(this.getHealth());
      result = result * 59 + this.getColor();
      result = result * 59 + this.getDivision();
      result = result * 59 + this.getFlags();
      Object $uuid = this.getUuid();
      result = result * 59 + ($uuid == null ? 43 : $uuid.hashCode());
      Object $title = this.getTitle();
      result = result * 59 + ($title == null ? 43 : $title.hashCode());
      return result;
   }
}
