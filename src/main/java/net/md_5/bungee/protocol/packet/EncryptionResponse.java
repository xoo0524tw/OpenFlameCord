package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class EncryptionResponse extends DefinedPacket {
   private byte[] sharedSecret;
   private byte[] verifyToken;
   private EncryptionData encryptionData;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (ProtocolConstants.isBeforeOrEq(protocolVersion, 5)) {
         this.sharedSecret = v17readArray(buf);
         this.verifyToken = v17readArray(buf);
      } else {
         this.sharedSecret = readArray(buf, 128);
         if (protocolVersion >= 759 && protocolVersion < 761 && !buf.readBoolean()) {
            this.encryptionData = new EncryptionData(buf.readLong(), readArray(buf));
         } else {
            this.verifyToken = readArray(buf, 128);
         }

      }
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (ProtocolConstants.isBeforeOrEq(protocolVersion, 5)) {
         v17writeArray(this.sharedSecret, buf, false);
         v17writeArray(this.verifyToken, buf, false);
      } else {
         writeArray(this.sharedSecret, buf);
         if (this.verifyToken != null) {
            if (protocolVersion >= 759 && protocolVersion <= 761) {
               buf.writeBoolean(true);
            }

            writeArray(this.verifyToken, buf);
         } else {
            if (protocolVersion >= 759 && protocolVersion <= 761) {
               buf.writeBoolean(false);
            }

            buf.writeLong(this.encryptionData.getSalt());
            writeArray(this.encryptionData.getSignature(), buf);
         }

      }
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   public int expectedMaxLength(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      return protocolVersion >= 759 ? -1 : 260;
   }

   public int expectedMinLength(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      return this.expectedMaxLength(buf, direction, protocolVersion);
   }

   @Generated
   public byte[] getSharedSecret() {
      return this.sharedSecret;
   }

   @Generated
   public byte[] getVerifyToken() {
      return this.verifyToken;
   }

   @Generated
   public EncryptionData getEncryptionData() {
      return this.encryptionData;
   }

   @Generated
   public void setSharedSecret(byte[] sharedSecret) {
      this.sharedSecret = sharedSecret;
   }

   @Generated
   public void setVerifyToken(byte[] verifyToken) {
      this.verifyToken = verifyToken;
   }

   @Generated
   public void setEncryptionData(EncryptionData encryptionData) {
      this.encryptionData = encryptionData;
   }

   @Generated
   public String toString() {
      String var10000 = Arrays.toString(this.getSharedSecret());
      return "EncryptionResponse(sharedSecret=" + var10000 + ", verifyToken=" + Arrays.toString(this.getVerifyToken()) + ", encryptionData=" + String.valueOf(this.getEncryptionData()) + ")";
   }

   @Generated
   public EncryptionResponse() {
   }

   @Generated
   public EncryptionResponse(byte[] sharedSecret, byte[] verifyToken, EncryptionData encryptionData) {
      this.sharedSecret = sharedSecret;
      this.verifyToken = verifyToken;
      this.encryptionData = encryptionData;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof EncryptionResponse)) {
         return false;
      } else {
         EncryptionResponse other = (EncryptionResponse)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!Arrays.equals(this.getSharedSecret(), other.getSharedSecret())) {
            return false;
         } else if (!Arrays.equals(this.getVerifyToken(), other.getVerifyToken())) {
            return false;
         } else {
            Object this$encryptionData = this.getEncryptionData();
            Object other$encryptionData = other.getEncryptionData();
            if (this$encryptionData == null) {
               if (other$encryptionData != null) {
                  return false;
               }
            } else if (!this$encryptionData.equals(other$encryptionData)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof EncryptionResponse;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + Arrays.hashCode(this.getSharedSecret());
      result = result * 59 + Arrays.hashCode(this.getVerifyToken());
      Object $encryptionData = this.getEncryptionData();
      result = result * 59 + ($encryptionData == null ? 43 : $encryptionData.hashCode());
      return result;
   }

   public static class EncryptionData {
      private final long salt;
      private final byte[] signature;

      @Generated
      public EncryptionData(long salt, byte[] signature) {
         this.salt = salt;
         this.signature = signature;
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
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof EncryptionData)) {
            return false;
         } else {
            EncryptionData other = (EncryptionData)o;
            if (!other.canEqual(this)) {
               return false;
            } else if (this.getSalt() != other.getSalt()) {
               return false;
            } else {
               return Arrays.equals(this.getSignature(), other.getSignature());
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof EncryptionData;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         long $salt = this.getSalt();
         result = result * 59 + (int)($salt >>> 32 ^ $salt);
         result = result * 59 + Arrays.hashCode(this.getSignature());
         return result;
      }

      @Generated
      public String toString() {
         long var10000 = this.getSalt();
         return "EncryptionResponse.EncryptionData(salt=" + var10000 + ", signature=" + Arrays.toString(this.getSignature()) + ")";
      }
   }
}
