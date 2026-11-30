package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.UUID;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.data.Property;

public class LoginSuccess extends DefinedPacket {
   private UUID uuid;
   private String username;
   private Property[] properties;
   private UUID sessionId;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion <= 4) {
         this.uuid = readUndashedUUID(buf);
      } else if (protocolVersion >= 735) {
         this.uuid = readUUID(buf);
      } else {
         this.uuid = UUID.fromString(readString(buf));
      }

      this.username = readString(buf);
      if (protocolVersion >= 759) {
         this.properties = readProperties(buf);
      }

      if (protocolVersion >= 766 && protocolVersion < 768) {
         buf.readBoolean();
      }

      if (protocolVersion >= 776) {
         this.sessionId = readUUID(buf);
      }

   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion <= 4) {
         writeUndashedUUID(this.uuid.toString(), buf);
      } else if (protocolVersion >= 735) {
         writeUUID(this.uuid, buf);
      } else {
         writeString(this.uuid.toString(), buf);
      }

      writeString(this.username, buf);
      if (protocolVersion >= 759) {
         writeProperties(this.properties, buf);
      }

      if (protocolVersion >= 766 && protocolVersion < 768) {
         buf.writeBoolean(true);
      }

      if (protocolVersion >= 776) {
         writeUUID(this.sessionId, buf);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   private static UUID readUndashedUUID(ByteBuf buf) {
      return UUID.fromString((new StringBuilder(readString(buf))).insert(20, '-').insert(16, '-').insert(12, '-').insert(8, '-').toString());
   }

   private static void writeUndashedUUID(String uuid, ByteBuf buf) {
      writeString((new StringBuilder(32)).append(uuid, 0, 8).append(uuid, 9, 13).append(uuid, 14, 18).append(uuid, 19, 23).append(uuid, 24, 36).toString(), buf);
   }

   @Generated
   public UUID getUuid() {
      return this.uuid;
   }

   @Generated
   public String getUsername() {
      return this.username;
   }

   @Generated
   public Property[] getProperties() {
      return this.properties;
   }

   @Generated
   public UUID getSessionId() {
      return this.sessionId;
   }

   @Generated
   public void setUuid(UUID uuid) {
      this.uuid = uuid;
   }

   @Generated
   public void setUsername(String username) {
      this.username = username;
   }

   @Generated
   public void setProperties(Property[] properties) {
      this.properties = properties;
   }

   @Generated
   public void setSessionId(UUID sessionId) {
      this.sessionId = sessionId;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getUuid());
      return "LoginSuccess(uuid=" + var10000 + ", username=" + this.getUsername() + ", properties=" + Arrays.deepToString(this.getProperties()) + ", sessionId=" + String.valueOf(this.getSessionId()) + ")";
   }

   @Generated
   public LoginSuccess() {
   }

   @Generated
   public LoginSuccess(UUID uuid, String username, Property[] properties, UUID sessionId) {
      this.uuid = uuid;
      this.username = username;
      this.properties = properties;
      this.sessionId = sessionId;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof LoginSuccess)) {
         return false;
      } else {
         LoginSuccess other = (LoginSuccess)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$uuid = this.getUuid();
            Object other$uuid = other.getUuid();
            if (this$uuid == null) {
               if (other$uuid != null) {
                  return false;
               }
            } else if (!this$uuid.equals(other$uuid)) {
               return false;
            }

            Object this$username = this.getUsername();
            Object other$username = other.getUsername();
            if (this$username == null) {
               if (other$username != null) {
                  return false;
               }
            } else if (!this$username.equals(other$username)) {
               return false;
            }

            if (!Arrays.deepEquals(this.getProperties(), other.getProperties())) {
               return false;
            } else {
               Object this$sessionId = this.getSessionId();
               Object other$sessionId = other.getSessionId();
               if (this$sessionId == null) {
                  if (other$sessionId != null) {
                     return false;
                  }
               } else if (!this$sessionId.equals(other$sessionId)) {
                  return false;
               }

               return true;
            }
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof LoginSuccess;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $uuid = this.getUuid();
      result = result * 59 + ($uuid == null ? 43 : $uuid.hashCode());
      Object $username = this.getUsername();
      result = result * 59 + ($username == null ? 43 : $username.hashCode());
      result = result * 59 + Arrays.deepHashCode(this.getProperties());
      Object $sessionId = this.getSessionId();
      result = result * 59 + ($sessionId == null ? 43 : $sessionId.hashCode());
      return result;
   }
}
