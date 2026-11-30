package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class TitleTimes extends DefinedPacket {
   private int fadeIn;
   private int stay;
   private int fadeOut;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.fadeIn = buf.readInt();
      this.stay = buf.readInt();
      this.fadeOut = buf.readInt();
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      buf.writeInt(this.fadeIn);
      buf.writeInt(this.stay);
      buf.writeInt(this.fadeOut);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public int getFadeIn() {
      return this.fadeIn;
   }

   @Generated
   public int getStay() {
      return this.stay;
   }

   @Generated
   public int getFadeOut() {
      return this.fadeOut;
   }

   @Generated
   public void setFadeIn(int fadeIn) {
      this.fadeIn = fadeIn;
   }

   @Generated
   public void setStay(int stay) {
      this.stay = stay;
   }

   @Generated
   public void setFadeOut(int fadeOut) {
      this.fadeOut = fadeOut;
   }

   @Generated
   public String toString() {
      int var10000 = this.getFadeIn();
      return "TitleTimes(fadeIn=" + var10000 + ", stay=" + this.getStay() + ", fadeOut=" + this.getFadeOut() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof TitleTimes)) {
         return false;
      } else {
         TitleTimes other = (TitleTimes)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getFadeIn() != other.getFadeIn()) {
            return false;
         } else if (this.getStay() != other.getStay()) {
            return false;
         } else {
            return this.getFadeOut() == other.getFadeOut();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof TitleTimes;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getFadeIn();
      result = result * 59 + this.getStay();
      result = result * 59 + this.getFadeOut();
      return result;
   }
}
