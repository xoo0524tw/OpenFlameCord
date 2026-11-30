package dev._2lstudios.flamecord.antibot.check;

import dev._2lstudios.flamecord.FlameCord;
import dev._2lstudios.flamecord.antibot.addressdata.AddressData;
import dev._2lstudios.flamecord.antibot.addressdata.AddressDataManager;
import dev._2lstudios.flamecord.antibot.utils.Whitelist;
import dev._2lstudios.flamecord.configuration.FlameCordConfiguration;
import io.netty.channel.Channel;
import io.netty.util.AttributeKey;
import java.net.SocketAddress;

public class LimboCheck {
   private static final String IP_WHITELIST_FILE = "./flamecord/limbo-ips.txt";
   private static final String NAME_WHITELIST_FILE = "./flamecord/limbo-names.txt";
   private static final AttributeKey<?> FLOODGATE_PLAYER_ATTRIBUTE = AttributeKey.valueOf("floodgate-player");
   private FlameCordConfiguration config = FlameCord.getInstance().getFlameCordConfiguration();
   private AddressDataManager addressDataManager;
   private Whitelist ipWhitelist = new Whitelist("./flamecord/limbo-ips.txt");
   private Whitelist nameWhitelist = new Whitelist("./flamecord/limbo-names.txt");
   private int connections = 0;
   private long triggerTime = 0L;
   private long lastConnectionPeriodTime = 0L;

   public LimboCheck(AddressDataManager addressDataManager) {
      this.addressDataManager = addressDataManager;
      this.ipWhitelist.load();
      this.nameWhitelist.load();
   }

   public boolean check(SocketAddress remoteAddress, Channel ch, String name) {
      if (!this.config.isAntibotLimboEnabled()) {
         return false;
      } else if (this.config.isAntibotReconnectGeyserBypass() && ch.attr(FLOODGATE_PLAYER_ATTRIBUTE).get() != null) {
         return false;
      } else {
         AddressData addressData = this.addressDataManager.getAddressData(remoteAddress);
         if (addressData.isWhitelisted()) {
            return false;
         } else if (this.config.isAntibotLimboWhitelist() && this.ipWhitelist.contains(addressData.getHostString()) && this.nameWhitelist.contains(name)) {
            return false;
         } else {
            int trigger = this.config.getAntibotLimboTriggerConnections();
            if (trigger > 0) {
               long currentTime = System.currentTimeMillis();
               int period = this.config.getAntibotLimboTriggerPeriod() * 1000;
               if (currentTime - this.lastConnectionPeriodTime > (long)period) {
                  this.lastConnectionPeriodTime = currentTime;
                  this.connections = 0;
               }

               int secondsActive = this.config.getAntibotLimboTriggerSecondsActive() * 1000;
               if (currentTime - this.triggerTime > (long)secondsActive) {
                  if (++this.connections <= trigger) {
                     return false;
                  }

                  this.triggerTime = currentTime;
               }
            }

            return true;
         }
      }
   }

   public void addToWhitelist(String name, String ip) {
      if (this.config.isAntibotLimboEnabled()) {
         this.ipWhitelist.add(ip);
         this.nameWhitelist.add(name);
      }
   }

   public void saveWhitelist() {
      this.ipWhitelist.save();
      this.nameWhitelist.save();
   }
}
