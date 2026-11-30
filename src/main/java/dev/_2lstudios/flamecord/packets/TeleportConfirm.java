package dev._2lstudios.flamecord.packets;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class TeleportConfirm extends DefinedPacket {
   int teleportId;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.teleportId = DefinedPacket.readVarInt(buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public int getTeleportId() {
      return this.teleportId;
   }

   @Generated
   public void setTeleportId(int teleportId) {
      this.teleportId = teleportId;
   }

   @Generated
   public String toString() {
      return "TeleportConfirm(teleportId=" + this.getTeleportId() + ")";
   }

   @Generated
   public TeleportConfirm() {
   }

   @Generated
   public TeleportConfirm(int teleportId) {
      this.teleportId = teleportId;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof TeleportConfirm)) {
         return false;
      } else {
         TeleportConfirm other = (TeleportConfirm)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return this.getTeleportId() == other.getTeleportId();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof TeleportConfirm;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getTeleportId();
      return result;
   }
}
