package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class SystemChat extends DefinedPacket {
   private BaseComponent message;
   private int position;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.message = readBaseComponent(buf, 262144, protocolVersion);
      this.position = protocolVersion >= 760 ? (buf.readBoolean() ? ChatMessageType.ACTION_BAR.ordinal() : 0) : readVarInt(buf);
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeBaseComponent(this.message, buf, protocolVersion);
      if (protocolVersion >= 760) {
         buf.writeBoolean(this.position == ChatMessageType.ACTION_BAR.ordinal());
      } else {
         writeVarInt(this.position, buf);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public BaseComponent getMessage() {
      return this.message;
   }

   @Generated
   public int getPosition() {
      return this.position;
   }

   @Generated
   public void setMessage(BaseComponent message) {
      this.message = message;
   }

   @Generated
   public void setPosition(int position) {
      this.position = position;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getMessage());
      return "SystemChat(message=" + var10000 + ", position=" + this.getPosition() + ")";
   }

   @Generated
   public SystemChat() {
   }

   @Generated
   public SystemChat(BaseComponent message, int position) {
      this.message = message;
      this.position = position;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof SystemChat)) {
         return false;
      } else {
         SystemChat other = (SystemChat)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getPosition() != other.getPosition()) {
            return false;
         } else {
            Object this$message = this.getMessage();
            Object other$message = other.getMessage();
            if (this$message == null) {
               if (other$message != null) {
                  return false;
               }
            } else if (!this$message.equals(other$message)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof SystemChat;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getPosition();
      Object $message = this.getMessage();
      result = result * 59 + ($message == null ? 43 : $message.hashCode());
      return result;
   }
}
