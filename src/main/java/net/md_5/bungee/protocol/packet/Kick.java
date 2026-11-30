package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.ChatSerializer;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Kick extends DefinedPacket {
   private BaseComponent message;

   public void read(ByteBuf buf, Protocol protocol, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocol == Protocol.LOGIN) {
         this.message = ChatSerializer.forVersion(protocolVersion).deserialize(readString(buf));
      } else {
         this.message = readBaseComponent(buf, protocolVersion);
      }

   }

   public void write(ByteBuf buf, Protocol protocol, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocol == Protocol.LOGIN) {
         writeString(ChatSerializer.forVersion(protocolVersion).toString(this.message), buf);
      } else {
         writeBaseComponent(this.message, buf, protocolVersion);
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
   public void setMessage(BaseComponent message) {
      this.message = message;
   }

   @Generated
   public String toString() {
      return "Kick(message=" + String.valueOf(this.getMessage()) + ")";
   }

   @Generated
   public Kick() {
   }

   @Generated
   public Kick(BaseComponent message) {
      this.message = message;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Kick)) {
         return false;
      } else {
         Kick other = (Kick)o;
         if (!other.canEqual(this)) {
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
      return other instanceof Kick;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $message = this.getMessage();
      result = result * 59 + ($message == null ? 43 : $message.hashCode());
      return result;
   }
}
