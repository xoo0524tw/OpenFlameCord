package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Title extends DefinedPacket {
   private Action action;
   private BaseComponent text;
   private int fadeIn;
   private int stay;
   private int fadeOut;

   public Title(Action action) {
      this.action = action;
   }

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion >= 755) {
         this.text = readBaseComponent(buf, protocolVersion);
      } else {
         int index = readVarInt(buf);
         if (protocolVersion <= 210 && index >= 2) {
            ++index;
         }

         this.action = Title.Action.values()[index];
         switch (this.action.ordinal()) {
            case 0:
            case 1:
            case 2:
               this.text = readBaseComponent(buf, protocolVersion);
               break;
            case 3:
               this.fadeIn = buf.readInt();
               this.stay = buf.readInt();
               this.fadeOut = buf.readInt();
         }

      }
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion >= 755) {
         writeBaseComponent(this.text, buf, protocolVersion);
      } else {
         int index = this.action.ordinal();
         if (protocolVersion <= 210 && index >= 2) {
            --index;
         }

         writeVarInt(index, buf);
         switch (this.action.ordinal()) {
            case 0:
            case 1:
            case 2:
               writeBaseComponent(this.text, buf, protocolVersion);
               break;
            case 3:
               buf.writeInt(this.fadeIn);
               buf.writeInt(this.stay);
               buf.writeInt(this.fadeOut);
         }

      }
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public Action getAction() {
      return this.action;
   }

   @Generated
   public BaseComponent getText() {
      return this.text;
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
   public void setAction(Action action) {
      this.action = action;
   }

   @Generated
   public void setText(BaseComponent text) {
      this.text = text;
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
      String var10000 = String.valueOf(this.getAction());
      return "Title(action=" + var10000 + ", text=" + String.valueOf(this.getText()) + ", fadeIn=" + this.getFadeIn() + ", stay=" + this.getStay() + ", fadeOut=" + this.getFadeOut() + ")";
   }

   @Generated
   public Title() {
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Title)) {
         return false;
      } else {
         Title other = (Title)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getFadeIn() != other.getFadeIn()) {
            return false;
         } else if (this.getStay() != other.getStay()) {
            return false;
         } else if (this.getFadeOut() != other.getFadeOut()) {
            return false;
         } else {
            Object this$action = this.getAction();
            Object other$action = other.getAction();
            if (this$action == null) {
               if (other$action != null) {
                  return false;
               }
            } else if (!this$action.equals(other$action)) {
               return false;
            }

            Object this$text = this.getText();
            Object other$text = other.getText();
            if (this$text == null) {
               if (other$text != null) {
                  return false;
               }
            } else if (!this$text.equals(other$text)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Title;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getFadeIn();
      result = result * 59 + this.getStay();
      result = result * 59 + this.getFadeOut();
      Object $action = this.getAction();
      result = result * 59 + ($action == null ? 43 : $action.hashCode());
      Object $text = this.getText();
      result = result * 59 + ($text == null ? 43 : $text.hashCode());
      return result;
   }

   public static enum Action {
      TITLE,
      SUBTITLE,
      ACTIONBAR,
      TIMES,
      CLEAR,
      RESET;
   }
}
