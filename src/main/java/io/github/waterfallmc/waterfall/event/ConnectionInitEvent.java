package io.github.waterfallmc.waterfall.event;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import lombok.Generated;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.event.AsyncEvent;
import net.md_5.bungee.api.plugin.Cancellable;

public class ConnectionInitEvent extends AsyncEvent<ConnectionInitEvent> implements Cancellable {
   private final SocketAddress remoteAddress;
   private final ListenerInfo listener;
   private boolean isCancelled = false;

   public ConnectionInitEvent(SocketAddress remoteAddress, ListenerInfo listener, Callback<ConnectionInitEvent> done) {
      super(done);
      this.remoteAddress = remoteAddress;
      this.listener = listener;
   }

   public boolean isCancelled() {
      return this.isCancelled;
   }

   public void setCancelled(boolean cancel) {
      this.isCancelled = cancel;
   }

   /** @deprecated */
   @Deprecated
   public InetSocketAddress getRemoteAddress() {
      return (InetSocketAddress)this.remoteAddress;
   }

   public SocketAddress getRemoteSocketAddress() {
      return this.remoteAddress;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getRemoteAddress());
      return "ConnectionInitEvent(remoteAddress=" + var10000 + ", listener=" + String.valueOf(this.listener) + ", isCancelled=" + this.isCancelled() + ")";
   }
}
