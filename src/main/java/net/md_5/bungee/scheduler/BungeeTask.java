package net.md_5.bungee.scheduler;

import io.github.waterfallmc.waterfall.event.ProxyExceptionEvent;
import io.github.waterfallmc.waterfall.exception.ProxySchedulerException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import lombok.Generated;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.api.scheduler.ScheduledTask;

public class BungeeTask implements Runnable, ScheduledTask {
   private final BungeeScheduler sched;
   private final int id;
   private final Plugin owner;
   private final Runnable task;
   private final long delay;
   private final long period;
   private final AtomicBoolean running = new AtomicBoolean(true);

   public BungeeTask(BungeeScheduler sched, int id, Plugin owner, Runnable task, long delay, long period, TimeUnit unit) {
      this.sched = sched;
      this.id = id;
      this.owner = owner;
      this.task = task;
      this.delay = unit.toMillis(delay);
      this.period = unit.toMillis(period);
   }

   public void cancel() {
      boolean wasRunning = this.running.getAndSet(false);
      if (wasRunning) {
         this.sched.cancel0(this);
      }

   }

   public void run() {
      if (this.delay > 0L) {
         try {
            Thread.sleep(this.delay);
         } catch (InterruptedException var5) {
            Thread.currentThread().interrupt();
         }
      }

      while(this.running.get()) {
         try {
            this.task.run();
         } catch (Throwable t) {
            String msg = String.format("Task %s encountered an exception", this);
            ProxyServer.getInstance().getLogger().log(Level.SEVERE, msg, t);
            ProxyServer.getInstance().getPluginManager().callEvent(new ProxyExceptionEvent(new ProxySchedulerException(msg, t, this)));
         }

         if (this.period <= 0L) {
            break;
         }

         try {
            Thread.sleep(this.period);
         } catch (InterruptedException var3) {
            Thread.currentThread().interrupt();
         }
      }

      this.cancel();
   }

   @Generated
   public BungeeScheduler getSched() {
      return this.sched;
   }

   @Generated
   public int getId() {
      return this.id;
   }

   @Generated
   public Plugin getOwner() {
      return this.owner;
   }

   @Generated
   public Runnable getTask() {
      return this.task;
   }

   @Generated
   public long getDelay() {
      return this.delay;
   }

   @Generated
   public long getPeriod() {
      return this.period;
   }

   @Generated
   public AtomicBoolean getRunning() {
      return this.running;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof BungeeTask)) {
         return false;
      } else {
         BungeeTask other = (BungeeTask)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getId() != other.getId()) {
            return false;
         } else if (this.getDelay() != other.getDelay()) {
            return false;
         } else if (this.getPeriod() != other.getPeriod()) {
            return false;
         } else {
            Object this$sched = this.getSched();
            Object other$sched = other.getSched();
            if (this$sched == null) {
               if (other$sched != null) {
                  return false;
               }
            } else if (!this$sched.equals(other$sched)) {
               return false;
            }

            Object this$owner = this.getOwner();
            Object other$owner = other.getOwner();
            if (this$owner == null) {
               if (other$owner != null) {
                  return false;
               }
            } else if (!this$owner.equals(other$owner)) {
               return false;
            }

            Object this$task = this.getTask();
            Object other$task = other.getTask();
            if (this$task == null) {
               if (other$task != null) {
                  return false;
               }
            } else if (!this$task.equals(other$task)) {
               return false;
            }

            Object this$running = this.getRunning();
            Object other$running = other.getRunning();
            if (this$running == null) {
               if (other$running != null) {
                  return false;
               }
            } else if (!this$running.equals(other$running)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof BungeeTask;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getId();
      long $delay = this.getDelay();
      result = result * 59 + (int)($delay >>> 32 ^ $delay);
      long $period = this.getPeriod();
      result = result * 59 + (int)($period >>> 32 ^ $period);
      Object $sched = this.getSched();
      result = result * 59 + ($sched == null ? 43 : $sched.hashCode());
      Object $owner = this.getOwner();
      result = result * 59 + ($owner == null ? 43 : $owner.hashCode());
      Object $task = this.getTask();
      result = result * 59 + ($task == null ? 43 : $task.hashCode());
      Object $running = this.getRunning();
      result = result * 59 + ($running == null ? 43 : $running.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getSched());
      return "BungeeTask(sched=" + var10000 + ", id=" + this.getId() + ", owner=" + String.valueOf(this.getOwner()) + ", task=" + String.valueOf(this.getTask()) + ", delay=" + this.getDelay() + ", period=" + this.getPeriod() + ", running=" + String.valueOf(this.getRunning()) + ")";
   }
}
