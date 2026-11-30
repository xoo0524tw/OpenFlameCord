package dev._2lstudios.flamecord.util;

import java.io.IOException;
import java.lang.ProcessBuilder.Redirect;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

public final class FirewallCommandQueue {
   private static final int CLEANUP_COMMAND_COUNT = 4;
   private static final long DEFAULT_COMMAND_TIMEOUT_MS = 30000L;
   private final Logger logger;
   private final Runner runner;
   private final long commandTimeoutMs;
   private final BlockingQueue<List<String>> queue;
   private final Object lifecycle;
   private volatile Thread worker;
   private boolean shutdown;
   private boolean inFlight;
   private boolean loggedEnabled;

   private static Runner processRunner(long timeoutMs) {
      return (command) -> {
         Process process = (new ProcessBuilder(command)).redirectOutput(Redirect.DISCARD).redirectError(Redirect.DISCARD).start();

         try {
            if (!process.waitFor(timeoutMs, TimeUnit.MILLISECONDS)) {
               process.destroyForcibly();
               throw new IOException("Command timed out: " + (String)command.get(0));
            }

            if (process.exitValue() != 0) {
               String var10002 = (String)command.get(0);
               throw new IOException("Command failed: " + var10002 + " (exit " + process.exitValue() + ")");
            }
         } catch (InterruptedException e) {
            process.destroyForcibly();
            Thread.currentThread().interrupt();
            throw new IOException("Command interrupted: " + (String)command.get(0), e);
         } finally {
            process.destroy();
         }

      };
   }

   public FirewallCommandQueue(Logger logger) {
      this(logger, processRunner(30000L), 256, 30000L);
   }

   FirewallCommandQueue(Logger logger, Runner runner, int capacity, long commandTimeoutMs) {
      this.lifecycle = new Object();
      this.logger = logger;
      this.runner = runner;
      this.commandTimeoutMs = commandTimeoutMs;
      this.queue = new LinkedBlockingQueue(Math.max(capacity, 4));
   }

   public void start() {
      synchronized (this.lifecycle) {
         if (this.worker != null || this.shutdown) {
            return;
         }
         Thread thread = new Thread(this::work, "FlameCord-Firewall-Commands");
         thread.setDaemon(true);
         this.worker = thread;
         thread.start();
      }
   }

   public boolean enqueue(String... command) {
      return this.enqueue(Arrays.asList(command));
   }

   public boolean enqueue(List<String> command) {
      List<String> copy = Collections.unmodifiableList(new ArrayList(command));
      synchronized(this.lifecycle) {
         if (!this.shutdown && this.queue.offer(copy)) {
            return true;
         } else {
            if (!this.shutdown) {
               this.logger.warning("Firewall command queue is full; dropping command.");
            }

            return false;
         }
      }
   }

   public boolean shutdown(List<List<String>> cleanup) {
      boolean startDrain = false;
      boolean dropped = false;
      Thread thread;
      synchronized(this.lifecycle) {
         if (!this.shutdown) {
            this.shutdown = true;
            this.queue.clear();

            for(List<String> command : cleanup) {
               List<String> copy = Collections.unmodifiableList(new ArrayList(command));
               if (!this.queue.offer(copy)) {
                  this.logger.severe("Firewall cleanup command dropped: " + (String)command.get(0));
                  dropped = true;
               }
            }
         }

         thread = this.worker;
         if (thread == null && !this.queue.isEmpty()) {
            Thread drain = new Thread(this::work, "FlameCord-Firewall-Cleanup");
            drain.setDaemon(true);
            this.worker = drain;
            thread = drain;
            startDrain = true;
         }
      }

      if (startDrain) {
         thread.start();
      }

      boolean drained = !dropped;
      if (thread != null) {
         long budgetMs = Math.max(1000L, (long)cleanup.size() * (this.commandTimeoutMs + 250L) + 500L);

         try {
            thread.join(budgetMs);
         } catch (InterruptedException var10) {
            Thread.currentThread().interrupt();
            drained = false;
         }

         if (thread.isAlive()) {
            this.logger.severe("Firewall command worker did not finish within " + budgetMs + " ms; cleanup may be incomplete.");
            drained = false;
         }
      }

      return drained;
   }

   boolean awaitDrained(long timeoutMs) {
      long deadline = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(timeoutMs);

      while(System.nanoTime() < deadline) {
         synchronized(this.lifecycle) {
            if (this.queue.isEmpty() && !this.inFlight) {
               return true;
            }
         }

         try {
            Thread.sleep(1L);
         } catch (InterruptedException var7) {
            Thread.currentThread().interrupt();
            return false;
         }
      }

      return false;
   }

   private void work() {
      while(true) {
         List<String> command;
         synchronized(this.lifecycle) {
            if (this.shutdown && this.queue.isEmpty() && !this.inFlight) {
               return;
            }

            command = (List)this.queue.poll();
            if (command != null) {
               this.inFlight = true;
            }
         }

         if (command == null) {
            try {
               Thread.sleep(1L);
            } catch (InterruptedException var17) {
               Thread.currentThread().interrupt();
               return;
            }
         } else {
            try {
               this.runner.run(command);
               if (!this.loggedEnabled) {
                  this.loggedEnabled = true;
                  this.logger.info("IPSet command execution is enabled.");
               }
            } catch (Exception e) {
               this.logger.warning("IPSet command failed: " + e.getMessage());
            } finally {
               synchronized(this.lifecycle) {
                  this.inFlight = false;
               }
            }
         }
      }
   }

   public interface Runner {
      void run(List<String> var1) throws Exception;
   }
}
