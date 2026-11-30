package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.data.NumberFormat;

public class ScoreboardScore extends DefinedPacket {
   private String itemName;
   private byte action;
   private String scoreName;
   private int value;
   private BaseComponent displayName;
   private NumberFormat numberFormat;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (ProtocolConstants.isBeforeOrEq(protocolVersion, 5)) {
         this.itemName = readString(buf);
         this.action = buf.readByte();
         if (this.action != 1) {
            this.scoreName = readString(buf);
            this.value = buf.readInt();
         }

      } else {
         this.itemName = readString(buf);
         if (protocolVersion >= 765) {
            this.action = 0;
         } else {
            this.action = buf.readByte();
         }

         this.scoreName = readString(buf);
         if (this.action != 1) {
            this.value = readVarInt(buf);
         }

         if (protocolVersion >= 765) {
            this.displayName = (BaseComponent)readNullable((b) -> readBaseComponent(b, protocolVersion), buf);
            this.numberFormat = (NumberFormat)readNullable((b) -> readNumberFormat(b, protocolVersion), buf);
         }

      }
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (ProtocolConstants.isBeforeOrEq(protocolVersion, 5)) {
         writeString(this.itemName, buf);
         buf.writeByte(this.action);
         if (this.action != 1) {
            writeString(this.scoreName, buf);
            buf.writeInt(this.value);
         }

      } else {
         writeString(this.itemName, buf);
         if (protocolVersion < 765) {
            buf.writeByte(this.action);
         }

         writeString(this.scoreName, buf);
         if (this.action != 1 || protocolVersion >= 765) {
            writeVarInt(this.value, buf);
         }

         if (protocolVersion >= 765) {
            writeNullable(this.displayName, (s, b) -> DefinedPacket.writeBaseComponent(s, b, protocolVersion), buf);
            writeNullable(this.numberFormat, (s, b) -> DefinedPacket.writeNumberFormat(s, b, protocolVersion), buf);
         }

      }
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String getItemName() {
      return this.itemName;
   }

   @Generated
   public byte getAction() {
      return this.action;
   }

   @Generated
   public String getScoreName() {
      return this.scoreName;
   }

   @Generated
   public int getValue() {
      return this.value;
   }

   @Generated
   public BaseComponent getDisplayName() {
      return this.displayName;
   }

   @Generated
   public NumberFormat getNumberFormat() {
      return this.numberFormat;
   }

   @Generated
   public void setItemName(String itemName) {
      this.itemName = itemName;
   }

   @Generated
   public void setAction(byte action) {
      this.action = action;
   }

   @Generated
   public void setScoreName(String scoreName) {
      this.scoreName = scoreName;
   }

   @Generated
   public void setValue(int value) {
      this.value = value;
   }

   @Generated
   public void setDisplayName(BaseComponent displayName) {
      this.displayName = displayName;
   }

   @Generated
   public void setNumberFormat(NumberFormat numberFormat) {
      this.numberFormat = numberFormat;
   }

   @Generated
   public String toString() {
      String var10000 = this.getItemName();
      return "ScoreboardScore(itemName=" + var10000 + ", action=" + this.getAction() + ", scoreName=" + this.getScoreName() + ", value=" + this.getValue() + ", displayName=" + String.valueOf(this.getDisplayName()) + ", numberFormat=" + String.valueOf(this.getNumberFormat()) + ")";
   }

   @Generated
   public ScoreboardScore() {
   }

   @Generated
   public ScoreboardScore(String itemName, byte action, String scoreName, int value, BaseComponent displayName, NumberFormat numberFormat) {
      this.itemName = itemName;
      this.action = action;
      this.scoreName = scoreName;
      this.value = value;
      this.displayName = displayName;
      this.numberFormat = numberFormat;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ScoreboardScore)) {
         return false;
      } else {
         ScoreboardScore other = (ScoreboardScore)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getAction() != other.getAction()) {
            return false;
         } else if (this.getValue() != other.getValue()) {
            return false;
         } else {
            Object this$itemName = this.getItemName();
            Object other$itemName = other.getItemName();
            if (this$itemName == null) {
               if (other$itemName != null) {
                  return false;
               }
            } else if (!this$itemName.equals(other$itemName)) {
               return false;
            }

            Object this$scoreName = this.getScoreName();
            Object other$scoreName = other.getScoreName();
            if (this$scoreName == null) {
               if (other$scoreName != null) {
                  return false;
               }
            } else if (!this$scoreName.equals(other$scoreName)) {
               return false;
            }

            Object this$displayName = this.getDisplayName();
            Object other$displayName = other.getDisplayName();
            if (this$displayName == null) {
               if (other$displayName != null) {
                  return false;
               }
            } else if (!this$displayName.equals(other$displayName)) {
               return false;
            }

            Object this$numberFormat = this.getNumberFormat();
            Object other$numberFormat = other.getNumberFormat();
            if (this$numberFormat == null) {
               if (other$numberFormat != null) {
                  return false;
               }
            } else if (!this$numberFormat.equals(other$numberFormat)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ScoreboardScore;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getAction();
      result = result * 59 + this.getValue();
      Object $itemName = this.getItemName();
      result = result * 59 + ($itemName == null ? 43 : $itemName.hashCode());
      Object $scoreName = this.getScoreName();
      result = result * 59 + ($scoreName == null ? 43 : $scoreName.hashCode());
      Object $displayName = this.getDisplayName();
      result = result * 59 + ($displayName == null ? 43 : $displayName.hashCode());
      Object $numberFormat = this.getNumberFormat();
      result = result * 59 + ($numberFormat == null ? 43 : $numberFormat.hashCode());
      return result;
   }
}
