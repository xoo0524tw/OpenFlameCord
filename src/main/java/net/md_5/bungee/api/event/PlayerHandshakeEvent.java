package net.md_5.bungee.api.event;

import lombok.Generated;
import net.md_5.bungee.api.connection.PendingConnection;
import net.md_5.bungee.api.plugin.Cancellable;
import net.md_5.bungee.api.plugin.Event;
import net.md_5.bungee.protocol.packet.Handshake;

public class PlayerHandshakeEvent extends Event implements Cancellable {
   private boolean cancelled = false;
   private final PendingConnection connection;
   private final Handshake handshake;

   public PlayerHandshakeEvent(PendingConnection connection, Handshake handshake) {
      this.connection = connection;
      this.handshake = handshake;
   }

   @Generated
   public PendingConnection getConnection() {
      return this.connection;
   }

   @Generated
   public Handshake getHandshake() {
      return this.handshake;
   }

   @Generated
   public String toString() {
      boolean var10000 = this.isCancelled();
      return "PlayerHandshakeEvent(cancelled=" + var10000 + ", connection=" + String.valueOf(this.getConnection()) + ", handshake=" + String.valueOf(this.getHandshake()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PlayerHandshakeEvent)) {
         return false;
      } else {
         PlayerHandshakeEvent other = (PlayerHandshakeEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.isCancelled() != other.isCancelled()) {
            return false;
         } else {
            Object this$connection = this.getConnection();
            Object other$connection = other.getConnection();
            if (this$connection == null) {
               if (other$connection != null) {
                  return false;
               }
            } else if (!this$connection.equals(other$connection)) {
               return false;
            }

            Object this$handshake = this.getHandshake();
            Object other$handshake = other.getHandshake();
            if (this$handshake == null) {
               if (other$handshake != null) {
                  return false;
               }
            } else if (!this$handshake.equals(other$handshake)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PlayerHandshakeEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.isCancelled() ? 79 : 97);
      Object $connection = this.getConnection();
      result = result * 59 + ($connection == null ? 43 : $connection.hashCode());
      Object $handshake = this.getHandshake();
      result = result * 59 + ($handshake == null ? 43 : $handshake.hashCode());
      return result;
   }

   @Generated
   public boolean isCancelled() {
      return this.cancelled;
   }

   @Generated
   public void setCancelled(boolean cancelled) {
      this.cancelled = cancelled;
   }
}
