package dev._2lstudios.flamecord.packets;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Player extends DefinedPacket {
   private boolean onGround;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion < 768) {
         this.onGround = buf.readBoolean();
      } else {
         short flags = buf.readUnsignedByte();
         this.onGround = (flags & 1) != 0;
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public boolean isOnGround() {
      return this.onGround;
   }

   @Generated
   public void setOnGround(boolean onGround) {
      this.onGround = onGround;
   }

   @Generated
   public String toString() {
      return "Player(onGround=" + this.isOnGround() + ")";
   }

   @Generated
   public Player() {
   }

   @Generated
   public Player(boolean onGround) {
      this.onGround = onGround;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Player)) {
         return false;
      } else {
         Player other = (Player)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return this.isOnGround() == other.isOnGround();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Player;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.isOnGround() ? 79 : 97);
      return result;
   }
}
