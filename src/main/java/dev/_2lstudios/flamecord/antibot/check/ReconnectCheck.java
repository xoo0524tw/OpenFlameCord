package dev._2lstudios.flamecord.antibot.check;

import dev._2lstudios.flamecord.FlameCord;
import dev._2lstudios.flamecord.antibot.LoggerWrapper;
import dev._2lstudios.flamecord.antibot.addressdata.AddressData;
import dev._2lstudios.flamecord.antibot.addressdata.AddressDataManager;
import dev._2lstudios.flamecord.antibot.utils.Whitelist;
import dev._2lstudios.flamecord.configuration.FlameCordConfiguration;
import io.netty.channel.Channel;
import io.netty.util.AttributeKey;
import java.net.SocketAddress;
import java.util.logging.Level;

public class ReconnectCheck {
   private static final AttributeKey<?> FLOODGATE_PLAYER_ATTRIBUTE = AttributeKey.valueOf("floodgate-player");
   private static final String IP_WHITELIST_FILE = "./flamecord/reconnect-ips.txt";
   private static final String NAME_WHITELIST_FILE = "./flamecord/reconnect-names.txt";
   private FlameCordConfiguration config = FlameCord.getInstance().getFlameCordConfiguration();
   private LoggerWrapper logger = FlameCord.getInstance().getLoggerWrapper();
   private AddressDataManager addressDataManager;
   private int currentConnections = 0;
   private int periodRemainingSeconds = 0;
   private Whitelist ipWhitelist = new Whitelist("./flamecord/reconnect-ips.txt");
   private Whitelist nameWhitelist = new Whitelist("./flamecord/reconnect-names.txt");

   public ReconnectCheck(AddressDataManager addressDataManager) {
      this.addressDataManager = addressDataManager;
      this.logger.info("Loading whitelisted items from file.");
      this.ipWhitelist.save();
      this.nameWhitelist.save();
   }

   public void tick() {
      this.currentConnections = 0;
      --this.periodRemainingSeconds;
   }

   public boolean check(SocketAddress remoteAddress, Channel ch, String name) {
      if (!this.config.isAntibotReconnectEnabled()) {
         return false;
      } else if (this.config.isAntibotReconnectGeyserBypass() && ch.attr(FLOODGATE_PLAYER_ATTRIBUTE).get() != null) {
         return false;
      } else {
         int lastRemainingSeconds = this.periodRemainingSeconds;
         ++this.currentConnections;
         if (this.currentConnections >= this.config.getAntibotReconnectConnectionsTrigger()) {
            this.periodRemainingSeconds = this.config.getAntibotReconnectSecondsActive();
         }

         if (lastRemainingSeconds <= 0) {
            return false;
         } else {
            AddressData addressData = this.addressDataManager.getAddressData(remoteAddress);
            if (addressData.isWhitelisted()) {
               return false;
            } else if (this.config.isAntibotReconnectWhitelist() && this.ipWhitelist.contains(addressData.getHostString()) && this.nameWhitelist.contains(name)) {
               return false;
            } else {
               long lastConnection = addressData.getTimeSincePenultimateConnection();
               boolean tooSlow = lastConnection > (long)this.config.getAntibotReconnectMaxTime();
               boolean tooFast = lastConnection < (long)this.config.getAntibotReconnectMinTime();
               if (!tooSlow && !tooFast) {
                  int remainingReconnect = this.config.getAntibotReconnectAttempts() - addressData.getTotalConnections();
                  int remainingPing = this.config.getAntibotReconnectPings() - addressData.getTotalPings();
                  if (remainingReconnect <= 0 && remainingPing <= 0) {
                     if (this.config.isAntibotReconnectWhitelist()) {
                        this.ipWhitelist.add(addressData.getHostString());
                        this.nameWhitelist.add(name);
                     }

                     return false;
                  } else {
                     if (this.config.isAntibotReconnectLog()) {
                        String msg = "[{0}] has to";
                        if (remainingReconnect > 0) {
                           msg = msg + " reconnect " + remainingReconnect + " times";
                        }

                        if (remainingPing > 0) {
                           msg = msg + " ping " + remainingPing + " times";
                        }

                        this.logger.log(Level.INFO, msg, remoteAddress);
                     }

                     return true;
                  }
               } else {
                  if (this.config.isAntibotReconnectLog()) {
                     String msg = "[{0}] has to reconnect again";
                     if (tooSlow) {
                        msg = msg + " (Too slow)";
                     }

                     if (tooFast) {
                        msg = msg + " (Too fast)";
                     }

                     this.logger.log(Level.INFO, msg, remoteAddress);
                  }

                  addressData.setTotalConnections(0);
                  return true;
               }
            }
         }
      }
   }

   public void saveWhitelist() {
      this.ipWhitelist.save();
      this.nameWhitelist.save();
   }
}
