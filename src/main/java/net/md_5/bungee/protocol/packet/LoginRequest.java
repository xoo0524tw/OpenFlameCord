package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.data.PlayerPublicKey;

public class LoginRequest extends DefinedPacket {
   private String data;
   private PlayerPublicKey publicKey;
   private UUID uuid;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.data = readString(buf, 16);
      if (protocolVersion >= 759 && protocolVersion < 761) {
         this.publicKey = readPublicKey(buf);
      }

      if (protocolVersion >= 760 && buf.isReadable() && (protocolVersion >= 764 || buf.readBoolean())) {
         this.uuid = readUUID(buf);
      }

   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeString(this.data, buf);
      if (protocolVersion >= 759 && protocolVersion < 761) {
         writePublicKey(this.publicKey, buf);
      }

      if (protocolVersion >= 760) {
         if (protocolVersion >= 764) {
            writeUUID(this.uuid, buf);
         } else if (this.uuid != null) {
            buf.writeBoolean(true);
            writeUUID(this.uuid, buf);
         } else {
            buf.writeBoolean(false);
         }
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   public int expectedMaxLength(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      return protocolVersion >= 759 ? 1089 : 65;
   }

   @Generated
   public String getData() {
      return this.data;
   }

   @Generated
   public PlayerPublicKey getPublicKey() {
      return this.publicKey;
   }

   @Generated
   public UUID getUuid() {
      return this.uuid;
   }

   @Generated
   public void setData(String data) {
      this.data = data;
   }

   @Generated
   public void setPublicKey(PlayerPublicKey publicKey) {
      this.publicKey = publicKey;
   }

   @Generated
   public void setUuid(UUID uuid) {
      this.uuid = uuid;
   }

   @Generated
   public String toString() {
      String var10000 = this.getData();
      return "LoginRequest(data=" + var10000 + ", publicKey=" + String.valueOf(this.getPublicKey()) + ", uuid=" + String.valueOf(this.getUuid()) + ")";
   }

   @Generated
   public LoginRequest() {
   }

   @Generated
   public LoginRequest(String data, PlayerPublicKey publicKey, UUID uuid) {
      this.data = data;
      this.publicKey = publicKey;
      this.uuid = uuid;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof LoginRequest)) {
         return false;
      } else {
         LoginRequest other = (LoginRequest)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$data = this.getData();
            Object other$data = other.getData();
            if (this$data == null) {
               if (other$data != null) {
                  return false;
               }
            } else if (!this$data.equals(other$data)) {
               return false;
            }

            Object this$publicKey = this.getPublicKey();
            Object other$publicKey = other.getPublicKey();
            if (this$publicKey == null) {
               if (other$publicKey != null) {
                  return false;
               }
            } else if (!this$publicKey.equals(other$publicKey)) {
               return false;
            }

            Object this$uuid = this.getUuid();
            Object other$uuid = other.getUuid();
            if (this$uuid == null) {
               if (other$uuid != null) {
                  return false;
               }
            } else if (!this$uuid.equals(other$uuid)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof LoginRequest;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $data = this.getData();
      result = result * 59 + ($data == null ? 43 : $data.hashCode());
      Object $publicKey = this.getPublicKey();
      result = result * 59 + ($publicKey == null ? 43 : $publicKey.hashCode());
      Object $uuid = this.getUuid();
      result = result * 59 + ($uuid == null ? 43 : $uuid.hashCode());
      return result;
   }
}
