package net.md_5.bungee.api.event;

import lombok.Generated;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.connection.PendingConnection;
import net.md_5.bungee.api.plugin.Cancellable;
import net.md_5.bungee.connection.LoginResult;

public class LoginEvent extends AsyncEvent<LoginEvent> implements Cancellable {
   private boolean cancelled;
   private BaseComponent reason;
   private LoginResult loginResult;
   private final PendingConnection connection;

   public LoginEvent(PendingConnection connection, Callback<LoginEvent> done) {
      super(done);
      this.connection = connection;
   }

   public LoginEvent(PendingConnection connection, Callback<LoginEvent> done, LoginResult loginResult) {
      super(done);
      this.connection = connection;
      this.loginResult = loginResult;
   }

   /** @deprecated */
   @Deprecated
   public String getCancelReason() {
      return TextComponent.toLegacyText(new BaseComponent[]{this.getReason()});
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
   public LoginResult getLoginResult() {
      return this.loginResult;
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
   public void setLoginResult(LoginResult loginResult) {
      this.loginResult = loginResult;
   }

   @Generated
   public String toString() {
      boolean var10000 = this.isCancelled();
      return "LoginEvent(cancelled=" + var10000 + ", reason=" + String.valueOf(this.getReason()) + ", loginResult=" + String.valueOf(this.getLoginResult()) + ", connection=" + String.valueOf(this.getConnection()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof LoginEvent)) {
         return false;
      } else {
         LoginEvent other = (LoginEvent)o;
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

            Object this$loginResult = this.getLoginResult();
            Object other$loginResult = other.getLoginResult();
            if (this$loginResult == null) {
               if (other$loginResult != null) {
                  return false;
               }
            } else if (!this$loginResult.equals(other$loginResult)) {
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
      return other instanceof LoginEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.isCancelled() ? 79 : 97);
      Object $reason = this.getReason();
      result = result * 59 + ($reason == null ? 43 : $reason.hashCode());
      Object $loginResult = this.getLoginResult();
      result = result * 59 + ($loginResult == null ? 43 : $loginResult.hashCode());
      Object $connection = this.getConnection();
      result = result * 59 + ($connection == null ? 43 : $connection.hashCode());
      return result;
   }
}
