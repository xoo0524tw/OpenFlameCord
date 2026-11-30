package net.md_5.bungee.api.event;

import lombok.Generated;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.api.plugin.Event;

public class ServerConnectedEvent extends Event {
   private final ProxiedPlayer player;
   private final Server server;

   @Generated
   public ServerConnectedEvent(ProxiedPlayer player, Server server) {
      this.player = player;
      this.server = server;
   }

   @Generated
   public ProxiedPlayer getPlayer() {
      return this.player;
   }

   @Generated
   public Server getServer() {
      return this.server;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getPlayer());
      return "ServerConnectedEvent(player=" + var10000 + ", server=" + String.valueOf(this.getServer()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ServerConnectedEvent)) {
         return false;
      } else {
         ServerConnectedEvent other = (ServerConnectedEvent)o;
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

            Object this$server = this.getServer();
            Object other$server = other.getServer();
            if (this$server == null) {
               if (other$server != null) {
                  return false;
               }
            } else if (!this$server.equals(other$server)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ServerConnectedEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $player = this.getPlayer();
      result = result * 59 + ($player == null ? 43 : $player.hashCode());
      Object $server = this.getServer();
      result = result * 59 + ($server == null ? 43 : $server.hashCode());
      return result;
   }
}
