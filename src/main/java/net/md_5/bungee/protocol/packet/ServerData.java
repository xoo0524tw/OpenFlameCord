package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ServerData extends DefinedPacket {
   private BaseComponent motd;
   private Object icon;
   private boolean preview;
   private boolean enforceSecure;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion >= 762 || buf.readBoolean()) {
         this.motd = readBaseComponent(buf, protocolVersion);
      }

      if (buf.readBoolean()) {
         if (protocolVersion >= 762) {
            this.icon = readArray(buf);
         } else {
            this.icon = readString(buf);
         }
      }

      if (protocolVersion < 761) {
         this.preview = buf.readBoolean();
      }

      if (protocolVersion >= 760 && protocolVersion < 766) {
         this.enforceSecure = buf.readBoolean();
      }

   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (this.motd != null) {
         if (protocolVersion >= 762) {
            buf.writeBoolean(true);
         }

         writeBaseComponent(this.motd, buf, protocolVersion);
      } else {
         if (protocolVersion >= 762) {
            throw new IllegalArgumentException("MOTD required for this version");
         }

         buf.writeBoolean(false);
      }

      if (this.icon != null) {
         buf.writeBoolean(true);
         if (protocolVersion >= 762) {
            writeArray((byte[])this.icon, buf);
         } else {
            writeString((String)this.icon, buf);
         }
      } else {
         buf.writeBoolean(false);
      }

      if (protocolVersion < 761) {
         buf.writeBoolean(this.preview);
      }

      if (protocolVersion >= 760 && protocolVersion < 766) {
         buf.writeBoolean(this.enforceSecure);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public BaseComponent getMotd() {
      return this.motd;
   }

   @Generated
   public Object getIcon() {
      return this.icon;
   }

   @Generated
   public boolean isPreview() {
      return this.preview;
   }

   @Generated
   public boolean isEnforceSecure() {
      return this.enforceSecure;
   }

   @Generated
   public void setMotd(BaseComponent motd) {
      this.motd = motd;
   }

   @Generated
   public void setIcon(Object icon) {
      this.icon = icon;
   }

   @Generated
   public void setPreview(boolean preview) {
      this.preview = preview;
   }

   @Generated
   public void setEnforceSecure(boolean enforceSecure) {
      this.enforceSecure = enforceSecure;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getMotd());
      return "ServerData(motd=" + var10000 + ", icon=" + String.valueOf(this.getIcon()) + ", preview=" + this.isPreview() + ", enforceSecure=" + this.isEnforceSecure() + ")";
   }

   @Generated
   public ServerData() {
   }

   @Generated
   public ServerData(BaseComponent motd, Object icon, boolean preview, boolean enforceSecure) {
      this.motd = motd;
      this.icon = icon;
      this.preview = preview;
      this.enforceSecure = enforceSecure;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ServerData)) {
         return false;
      } else {
         ServerData other = (ServerData)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.isPreview() != other.isPreview()) {
            return false;
         } else if (this.isEnforceSecure() != other.isEnforceSecure()) {
            return false;
         } else {
            Object this$motd = this.getMotd();
            Object other$motd = other.getMotd();
            if (this$motd == null) {
               if (other$motd != null) {
                  return false;
               }
            } else if (!this$motd.equals(other$motd)) {
               return false;
            }

            Object this$icon = this.getIcon();
            Object other$icon = other.getIcon();
            if (this$icon == null) {
               if (other$icon != null) {
                  return false;
               }
            } else if (!this$icon.equals(other$icon)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ServerData;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.isPreview() ? 79 : 97);
      result = result * 59 + (this.isEnforceSecure() ? 79 : 97);
      Object $motd = this.getMotd();
      result = result * 59 + ($motd == null ? 43 : $motd.hashCode());
      Object $icon = this.getIcon();
      result = result * 59 + ($icon == null ? 43 : $icon.hashCode());
      return result;
   }
}
