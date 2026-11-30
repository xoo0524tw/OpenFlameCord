package io.github.waterfallmc.waterfall.event;

import io.github.waterfallmc.waterfall.QueryResult;
import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.plugin.Event;

public class ProxyQueryEvent extends Event {
   private final @NonNull ListenerInfo listener;
   private @NonNull QueryResult result;

   @Generated
   public ProxyQueryEvent(@NonNull ListenerInfo listener, @NonNull QueryResult result) {
      if (listener == null) {
         throw new NullPointerException("listener is marked non-null but is null");
      } else if (result == null) {
         throw new NullPointerException("result is marked non-null but is null");
      } else {
         this.listener = listener;
         this.result = result;
      }
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ProxyQueryEvent)) {
         return false;
      } else {
         ProxyQueryEvent other = (ProxyQueryEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$listener = this.getListener();
            Object other$listener = other.getListener();
            if (this$listener == null) {
               if (other$listener != null) {
                  return false;
               }
            } else if (!this$listener.equals(other$listener)) {
               return false;
            }

            Object this$result = this.getResult();
            Object other$result = other.getResult();
            if (this$result == null) {
               if (other$result != null) {
                  return false;
               }
            } else if (!this$result.equals(other$result)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ProxyQueryEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $listener = this.getListener();
      result = result * 59 + ($listener == null ? 43 : $listener.hashCode());
      Object $result = this.getResult();
      result = result * 59 + ($result == null ? 43 : $result.hashCode());
      return result;
   }

   @Generated
   public @NonNull ListenerInfo getListener() {
      return this.listener;
   }

   @Generated
   public @NonNull QueryResult getResult() {
      return this.result;
   }

   @Generated
   public void setResult(@NonNull QueryResult result) {
      if (result == null) {
         throw new NullPointerException("result is marked non-null but is null");
      } else {
         this.result = result;
      }
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getListener());
      return "ProxyQueryEvent(listener=" + var10000 + ", result=" + String.valueOf(this.getResult()) + ")";
   }
}
