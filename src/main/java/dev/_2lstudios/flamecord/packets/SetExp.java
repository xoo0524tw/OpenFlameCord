package dev._2lstudios.flamecord.packets;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class SetExp extends DefinedPacket {
   float expBar;
   int level;
   int totalExp;

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      buf.writeFloat(this.expBar);
      DefinedPacket.writeVarInt(this.level, buf);
      DefinedPacket.writeVarInt(this.totalExp, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
   }

   @Generated
   public float getExpBar() {
      return this.expBar;
   }

   @Generated
   public int getLevel() {
      return this.level;
   }

   @Generated
   public int getTotalExp() {
      return this.totalExp;
   }

   @Generated
   public void setExpBar(float expBar) {
      this.expBar = expBar;
   }

   @Generated
   public void setLevel(int level) {
      this.level = level;
   }

   @Generated
   public void setTotalExp(int totalExp) {
      this.totalExp = totalExp;
   }

   @Generated
   public String toString() {
      float var10000 = this.getExpBar();
      return "SetExp(expBar=" + var10000 + ", level=" + this.getLevel() + ", totalExp=" + this.getTotalExp() + ")";
   }

   @Generated
   public SetExp() {
   }

   @Generated
   public SetExp(float expBar, int level, int totalExp) {
      this.expBar = expBar;
      this.level = level;
      this.totalExp = totalExp;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof SetExp)) {
         return false;
      } else {
         SetExp other = (SetExp)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (Float.compare(this.getExpBar(), other.getExpBar()) != 0) {
            return false;
         } else if (this.getLevel() != other.getLevel()) {
            return false;
         } else {
            return this.getTotalExp() == other.getTotalExp();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof SetExp;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + Float.floatToIntBits(this.getExpBar());
      result = result * 59 + this.getLevel();
      result = result * 59 + this.getTotalExp();
      return result;
   }
}
