package dev._2lstudios.flamecord.antibot.proxy;

import dev._2lstudios.flamecord.FlameCord;
import dev._2lstudios.flamecord.antibot.LoggerWrapper;
import java.util.Collection;

public class ProxyRecurringCheck {
   public static void start(final Collection<ProxyLoadTask> proxyLoadTasks, final IPCollection proxies) {
      final long startTime = System.currentTimeMillis();
      (new Thread() {
         public void run() {
            int taskCount = proxyLoadTasks.size();
            int finishedCount = 0;

            for(ProxyLoadTask loadingTask : proxyLoadTasks) {
               if (loadingTask.finished()) {
                  ++finishedCount;
               }
            }

            if (finishedCount < taskCount) {
               String finishedPercentage = String.format("%.2f", (double)finishedCount / (double)taskCount * (double)100.0F);
               FlameCord.getInstance().getLoggerWrapper().info("Loading proxies (" + finishedPercentage + "%)");

               try {
                  Thread.sleep(2000L);
               } catch (InterruptedException var9) {
               }

               this.run();
            } else {
               long finishTime = 0L;

               for(ProxyLoadTask loadingTask : proxyLoadTasks) {
                  long loadingFinishTime = loadingTask.getFinishTime();
                  if (loadingFinishTime > finishTime) {
                     finishTime = loadingFinishTime;
                  }
               }

               String timeTook = String.format("%.2f", (double)(finishTime - startTime) / (double)1000.0F);
               LoggerWrapper var10000 = FlameCord.getInstance().getLoggerWrapper();
               int var10001 = proxies.size();
               var10000.info("Loaded a total of " + var10001 + " proxies to the database (" + timeTook + "s)!");
            }

         }
      }).start();
   }
}
