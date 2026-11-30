package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class EncryptionRequest extends DefinedPacket {
   private String serverId;
   private byte[] publicKey;
   private byte[] verifyToken;
   private boolean shouldAuthenticate;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion <= 5) {
         this.serverId = readString(buf);
         this.publicKey = v17readArray(buf);
         this.verifyToken = v17readArray(buf);
      } else {
         this.serverId = readString(buf);
         this.publicKey = readArray(buf);
         this.verifyToken = readArray(buf);
         if (protocolVersion >= 766) {
            this.shouldAuthenticate = buf.readBoolean();
         }

      }
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (ProtocolConstants.isBeforeOrEq(protocolVersion, 5)) {
         writeString(this.serverId, buf);
         v17writeArray(this.publicKey, buf, false);
         v17writeArray(this.verifyToken, buf, false);
      } else {
         writeString(this.serverId, buf);
         writeArray(this.publicKey, buf);
         writeArray(this.verifyToken, buf);
         if (protocolVersion >= 766) {
            buf.writeBoolean(this.shouldAuthenticate);
         }

      }
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   public int expectedMaxLength(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      return 532;
   }

   public int expectedMinLength(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      return 22;
   }

   @Generated
   public String getServerId() {
      return this.serverId;
   }

   @Generated
   public byte[] getPublicKey() {
      return this.publicKey;
   }

   @Generated
   public byte[] getVerifyToken() {
      return this.verifyToken;
   }

   @Generated
   public boolean isShouldAuthenticate() {
      return this.shouldAuthenticate;
   }

   @Generated
   public void setServerId(String serverId) {
      this.serverId = serverId;
   }

   @Generated
   public void setPublicKey(byte[] publicKey) {
      this.publicKey = publicKey;
   }

   @Generated
   public void setVerifyToken(byte[] verifyToken) {
      this.verifyToken = verifyToken;
   }

   @Generated
   public void setShouldAuthenticate(boolean shouldAuthenticate) {
      this.shouldAuthenticate = shouldAuthenticate;
   }

   @Generated
   public String toString() {
      String var10000 = this.getServerId();
      return "EncryptionRequest(serverId=" + var10000 + ", publicKey=" + Arrays.toString(this.getPublicKey()) + ", verifyToken=" + Arrays.toString(this.getVerifyToken()) + ", shouldAuthenticate=" + this.isShouldAuthenticate() + ")";
   }

   @Generated
   public EncryptionRequest() {
   }

   @Generated
   public EncryptionRequest(String serverId, byte[] publicKey, byte[] verifyToken, boolean shouldAuthenticate) {
      this.serverId = serverId;
      this.publicKey = publicKey;
      this.verifyToken = verifyToken;
      this.shouldAuthenticate = shouldAuthenticate;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof EncryptionRequest)) {
         return false;
      } else {
         EncryptionRequest other = (EncryptionRequest)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.isShouldAuthenticate() != other.isShouldAuthenticate()) {
            return false;
         } else {
            Object this$serverId = this.getServerId();
            Object other$serverId = other.getServerId();
            if (this$serverId == null) {
               if (other$serverId != null) {
                  return false;
               }
            } else if (!this$serverId.equals(other$serverId)) {
               return false;
            }

            if (!Arrays.equals(this.getPublicKey(), other.getPublicKey())) {
               return false;
            } else if (!Arrays.equals(this.getVerifyToken(), other.getVerifyToken())) {
               return false;
            } else {
               return true;
            }
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof EncryptionRequest;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.isShouldAuthenticate() ? 79 : 97);
      Object $serverId = this.getServerId();
      result = result * 59 + ($serverId == null ? 43 : $serverId.hashCode());
      result = result * 59 + Arrays.hashCode(this.getPublicKey());
      result = result * 59 + Arrays.hashCode(this.getVerifyToken());
      return result;
   }
}
