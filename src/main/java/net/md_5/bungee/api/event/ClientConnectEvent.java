package net.md_5.bungee.api.event;

import java.net.SocketAddress;
import lombok.Generated;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.plugin.Cancellable;
import net.md_5.bungee.api.plugin.Event;

public class ClientConnectEvent extends Event implements Cancellable {
   private boolean cancelled;
   private final SocketAddress socketAddress;
   private final ListenerInfo listener;

   @Generated
   public ClientConnectEvent(SocketAddress socketAddress, ListenerInfo listener) {
      this.socketAddress = socketAddress;
      this.listener = listener;
   }

   @Generated
   public boolean isCancelled() {
      return this.cancelled;
   }

   @Generated
   public SocketAddress getSocketAddress() {
      return this.socketAddress;
   }

   @Generated
   public ListenerInfo getListener() {
      return this.listener;
   }

   @Generated
   public void setCancelled(boolean cancelled) {
      this.cancelled = cancelled;
   }

   @Generated
   public String toString() {
      boolean var10000 = this.isCancelled();
      return "ClientConnectEvent(cancelled=" + var10000 + ", socketAddress=" + String.valueOf(this.getSocketAddress()) + ", listener=" + String.valueOf(this.getListener()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ClientConnectEvent)) {
         return false;
      } else {
         ClientConnectEvent other = (ClientConnectEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.isCancelled() != other.isCancelled()) {
            return false;
         } else {
            Object this$socketAddress = this.getSocketAddress();
            Object other$socketAddress = other.getSocketAddress();
            if (this$socketAddress == null) {
               if (other$socketAddress != null) {
                  return false;
               }
            } else if (!this$socketAddress.equals(other$socketAddress)) {
               return false;
            }

            Object this$listener = this.getListener();
            Object other$listener = other.getListener();
            if (this$listener == null) {
               if (other$listener != null) {
                  return false;
               }
            } else if (!this$listener.equals(other$listener)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ClientConnectEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.isCancelled() ? 79 : 97);
      Object $socketAddress = this.getSocketAddress();
      result = result * 59 + ($socketAddress == null ? 43 : $socketAddress.hashCode());
      Object $listener = this.getListener();
      result = result * 59 + ($listener == null ? 43 : $listener.hashCode());
      return result;
   }
}
