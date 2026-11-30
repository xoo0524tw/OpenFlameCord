package net.md_5.bungee.api.event;

import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Cancellable;
import net.md_5.bungee.api.plugin.Event;

public class ServerKickEvent extends Event implements Cancellable {
   private boolean cancelled;
   private final ProxiedPlayer player;
   private final ServerInfo kickedFrom;
   private BaseComponent reason;
   private ServerInfo cancelServer;
   private State state;
   private Cause cause;

   /** @deprecated */
   @Deprecated
   public ServerKickEvent(ProxiedPlayer player, BaseComponent[] kickReasonComponent, ServerInfo cancelServer) {
      this(player, kickReasonComponent, cancelServer, ServerKickEvent.State.UNKNOWN);
   }

   /** @deprecated */
   @Deprecated
   public ServerKickEvent(ProxiedPlayer player, BaseComponent[] kickReasonComponent, ServerInfo cancelServer, State state) {
      this(player, player.getServer().getInfo(), kickReasonComponent, cancelServer, state);
   }

   /** @deprecated */
   @Deprecated
   public ServerKickEvent(ProxiedPlayer player, ServerInfo kickedFrom, BaseComponent[] kickReasonComponent, ServerInfo cancelServer, State state) {
      this(player, kickedFrom, TextComponent.fromArray(kickReasonComponent), cancelServer, state);
   }

   /** @deprecated */
   @Deprecated
   public ServerKickEvent(ProxiedPlayer player, ServerInfo kickedFrom, BaseComponent kickReasonComponent, ServerInfo cancelServer, State state) {
      this(player, kickedFrom, kickReasonComponent, cancelServer, state, ServerKickEvent.Cause.UNKNOWN);
   }

   public ServerKickEvent(ProxiedPlayer player, ServerInfo kickedFrom, BaseComponent[] reason, ServerInfo cancelServer, State state, Cause cause) {
      this(player, kickedFrom, TextComponent.fromArray(reason), cancelServer, state, cause);
   }

   public ServerKickEvent(ProxiedPlayer player, ServerInfo kickedFrom, BaseComponent reason, ServerInfo cancelServer, State state, Cause cause) {
      this.player = player;
      this.kickedFrom = kickedFrom;
      this.reason = reason;
      this.cancelServer = cancelServer;
      this.state = state;
      this.cause = cause;
   }

   /** @deprecated */
   @Deprecated
   public String getKickReason() {
      return BaseComponent.toLegacyText(this.getReason());
   }

   /** @deprecated */
   @Deprecated
   public void setKickReason(String reason) {
      this.setReason(TextComponent.fromLegacy(reason));
   }

   /** @deprecated */
   @Deprecated
   public BaseComponent[] getKickReasonComponent() {
      return new BaseComponent[]{this.getReason()};
   }

   /** @deprecated */
   @Deprecated
   public void setKickReasonComponent(BaseComponent[] kickReasonComponent) {
      this.setReason(TextComponent.fromArray(kickReasonComponent));
   }

   @Generated
   public boolean isCancelled() {
      return this.cancelled;
   }

   @Generated
   public ProxiedPlayer getPlayer() {
      return this.player;
   }

   @Generated
   public ServerInfo getKickedFrom() {
      return this.kickedFrom;
   }

   @Generated
   public BaseComponent getReason() {
      return this.reason;
   }

   @Generated
   public ServerInfo getCancelServer() {
      return this.cancelServer;
   }

   @Generated
   public State getState() {
      return this.state;
   }

   @Generated
   public Cause getCause() {
      return this.cause;
   }

   @Generated
   public void setCancelled(boolean cancelled) {
      this.cancelled = cancelled;
   }

   @Generated
   public void setReason(BaseComponent reason) {
      this.reason = reason;
   }

   @Generated
   public void setCancelServer(ServerInfo cancelServer) {
      this.cancelServer = cancelServer;
   }

   @Generated
   public void setState(State state) {
      this.state = state;
   }

   @Generated
   public void setCause(Cause cause) {
      this.cause = cause;
   }

   @Generated
   public String toString() {
      boolean var10000 = this.isCancelled();
      return "ServerKickEvent(cancelled=" + var10000 + ", player=" + String.valueOf(this.getPlayer()) + ", kickedFrom=" + String.valueOf(this.getKickedFrom()) + ", reason=" + String.valueOf(this.getReason()) + ", cancelServer=" + String.valueOf(this.getCancelServer()) + ", state=" + String.valueOf(this.getState()) + ", cause=" + String.valueOf(this.getCause()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ServerKickEvent)) {
         return false;
      } else {
         ServerKickEvent other = (ServerKickEvent)o;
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

            Object this$kickedFrom = this.getKickedFrom();
            Object other$kickedFrom = other.getKickedFrom();
            if (this$kickedFrom == null) {
               if (other$kickedFrom != null) {
                  return false;
               }
            } else if (!this$kickedFrom.equals(other$kickedFrom)) {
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

            Object this$cancelServer = this.getCancelServer();
            Object other$cancelServer = other.getCancelServer();
            if (this$cancelServer == null) {
               if (other$cancelServer != null) {
                  return false;
               }
            } else if (!this$cancelServer.equals(other$cancelServer)) {
               return false;
            }

            Object this$state = this.getState();
            Object other$state = other.getState();
            if (this$state == null) {
               if (other$state != null) {
                  return false;
               }
            } else if (!this$state.equals(other$state)) {
               return false;
            }

            Object this$cause = this.getCause();
            Object other$cause = other.getCause();
            if (this$cause == null) {
               if (other$cause != null) {
                  return false;
               }
            } else if (!this$cause.equals(other$cause)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ServerKickEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.isCancelled() ? 79 : 97);
      Object $player = this.getPlayer();
      result = result * 59 + ($player == null ? 43 : $player.hashCode());
      Object $kickedFrom = this.getKickedFrom();
      result = result * 59 + ($kickedFrom == null ? 43 : $kickedFrom.hashCode());
      Object $reason = this.getReason();
      result = result * 59 + ($reason == null ? 43 : $reason.hashCode());
      Object $cancelServer = this.getCancelServer();
      result = result * 59 + ($cancelServer == null ? 43 : $cancelServer.hashCode());
      Object $state = this.getState();
      result = result * 59 + ($state == null ? 43 : $state.hashCode());
      Object $cause = this.getCause();
      result = result * 59 + ($cause == null ? 43 : $cause.hashCode());
      return result;
   }

   public static enum State {
      CONNECTING,
      CONNECTED,
      UNKNOWN;
   }

   public static enum Cause {
      SERVER,
      LOST_CONNECTION,
      EXCEPTION,
      UNKNOWN;
   }
}
