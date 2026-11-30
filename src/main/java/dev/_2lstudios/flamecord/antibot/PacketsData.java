package dev._2lstudios.flamecord.antibot;

import dev._2lstudios.flamecord.FlameCord;
import dev._2lstudios.flamecord.enums.PacketsViolationReason;
import java.io.PrintStream;
import java.net.SocketAddress;
import java.util.HashMap;
import java.util.Map;

public class PacketsData {
   private SocketAddress address;
   private double packetsVls = (double)0.0F;
   private double packetsVlsSize = (double)0.0F;
   private double packetsVlsRate = (double)0.0F;
   private long lastVlsCalculated = System.currentTimeMillis();
   private Map<Integer, Double> vlsByPacketId = new HashMap();
   private boolean cancelPrinted = false;

   public PacketsData(SocketAddress address) {
      this.address = address;
   }

   public double simplify(double number) {
      return (double)((int)(number * (double)1000.0F)) / (double)1000.0F;
   }

   public void printKick() {
      if (FlameCord.getInstance().getFlameCordConfiguration().isAntibotPacketsLog()) {
         LoggerWrapper var10000 = FlameCord.getInstance().getLoggerWrapper();
         String var10001 = String.valueOf(this.address);
         var10000.info("[" + var10001 + "] was kicked because of too many packets (Total: " + this.simplify(this.packetsVls) + "vls Size: " + this.simplify(this.packetsVlsSize) + "vls Rate: " + this.simplify(this.packetsVlsRate) + "vls)");
      }

   }

   public void printCancel() {
      if (FlameCord.getInstance().getFlameCordConfiguration().isAntibotPacketsLog() && !this.cancelPrinted) {
         LoggerWrapper var10000 = FlameCord.getInstance().getLoggerWrapper();
         String var10001 = String.valueOf(this.address);
         var10000.info("[" + var10001 + "] was cancelled because of too many packets (Total: " + this.simplify(this.packetsVls) + "vls Size: " + this.simplify(this.packetsVlsSize) + "vls Rate: " + this.simplify(this.packetsVlsRate) + "vls)");
         this.cancelPrinted = true;
      }

   }

   public void printPackets() {
      if (FlameCord.getInstance().getFlameCordConfiguration().isAntibotPacketsDebug() && this.simplify(this.packetsVls) > (double)0.0F) {
         LoggerWrapper var10000 = FlameCord.getInstance().getLoggerWrapper();
         String var10001 = String.valueOf(this.address);
         var10000.info("[" + var10001 + "] debug is enabled, showing stats (Total: " + this.simplify(this.packetsVls) + "vls Size: " + this.simplify(this.packetsVlsSize) + "vls Rate: " + this.simplify(this.packetsVlsRate) + "vls)");

         for(Map.Entry<Integer, Double> entry : this.vlsByPacketId.entrySet()) {
            PrintStream var3 = System.out;
            var10001 = String.valueOf(entry.getKey());
            var3.print(var10001 + "-" + this.simplify((Double)entry.getValue()) + "vls, ");
         }
      }

   }

   public double getPacketsVls() {
      if (System.currentTimeMillis() - this.lastVlsCalculated >= 1000L) {
         this.printPackets();
         this.cancelPrinted = false;
         this.packetsVls = (double)0.0F;
         this.packetsVlsSize = (double)0.0F;
         this.packetsVlsRate = (double)0.0F;
         this.vlsByPacketId.clear();
         this.lastVlsCalculated = System.currentTimeMillis();
      }

      return this.packetsVls;
   }

   public void addVls(double packetsVls, PacketsViolationReason reason, int packetId) {
      this.packetsVls += packetsVls;
      this.vlsByPacketId.put(packetId, (Double)this.vlsByPacketId.getOrDefault(packetId, (double)0.0F) + packetsVls);
      switch (reason) {
         case SIZE -> this.packetsVlsSize += packetsVls;
         case RATE -> this.packetsVlsRate += packetsVls;
      }

   }

   public double getPacketsVlsSize() {
      return this.packetsVlsSize;
   }

   public double getPacketsVlsRate() {
      return this.packetsVlsRate;
   }
}
