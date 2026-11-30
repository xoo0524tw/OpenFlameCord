package net.md_5.bungee.api.event;

import lombok.Generated;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Event;

public class PlayerDisconnectEvent extends Event {
   private final ProxiedPlayer player;

   @Generated
   public PlayerDisconnectEvent(ProxiedPlayer player) {
      this.player = player;
   }

   @Generated
   public ProxiedPlayer getPlayer() {
      return this.player;
   }

   @Generated
   public String toString() {
      return "PlayerDisconnectEvent(player=" + String.valueOf(this.getPlayer()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PlayerDisconnectEvent)) {
         return false;
      } else {
         PlayerDisconnectEvent other = (PlayerDisconnectEvent)o;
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

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PlayerDisconnectEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $player = this.getPlayer();
      result = result * 59 + ($player == null ? 43 : $player.hashCode());
      return result;
   }
}
