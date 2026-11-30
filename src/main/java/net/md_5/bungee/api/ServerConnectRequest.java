package net.md_5.bungee.api;

import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.event.ServerConnectEvent;

public class ServerConnectRequest {
   private final @NonNull ServerInfo target;
   private final ServerConnectEvent.@NonNull Reason reason;
   private final Callback<Result> callback;
   private int connectTimeout;
   private boolean retry;
   private boolean sendFeedback;

   @Generated
   ServerConnectRequest(@NonNull ServerInfo target, ServerConnectEvent.@NonNull Reason reason, Callback<Result> callback, int connectTimeout, boolean retry, boolean sendFeedback) {
      if (target == null) {
         throw new NullPointerException("target is marked non-null but is null");
      } else if (reason == null) {
         throw new NullPointerException("reason is marked non-null but is null");
      } else {
         this.target = target;
         this.reason = reason;
         this.callback = callback;
         this.connectTimeout = connectTimeout;
         this.retry = retry;
         this.sendFeedback = sendFeedback;
      }
   }

   @Generated
   public static Builder builder() {
      return new Builder();
   }

   @Generated
   public @NonNull ServerInfo getTarget() {
      return this.target;
   }

   @Generated
   public ServerConnectEvent.@NonNull Reason getReason() {
      return this.reason;
   }

   @Generated
   public Callback<Result> getCallback() {
      return this.callback;
   }

   @Generated
   public int getConnectTimeout() {
      return this.connectTimeout;
   }

   @Generated
   public boolean isRetry() {
      return this.retry;
   }

   @Generated
   public boolean isSendFeedback() {
      return this.sendFeedback;
   }

   @Generated
   public void setConnectTimeout(int connectTimeout) {
      this.connectTimeout = connectTimeout;
   }

   @Generated
   public void setRetry(boolean retry) {
      this.retry = retry;
   }

   @Generated
   public void setSendFeedback(boolean sendFeedback) {
      this.sendFeedback = sendFeedback;
   }

   public static enum Result {
      EVENT_CANCEL,
      ALREADY_CONNECTED,
      ALREADY_CONNECTING,
      SUCCESS,
      FAIL;
   }

   public static class Builder {
      @Generated
      private ServerInfo target;
      @Generated
      private ServerConnectEvent.Reason reason;
      @Generated
      private Callback<Result> callback;
      @Generated
      private boolean retry;
      @Generated
      private boolean sendFeedback;
      private int connectTimeout = ProxyServer.getInstance().getConfig().getServerConnectTimeout();
      private boolean isSendFeedback = true;

      @Generated
      Builder() {
      }

      @Generated
      public Builder target(@NonNull ServerInfo target) {
         if (target == null) {
            throw new NullPointerException("target is marked non-null but is null");
         } else {
            this.target = target;
            return this;
         }
      }

      @Generated
      public Builder reason(ServerConnectEvent.@NonNull Reason reason) {
         if (reason == null) {
            throw new NullPointerException("reason is marked non-null but is null");
         } else {
            this.reason = reason;
            return this;
         }
      }

      @Generated
      public Builder callback(Callback<Result> callback) {
         this.callback = callback;
         return this;
      }

      @Generated
      public Builder connectTimeout(int connectTimeout) {
         this.connectTimeout = connectTimeout;
         return this;
      }

      @Generated
      public Builder retry(boolean retry) {
         this.retry = retry;
         return this;
      }

      @Generated
      public Builder sendFeedback(boolean sendFeedback) {
         this.sendFeedback = sendFeedback;
         return this;
      }

      @Generated
      public ServerConnectRequest build() {
         return new ServerConnectRequest(this.target, this.reason, this.callback, this.connectTimeout, this.retry, this.sendFeedback);
      }

      @Generated
      public String toString() {
         String var10000 = String.valueOf(this.target);
         return "ServerConnectRequest.Builder(target=" + var10000 + ", reason=" + String.valueOf(this.reason) + ", callback=" + String.valueOf(this.callback) + ", connectTimeout=" + this.connectTimeout + ", retry=" + this.retry + ", sendFeedback=" + this.sendFeedback + ")";
      }
   }
}
