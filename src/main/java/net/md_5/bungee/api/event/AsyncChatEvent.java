package net.md_5.bungee.api.event;

import java.util.Objects;
import lombok.Generated;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.plugin.Cancellable;

public final class AsyncChatEvent extends AsyncEvent<AsyncChatEvent> implements Cancellable {
   private final Connection sender;
   private final Connection receiver;
   private final String message;
   private volatile boolean cancelled;

   public AsyncChatEvent(Connection sender, Connection receiver, String message, Callback<AsyncChatEvent> done) {
      super(done);
      this.sender = (Connection)Objects.requireNonNull(sender, "sender");
      this.receiver = (Connection)Objects.requireNonNull(receiver, "receiver");
      this.message = (String)Objects.requireNonNull(message, "message");
   }

   public void setCancelled(boolean cancelled) {
      this.cancelled = cancelled;
   }

   @Generated
   public Connection getSender() {
      return this.sender;
   }

   @Generated
   public Connection getReceiver() {
      return this.receiver;
   }

   @Generated
   public String getMessage() {
      return this.message;
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "AsyncChatEvent(super=" + var10000 + ", sender=" + String.valueOf(this.getSender()) + ", receiver=" + String.valueOf(this.getReceiver()) + ", message=" + this.getMessage() + ", cancelled=" + this.isCancelled() + ")";
   }

   @Generated
   public boolean isCancelled() {
      return this.cancelled;
   }
}
