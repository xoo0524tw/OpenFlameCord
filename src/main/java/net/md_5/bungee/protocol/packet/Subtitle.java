package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Subtitle extends DefinedPacket {
   private BaseComponent text;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.text = readBaseComponent(buf, protocolVersion);
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeBaseComponent(this.text, buf, protocolVersion);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public BaseComponent getText() {
      return this.text;
   }

   @Generated
   public void setText(BaseComponent text) {
      this.text = text;
   }

   @Generated
   public String toString() {
      return "Subtitle(text=" + String.valueOf(this.getText()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Subtitle)) {
         return false;
      } else {
         Subtitle other = (Subtitle)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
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
      return other instanceof Subtitle;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $text = this.getText();
      result = result * 59 + ($text == null ? 43 : $text.hashCode());
      return result;
   }
}
