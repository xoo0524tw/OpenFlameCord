package net.md_5.bungee.api.event;

import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Event;

public class ServerDisconnectEvent extends Event {
   private final @NonNull ProxiedPlayer player;
   private final @NonNull ServerInfo target;

   @Generated
   public @NonNull ProxiedPlayer getPlayer() {
      return this.player;
   }

   @Generated
   public @NonNull ServerInfo getTarget() {
      return this.target;
   }

   @Generated
   public ServerDisconnectEvent(@NonNull ProxiedPlayer player, @NonNull ServerInfo target) {
      if (player == null) {
         throw new NullPointerException("player is marked non-null but is null");
      } else if (target == null) {
         throw new NullPointerException("target is marked non-null but is null");
      } else {
         this.player = player;
         this.target = target;
      }
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getPlayer());
      return "ServerDisconnectEvent(player=" + var10000 + ", target=" + String.valueOf(this.getTarget()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ServerDisconnectEvent)) {
         return false;
      } else {
         ServerDisconnectEvent other = (ServerDisconnectEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$player = this.getPlayer();
            Object other$player = other.getPlayer();
            if (this$player == null) {
               if (other$player != null) {
                  return false;
               }
            } else if (!this$player.equals(other$player)) {
               return false;
            }

            Object this$target = this.getTarget();
            Object other$target = other.getTarget();
            if (this$target == null) {
               if (other$target != null) {
                  return false;
               }
            } else if (!this$target.equals(other$target)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ServerDisconnectEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $player = this.getPlayer();
      result = result * 59 + ($player == null ? 43 : $player.hashCode());
      Object $target = this.getTarget();
      result = result * 59 + ($target == null ? 43 : $target.hashCode());
      return result;
   }
}
