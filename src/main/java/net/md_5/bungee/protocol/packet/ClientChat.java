package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.data.ChatChain;
import net.md_5.bungee.protocol.data.SeenMessages;

public class ClientChat extends DefinedPacket {
   private String message;
   private long timestamp;
   private long salt;
   private byte[] signature;
   private boolean signedPreview;
   private ChatChain chain;
   private SeenMessages seenMessages;
   private byte checksum;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.message = readString(buf, 256);
      this.timestamp = buf.readLong();
      this.salt = buf.readLong();
      if (protocolVersion >= 761) {
         if (buf.readBoolean()) {
            this.signature = new byte[256];
            buf.readBytes(this.signature);
         }
      } else {
         this.signature = readArray(buf);
      }

      if (protocolVersion < 761) {
         this.signedPreview = buf.readBoolean();
      }

      if (protocolVersion >= 761) {
         this.seenMessages = new SeenMessages();
         this.seenMessages.read(buf, direction, protocolVersion);
      } else if (protocolVersion >= 760) {
         this.chain = new ChatChain();
         this.chain.read(buf, direction, protocolVersion);
      }

      if (protocolVersion >= 770) {
         this.checksum = buf.readByte();
      }

   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeString(this.message, buf);
      buf.writeLong(this.timestamp);
      buf.writeLong(this.salt);
      if (protocolVersion >= 761) {
         buf.writeBoolean(this.signature != null);
         if (this.signature != null) {
            buf.writeBytes(this.signature);
         }
      } else {
         writeArray(this.signature, buf);
      }

      if (protocolVersion < 761) {
         buf.writeBoolean(this.signedPreview);
      }

      if (protocolVersion >= 761) {
         this.seenMessages.write(buf, direction, protocolVersion);
      } else if (protocolVersion >= 760) {
         this.chain.write(buf, direction, protocolVersion);
      }

      if (protocolVersion >= 770) {
         buf.writeByte(this.checksum);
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
   public long getTimestamp() {
      return this.timestamp;
   }

   @Generated
   public long getSalt() {
      return this.salt;
   }

   @Generated
   public byte[] getSignature() {
      return this.signature;
   }

   @Generated
   public boolean isSignedPreview() {
      return this.signedPreview;
   }

   @Generated
   public ChatChain getChain() {
      return this.chain;
   }

   @Generated
   public SeenMessages getSeenMessages() {
      return this.seenMessages;
   }

   @Generated
   public byte getChecksum() {
      return this.checksum;
   }

   @Generated
   public void setMessage(String message) {
      this.message = message;
   }

   @Generated
   public void setTimestamp(long timestamp) {
      this.timestamp = timestamp;
   }

   @Generated
   public void setSalt(long salt) {
      this.salt = salt;
   }

   @Generated
   public void setSignature(byte[] signature) {
      this.signature = signature;
   }

   @Generated
   public void setSignedPreview(boolean signedPreview) {
      this.signedPreview = signedPreview;
   }

   @Generated
   public void setChain(ChatChain chain) {
      this.chain = chain;
   }

   @Generated
   public void setSeenMessages(SeenMessages seenMessages) {
      this.seenMessages = seenMessages;
   }

   @Generated
   public void setChecksum(byte checksum) {
      this.checksum = checksum;
   }

   @Generated
   public String toString() {
      String var10000 = this.getMessage();
      return "ClientChat(message=" + var10000 + ", timestamp=" + this.getTimestamp() + ", salt=" + this.getSalt() + ", signature=" + Arrays.toString(this.getSignature()) + ", signedPreview=" + this.isSignedPreview() + ", chain=" + String.valueOf(this.getChain()) + ", seenMessages=" + String.valueOf(this.getSeenMessages()) + ", checksum=" + this.getChecksum() + ")";
   }

   @Generated
   public ClientChat() {
   }

   @Generated
   public ClientChat(String message, long timestamp, long salt, byte[] signature, boolean signedPreview, ChatChain chain, SeenMessages seenMessages, byte checksum) {
      this.message = message;
      this.timestamp = timestamp;
      this.salt = salt;
      this.signature = signature;
      this.signedPreview = signedPreview;
      this.chain = chain;
      this.seenMessages = seenMessages;
      this.checksum = checksum;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ClientChat)) {
         return false;
      } else {
         ClientChat other = (ClientChat)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getTimestamp() != other.getTimestamp()) {
            return false;
         } else if (this.getSalt() != other.getSalt()) {
            return false;
         } else if (this.isSignedPreview() != other.isSignedPreview()) {
            return false;
         } else if (this.getChecksum() != other.getChecksum()) {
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

            if (!Arrays.equals(this.getSignature(), other.getSignature())) {
               return false;
            } else {
               Object this$chain = this.getChain();
               Object other$chain = other.getChain();
               if (this$chain == null) {
                  if (other$chain != null) {
                     return false;
                  }
               } else if (!this$chain.equals(other$chain)) {
                  return false;
               }

               Object this$seenMessages = this.getSeenMessages();
               Object other$seenMessages = other.getSeenMessages();
               if (this$seenMessages == null) {
                  if (other$seenMessages != null) {
                     return false;
                  }
               } else if (!this$seenMessages.equals(other$seenMessages)) {
                  return false;
               }

               return true;
            }
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ClientChat;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      long $timestamp = this.getTimestamp();
      result = result * 59 + (int)($timestamp >>> 32 ^ $timestamp);
      long $salt = this.getSalt();
      result = result * 59 + (int)($salt >>> 32 ^ $salt);
      result = result * 59 + (this.isSignedPreview() ? 79 : 97);
      result = result * 59 + this.getChecksum();
      Object $message = this.getMessage();
      result = result * 59 + ($message == null ? 43 : $message.hashCode());
      result = result * 59 + Arrays.hashCode(this.getSignature());
      Object $chain = this.getChain();
      result = result * 59 + ($chain == null ? 43 : $chain.hashCode());
      Object $seenMessages = this.getSeenMessages();
      result = result * 59 + ($seenMessages == null ? 43 : $seenMessages.hashCode());
      return result;
   }
}
