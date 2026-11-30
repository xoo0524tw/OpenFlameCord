package net.md_5.bungee.api.event;

import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.ServerConnectRequest;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Cancellable;
import net.md_5.bungee.api.plugin.Event;

public class ServerConnectEvent extends Event implements Cancellable {
   private final ProxiedPlayer player;
   private @NonNull ServerInfo target;
   private final Reason reason;
   private final ServerConnectRequest request;
   private boolean cancelled;

   /** @deprecated */
   @Deprecated
   public ServerConnectEvent(ProxiedPlayer player, ServerInfo target) {
      this(player, target, ServerConnectEvent.Reason.UNKNOWN);
   }

   /** @deprecated */
   @Deprecated
   public ServerConnectEvent(ProxiedPlayer player, ServerInfo target, Reason reason) {
      this(player, target, reason, (ServerConnectRequest)null);
   }

   public ServerConnectEvent(ProxiedPlayer player, ServerInfo target, Reason reason, ServerConnectRequest request) {
      this.player = player;
      this.target = target;
      this.reason = reason;
      this.request = request;
   }

   @Generated
   public ProxiedPlayer getPlayer() {
      return this.player;
   }

   @Generated
   public @NonNull ServerInfo getTarget() {
      return this.target;
   }

   @Generated
   public Reason getReason() {
      return this.reason;
   }

   @Generated
   public ServerConnectRequest getRequest() {
      return this.request;
   }

   @Generated
   public boolean isCancelled() {
      return this.cancelled;
   }

   @Generated
   public void setTarget(@NonNull ServerInfo target) {
      if (target == null) {
         throw new NullPointerException("target is marked non-null but is null");
      } else {
         this.target = target;
      }
   }

   @Generated
   public void setCancelled(boolean cancelled) {
      this.cancelled = cancelled;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getPlayer());
      return "ServerConnectEvent(player=" + var10000 + ", target=" + String.valueOf(this.getTarget()) + ", reason=" + String.valueOf(this.getReason()) + ", request=" + String.valueOf(this.getRequest()) + ", cancelled=" + this.isCancelled() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ServerConnectEvent)) {
         return false;
      } else {
         ServerConnectEvent other = (ServerConnectEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.isCancelled() != other.isCancelled()) {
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

            Object this$reason = this.getReason();
            Object other$reason = other.getReason();
            if (this$reason == null) {
               if (other$reason != null) {
                  return false;
               }
            } else if (!this$reason.equals(other$reason)) {
               return false;
            }

            Object this$request = this.getRequest();
            Object other$request = other.getRequest();
            if (this$request == null) {
               if (other$request != null) {
                  return false;
               }
            } else if (!this$request.equals(other$request)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ServerConnectEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.isCancelled() ? 79 : 97);
      Object $player = this.getPlayer();
      result = result * 59 + ($player == null ? 43 : $player.hashCode());
      Object $target = this.getTarget();
      result = result * 59 + ($target == null ? 43 : $target.hashCode());
      Object $reason = this.getReason();
      result = result * 59 + ($reason == null ? 43 : $reason.hashCode());
      Object $request = this.getRequest();
      result = result * 59 + ($request == null ? 43 : $request.hashCode());
      return result;
   }

   public static enum Reason {
      LOBBY_FALLBACK,
      COMMAND,
      SERVER_DOWN_REDIRECT,
      KICK_REDIRECT,
      PLUGIN_MESSAGE,
      JOIN_PROXY,
      PLUGIN,
      UNKNOWN;
   }
}
