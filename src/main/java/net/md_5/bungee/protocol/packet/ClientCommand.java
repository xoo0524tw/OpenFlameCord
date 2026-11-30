package net.md_5.bungee.protocol.packet;

import com.google.common.base.Preconditions;
import io.netty.buffer.ByteBuf;
import java.util.HashMap;
import java.util.Map;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.data.ChatChain;
import net.md_5.bungee.protocol.data.SeenMessages;

public class ClientCommand extends DefinedPacket {
   private String command;
   private long timestamp;
   private long salt;
   private Map<String, byte[]> signatures;
   private boolean signedPreview;
   private ChatChain chain;
   private SeenMessages seenMessages;
   private byte checksum;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.command = readString(buf, protocolVersion >= 766 ? 32767 : 256);
      this.timestamp = buf.readLong();
      this.salt = buf.readLong();
      int cnt = readVarInt(buf);
      Preconditions.checkArgument(cnt <= 8, "Too many signatures");
      this.signatures = new HashMap(cnt);

      for(int i = 0; i < cnt; ++i) {
         String name = readString(buf, 16);
         byte[] signature;
         if (protocolVersion >= 761) {
            signature = new byte[256];
            buf.readBytes(signature);
         } else {
            signature = readArray(buf);
         }

         this.signatures.put(name, signature);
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
      writeString(this.command, buf);
      buf.writeLong(this.timestamp);
      buf.writeLong(this.salt);
      writeVarInt(this.signatures.size(), buf);

      for(Map.Entry<String, byte[]> entry : this.signatures.entrySet()) {
         writeString((String)entry.getKey(), buf);
         if (protocolVersion >= 761) {
            buf.writeBytes((byte[])entry.getValue());
         } else {
            writeArray((byte[])entry.getValue(), buf);
         }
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

   public boolean isSigned() {
      if (this.salt == 0L) {
         return false;
      } else {
         return this.seenMessages != null && !this.seenMessages.getAcknowledged().isEmpty();
      }
   }

   @Generated
   public String getCommand() {
      return this.command;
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
   public Map<String, byte[]> getSignatures() {
      return this.signatures;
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
   public void setCommand(String command) {
      this.command = command;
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
   public void setSignatures(Map<String, byte[]> signatures) {
      this.signatures = signatures;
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
      String var10000 = this.getCommand();
      return "ClientCommand(command=" + var10000 + ", timestamp=" + this.getTimestamp() + ", salt=" + this.getSalt() + ", signatures=" + String.valueOf(this.getSignatures()) + ", signedPreview=" + this.isSignedPreview() + ", chain=" + String.valueOf(this.getChain()) + ", seenMessages=" + String.valueOf(this.getSeenMessages()) + ", checksum=" + this.getChecksum() + ")";
   }

   @Generated
   public ClientCommand() {
   }

   @Generated
   public ClientCommand(String command, long timestamp, long salt, Map<String, byte[]> signatures, boolean signedPreview, ChatChain chain, SeenMessages seenMessages, byte checksum) {
      this.command = command;
      this.timestamp = timestamp;
      this.salt = salt;
      this.signatures = signatures;
      this.signedPreview = signedPreview;
      this.chain = chain;
      this.seenMessages = seenMessages;
      this.checksum = checksum;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ClientCommand)) {
         return false;
      } else {
         ClientCommand other = (ClientCommand)o;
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
            Object this$command = this.getCommand();
            Object other$command = other.getCommand();
            if (this$command == null) {
               if (other$command != null) {
                  return false;
               }
            } else if (!this$command.equals(other$command)) {
               return false;
            }

            Object this$signatures = this.getSignatures();
            Object other$signatures = other.getSignatures();
            if (this$signatures == null) {
               if (other$signatures != null) {
                  return false;
               }
            } else if (!this$signatures.equals(other$signatures)) {
               return false;
            }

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

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ClientCommand;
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
      Object $command = this.getCommand();
      result = result * 59 + ($command == null ? 43 : $command.hashCode());
      Object $signatures = this.getSignatures();
      result = result * 59 + ($signatures == null ? 43 : $signatures.hashCode());
      Object $chain = this.getChain();
      result = result * 59 + ($chain == null ? 43 : $chain.hashCode());
      Object $seenMessages = this.getSeenMessages();
      result = result * 59 + ($seenMessages == null ? 43 : $seenMessages.hashCode());
      return result;
   }
}
