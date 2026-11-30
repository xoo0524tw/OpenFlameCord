package net.md_5.bungee.api.event;

import lombok.Generated;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.connection.PendingConnection;
import net.md_5.bungee.api.plugin.Cancellable;

public class PreLoginEvent extends AsyncEvent<PreLoginEvent> implements Cancellable {
   private boolean cancelled;
   private BaseComponent reason;
   private final PendingConnection connection;

   public PreLoginEvent(PendingConnection connection, Callback<PreLoginEvent> done) {
      super(done);
      this.connection = connection;
   }

   /** @deprecated */
   @Deprecated
   public String getCancelReason() {
      return BaseComponent.toLegacyText(this.getReason());
   }

   /** @deprecated */
   @Deprecated
   public void setCancelReason(String cancelReason) {
      this.setReason(TextComponent.fromLegacy(cancelReason));
   }

   /** @deprecated */
   @Deprecated
   public BaseComponent[] getCancelReasonComponents() {
      return new BaseComponent[]{this.getReason()};
   }

   /** @deprecated */
   @Deprecated
   public void setCancelReason(BaseComponent... cancelReason) {
      this.setReason(TextComponent.fromArray(cancelReason));
   }

   @Generated
   public boolean isCancelled() {
      return this.cancelled;
   }

   @Generated
   public BaseComponent getReason() {
      return this.reason;
   }

   @Generated
   public PendingConnection getConnection() {
      return this.connection;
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
   public String toString() {
      boolean var10000 = this.isCancelled();
      return "PreLoginEvent(cancelled=" + var10000 + ", reason=" + String.valueOf(this.getReason()) + ", connection=" + String.valueOf(this.getConnection()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PreLoginEvent)) {
         return false;
      } else {
         PreLoginEvent other = (PreLoginEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.isCancelled() != other.isCancelled()) {
            return false;
         } else {
            Object this$reason = this.getReason();
            Object other$reason = other.getReason();
            if (this$reason == null) {
               if (other$reason != null) {
                  return false;
               }
            } else if (!this$reason.equals(other$reason)) {
               return false;
            }

            Object this$connection = this.getConnection();
            Object other$connection = other.getConnection();
            if (this$connection == null) {
               if (other$connection != null) {
                  return false;
               }
            } else if (!this$connection.equals(other$connection)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PreLoginEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.isCancelled() ? 79 : 97);
      Object $reason = this.getReason();
      result = result * 59 + ($reason == null ? 43 : $reason.hashCode());
      Object $connection = this.getConnection();
      result = result * 59 + ($connection == null ? 43 : $connection.hashCode());
      return result;
   }
}
