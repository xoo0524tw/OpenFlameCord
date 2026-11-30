package net.md_5.bungee.api.event;

import lombok.Generated;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Event;

public class ServerSwitchEvent extends Event {
   private final ProxiedPlayer player;
   private final ServerInfo from;

   @Generated
   public ServerSwitchEvent(ProxiedPlayer player, ServerInfo from) {
      this.player = player;
      this.from = from;
   }

   @Generated
   public ProxiedPlayer getPlayer() {
      return this.player;
   }

   @Generated
   public ServerInfo getFrom() {
      return this.from;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getPlayer());
      return "ServerSwitchEvent(player=" + var10000 + ", from=" + String.valueOf(this.getFrom()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ServerSwitchEvent)) {
         return false;
      } else {
         ServerSwitchEvent other = (ServerSwitchEvent)o;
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

            Object this$from = this.getFrom();
            Object other$from = other.getFrom();
            if (this$from == null) {
               if (other$from != null) {
                  return false;
               }
            } else if (!this$from.equals(other$from)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ServerSwitchEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $player = this.getPlayer();
      result = result * 59 + ($player == null ? 43 : $player.hashCode());
      Object $from = this.getFrom();
      result = result * 59 + ($from == null ? 43 : $from.hashCode());
      return result;
   }
}
