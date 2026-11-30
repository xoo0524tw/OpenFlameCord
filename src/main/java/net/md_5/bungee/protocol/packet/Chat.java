package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Chat extends DefinedPacket {
   private static final UUID EMPTY_UUID = new UUID(0L, 0L);
   private String message;
   private byte position;
   private UUID sender;

   public Chat(String message) {
      this(message, (byte)0);
   }

   public Chat(String message, byte position) {
      this(message, position, EMPTY_UUID);
   }

   public Chat(String message, byte position, UUID sender) {
      this.message = message;
      this.position = position;
      this.sender = sender == null ? EMPTY_UUID : sender;
   }

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.message = readString(buf, direction == ProtocolConstants.Direction.TO_CLIENT ? 262144 : (protocolVersion >= 315 ? 256 : 100));
      if (ProtocolConstants.isAfterOrEq(protocolVersion, 47) && direction == ProtocolConstants.Direction.TO_CLIENT) {
         this.position = buf.readByte();
         if (protocolVersion >= 735) {
            this.sender = readUUID(buf);
         }
      }

   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeString(this.message, buf, direction == ProtocolConstants.Direction.TO_CLIENT ? 262144 : (protocolVersion >= 315 ? 256 : 100));
      if (ProtocolConstants.isAfterOrEq(protocolVersion, 47) && direction == ProtocolConstants.Direction.TO_CLIENT) {
         buf.writeByte(this.position);
         if (protocolVersion >= 735) {
            writeUUID(this.sender, buf);
         }
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String getMessage() {
      return this.message;
   }

   @Generated
   public byte getPosition() {
      return this.position;
   }

   @Generated
   public UUID getSender() {
      return this.sender;
   }

   @Generated
   public void setMessage(String message) {
      this.message = message;
   }

   @Generated
   public void setPosition(byte position) {
      this.position = position;
   }

   @Generated
   public void setSender(UUID sender) {
      this.sender = sender;
   }

   @Generated
   public String toString() {
      String var10000 = this.getMessage();
      return "Chat(message=" + var10000 + ", position=" + this.getPosition() + ", sender=" + String.valueOf(this.getSender()) + ")";
   }

   @Generated
   public Chat() {
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Chat)) {
         return false;
      } else {
         Chat other = (Chat)o;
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

            Object this$sender = this.getSender();
            Object other$sender = other.getSender();
            if (this$sender == null) {
               if (other$sender != null) {
                  return false;
               }
            } else if (!this$sender.equals(other$sender)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Chat;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getPosition();
      Object $message = this.getMessage();
      result = result * 59 + ($message == null ? 43 : $message.hashCode());
      Object $sender = this.getSender();
      result = result * 59 + ($sender == null ? 43 : $sender.hashCode());
      return result;
   }
}
