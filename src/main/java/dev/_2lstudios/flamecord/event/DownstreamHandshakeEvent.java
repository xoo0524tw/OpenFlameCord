package dev._2lstudios.flamecord.event;

import lombok.Generated;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.AsyncEvent;
import net.md_5.bungee.protocol.packet.Handshake;

public class DownstreamHandshakeEvent extends AsyncEvent<DownstreamHandshakeEvent> {
   private Handshake originalHandshake;
   private Handshake modifiedHandshake;
   private ProxiedPlayer player;
   private ServerInfo server;

   public DownstreamHandshakeEvent(ProxiedPlayer player, Handshake originalHandshake, Handshake modifiedHandshake, ServerInfo server, Callback<DownstreamHandshakeEvent> done) {
      super(done);
      this.player = player;
      this.originalHandshake = originalHandshake;
      this.modifiedHandshake = modifiedHandshake;
      this.server = server;
   }

   @Generated
   public Handshake getOriginalHandshake() {
      return this.originalHandshake;
   }

   @Generated
   public Handshake getModifiedHandshake() {
      return this.modifiedHandshake;
   }

   @Generated
   public ProxiedPlayer getPlayer() {
      return this.player;
   }

   @Generated
   public ServerInfo getServer() {
      return this.server;
   }

   @Generated
   public void setOriginalHandshake(Handshake originalHandshake) {
      this.originalHandshake = originalHandshake;
   }

   @Generated
   public void setModifiedHandshake(Handshake modifiedHandshake) {
      this.modifiedHandshake = modifiedHandshake;
   }

   @Generated
   public void setPlayer(ProxiedPlayer player) {
      this.player = player;
   }

   @Generated
   public void setServer(ServerInfo server) {
      this.server = server;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getOriginalHandshake());
      return "DownstreamHandshakeEvent(originalHandshake=" + var10000 + ", modifiedHandshake=" + String.valueOf(this.getModifiedHandshake()) + ", player=" + String.valueOf(this.getPlayer()) + ", server=" + String.valueOf(this.getServer()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof DownstreamHandshakeEvent)) {
         return false;
      } else {
         DownstreamHandshakeEvent other = (DownstreamHandshakeEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$originalHandshake = this.getOriginalHandshake();
            Object other$originalHandshake = other.getOriginalHandshake();
            if (this$originalHandshake == null) {
               if (other$originalHandshake != null) {
                  return false;
               }
            } else if (!this$originalHandshake.equals(other$originalHandshake)) {
               return false;
            }

            Object this$modifiedHandshake = this.getModifiedHandshake();
            Object other$modifiedHandshake = other.getModifiedHandshake();
            if (this$modifiedHandshake == null) {
               if (other$modifiedHandshake != null) {
                  return false;
               }
            } else if (!this$modifiedHandshake.equals(other$modifiedHandshake)) {
               return false;
            }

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
      return other instanceof DownstreamHandshakeEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $originalHandshake = this.getOriginalHandshake();
      result = result * 59 + ($originalHandshake == null ? 43 : $originalHandshake.hashCode());
      Object $modifiedHandshake = this.getModifiedHandshake();
      result = result * 59 + ($modifiedHandshake == null ? 43 : $modifiedHandshake.hashCode());
      Object $player = this.getPlayer();
      result = result * 59 + ($player == null ? 43 : $player.hashCode());
      Object $server = this.getServer();
      result = result * 59 + ($server == null ? 43 : $server.hashCode());
      return result;
   }
}
