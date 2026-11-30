package net.md_5.bungee.api.event;

import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import lombok.Generated;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.plugin.Event;
import net.md_5.bungee.api.plugin.Plugin;

public class AsyncEvent<T> extends Event {
   private final Callback<T> done;
   private final Map<Plugin, AtomicInteger> intents = new ConcurrentHashMap();
   private final AtomicBoolean fired = new AtomicBoolean();
   private final AtomicInteger latch = new AtomicInteger();

   @SuppressWarnings("unchecked")
   public void postCall() {
      if (this.latch.get() == 0) {
         this.done.done((T)this, null);
      }

      this.fired.set(true);
   }

   public void registerIntent(Plugin plugin) {
      Preconditions.checkState(!this.fired.get(), "Event %s has already been fired", this);
      AtomicInteger intentCount = (AtomicInteger)this.intents.get(plugin);
      if (intentCount == null) {
         this.intents.put(plugin, new AtomicInteger(1));
      } else {
         intentCount.incrementAndGet();
      }

      this.latch.incrementAndGet();
   }

   @SuppressWarnings("unchecked")
   public void completeIntent(Plugin plugin) {
      AtomicInteger intentCount = (AtomicInteger)this.intents.get(plugin);
      Preconditions.checkState(intentCount != null && intentCount.get() > 0, "Plugin %s has not registered intents for event %s", plugin, this);
      intentCount.decrementAndGet();
      if (this.fired.get()) {
         if (this.latch.decrementAndGet() == 0) {
            this.done.done((T)this, null);
         }
      } else {
         this.latch.decrementAndGet();
      }

   }

   @Generated
   public AsyncEvent(Callback<T> done) {
      this.done = done;
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "AsyncEvent(super=" + var10000 + ", done=" + String.valueOf(this.getDone()) + ", intents=" + String.valueOf(this.intents) + ", fired=" + String.valueOf(this.fired) + ", latch=" + String.valueOf(this.latch) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof AsyncEvent)) {
         return false;
      } else {
         AsyncEvent<?> other = (AsyncEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else {
            Object this$done = this.getDone();
            Object other$done = other.getDone();
            if (this$done == null) {
               if (other$done != null) {
                  return false;
               }
            } else if (!this$done.equals(other$done)) {
               return false;
            }

            Object this$intents = this.intents;
            Object other$intents = other.intents;
            if (this$intents == null) {
               if (other$intents != null) {
                  return false;
               }
            } else if (!this$intents.equals(other$intents)) {
               return false;
            }

            Object this$fired = this.fired;
            Object other$fired = other.fired;
            if (this$fired == null) {
               if (other$fired != null) {
                  return false;
               }
            } else if (!this$fired.equals(other$fired)) {
               return false;
            }

            Object this$latch = this.latch;
            Object other$latch = other.latch;
            if (this$latch == null) {
               if (other$latch != null) {
                  return false;
               }
            } else if (!this$latch.equals(other$latch)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof AsyncEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      Object $done = this.getDone();
      result = result * 59 + ($done == null ? 43 : $done.hashCode());
      Object $intents = this.intents;
      result = result * 59 + ($intents == null ? 43 : $intents.hashCode());
      Object $fired = this.fired;
      result = result * 59 + ($fired == null ? 43 : $fired.hashCode());
      Object $latch = this.latch;
      result = result * 59 + ($latch == null ? 43 : $latch.hashCode());
      return result;
   }

   @Generated
   public Callback<T> getDone() {
      return this.done;
   }
}
