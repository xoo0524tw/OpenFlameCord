package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ScoreboardScoreReset extends DefinedPacket {
   private String itemName;
   private String scoreName;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.itemName = readString(buf);
      this.scoreName = (String)readNullable(DefinedPacket::readString, buf);
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeString(this.itemName, buf);
      writeNullable(this.scoreName, DefinedPacket::writeString, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String getItemName() {
      return this.itemName;
   }

   @Generated
   public String getScoreName() {
      return this.scoreName;
   }

   @Generated
   public void setItemName(String itemName) {
      this.itemName = itemName;
   }

   @Generated
   public void setScoreName(String scoreName) {
      this.scoreName = scoreName;
   }

   @Generated
   public String toString() {
      String var10000 = this.getItemName();
      return "ScoreboardScoreReset(itemName=" + var10000 + ", scoreName=" + this.getScoreName() + ")";
   }

   @Generated
   public ScoreboardScoreReset() {
   }

   @Generated
   public ScoreboardScoreReset(String itemName, String scoreName) {
      this.itemName = itemName;
      this.scoreName = scoreName;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ScoreboardScoreReset)) {
         return false;
      } else {
         ScoreboardScoreReset other = (ScoreboardScoreReset)o;
         if (!other.canEqual(this)) {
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

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ScoreboardScoreReset;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $itemName = this.getItemName();
      result = result * 59 + ($itemName == null ? 43 : $itemName.hashCode());
      Object $scoreName = this.getScoreName();
      result = result * 59 + ($scoreName == null ? 43 : $scoreName.hashCode());
      return result;
   }
}
