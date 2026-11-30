package dev._2lstudios.flamecord;

import dev._2lstudios.flamecord.antibot.BlockedPlayersNotifier;
import dev._2lstudios.flamecord.antibot.CheckManager;
import dev._2lstudios.flamecord.antibot.LoggerWrapper;
import dev._2lstudios.flamecord.antibot.StatsData;
import dev._2lstudios.flamecord.antibot.addressdata.AddressDataManager;
import dev._2lstudios.flamecord.configuration.FlameCordConfiguration;
import dev._2lstudios.flamecord.configuration.MessagesConfiguration;
import dev._2lstudios.flamecord.configuration.ModulesConfiguration;
import dev._2lstudios.flamecord.managers.UserWhitelistManager;
import dev._2lstudios.flamecord.util.FirewallCommandQueue;
import java.io.File;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;
import lombok.Generated;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;

public class FlameCord {
   private static FlameCord instance;
   private FlameCordConfiguration flameCordConfiguration;
   private ModulesConfiguration modulesConfiguration;
   private MessagesConfiguration messagesConfiguration;
   private AddressDataManager addressDataManager;
   private CheckManager checkManager;
   private StatsData statsData;
   private LoggerWrapper loggerWrapper;
   private UserWhitelistManager userWhitelistManager;
   private BlockedPlayersNotifier blockedPlayersNotifier;
   private volatile FirewallCommandQueue firewallCommands;
   private volatile Thread firewallTickThread;
   private volatile boolean firewallRunning;
   private boolean shutdown = false;

   public static void initialize(Logger logger, Collection<String> whitelistedAddresses) {
      if (instance == null) {
         instance = new FlameCord();
      }

      instance.reload(logger, whitelistedAddresses);
      instance.init();
   }

   public void reload(Logger logger, Collection<String> whitelistedAddresses) {
      ConfigurationProvider configurationProvider = ConfigurationProvider.getProvider(YamlConfiguration.class);
      this.flameCordConfiguration = new FlameCordConfiguration(configurationProvider, whitelistedAddresses);
      this.modulesConfiguration = new ModulesConfiguration(configurationProvider);
      this.messagesConfiguration = new MessagesConfiguration(logger, configurationProvider);
      if (this.checkManager != null) {
         this.checkManager.unload();
      }

      this.loggerWrapper = new LoggerWrapper(Logger.getLogger("BungeeCord"));
      this.addressDataManager = new AddressDataManager();
      this.checkManager = new CheckManager(this.addressDataManager, this.flameCordConfiguration);
      this.statsData = new StatsData();
      this.blockedPlayersNotifier = new BlockedPlayersNotifier();
      this.userWhitelistManager = new UserWhitelistManager(new File("whitelist/"), logger);
   }

   public void printReviewBanner(Logger logger, String version) {
      try {
         if (!this.flameCordConfiguration.isReviewReminderEnabled()) {
            return;
         }

         logger.info("============================================");
         logger.info("  FlameCord v" + version + " - by ArkFlame Studios");
         logger.info("  Enjoying it? Please leave a review:");
         logger.info("  https://builtbybit.com/resources/flamecord-ultimate-anti-bot-solution.13492/reviews");
         logger.info("  Hide this: review-reminder.enabled: false");
         logger.info("============================================");
      } catch (Throwable var4) {
      }

   }

   public void init() {
      this.stopFirewall();
      if (!this.flameCordConfiguration.isAntibotFirewallIpset()) {
         return;
      }

      FirewallCommandQueue queue = new FirewallCommandQueue(this.loggerWrapper.getLogger());
      this.firewallCommands = queue;
      queue.start();
      String ttl = Integer.toString(this.flameCordConfiguration.getAntibotFirewallExpire());
      queue.enqueue("ipset", "destroy", "flamecord");
      queue.enqueue("ipset", "create", "flamecord", "hash:ip", "timeout", ttl);
      queue.enqueue("ipset", "destroy", "flamecord6");
      queue.enqueue("ipset", "create", "flamecord6", "hash:ip", "family", "inet6", "timeout", ttl);
      queue.enqueue("iptables", "-t", "raw", "-I", "PREROUTING", "-m", "set", "--match-set", "flamecord", "src", "-j", "DROP");
      queue.enqueue("ip6tables", "-t", "raw", "-I", "PREROUTING", "-m", "set", "--match-set", "flamecord6", "src", "-j", "DROP");
      this.firewallRunning = true;
      Thread tick = new Thread(() -> {
         while (this.firewallRunning && !Thread.currentThread().isInterrupted()) {
            try {
               this.checkManager.getReconnectCheck().tick();
            } catch (Throwable failure) {
               this.loggerWrapper.warning("Reconnect check tick failed: " + String.valueOf(failure));
            }

            try {
               Thread.sleep(1000L);
            } catch (InterruptedException interrupted) {
               Thread.currentThread().interrupt();
            }
         }
      }, "FlameCord-Firewall-Tick");
      tick.setDaemon(true);
      this.firewallTickThread = tick;
      tick.start();
   }

   private static List<List<String>> firewallCleanupCommands() {
      return Arrays.asList(Arrays.asList("iptables", "-t", "raw", "-D", "PREROUTING", "-m", "set", "--match-set", "flamecord", "src", "-j", "DROP"), Arrays.asList("ip6tables", "-t", "raw", "-D", "PREROUTING", "-m", "set", "--match-set", "flamecord6", "src", "-j", "DROP"), Arrays.asList("ipset", "destroy", "flamecord"), Arrays.asList("ipset", "destroy", "flamecord6"));
   }

   private void stopFirewall() {
      this.firewallRunning = false;
      Thread tick = this.firewallTickThread;
      this.firewallTickThread = null;
      if (tick != null) {
         tick.interrupt();

         try {
            tick.join(2000L);
         } catch (InterruptedException var3) {
            Thread.currentThread().interrupt();
         }
      }

      FirewallCommandQueue queue = this.firewallCommands;
      this.firewallCommands = null;
      if (queue != null && !queue.shutdown(firewallCleanupCommands())) {
         this.loggerWrapper.warning("Firewall cleanup did not finish; rules may remain installed.");
      }

   }

   public boolean isShuttingDown() {
      return this.shutdown;
   }

   public void shutdown() {
      this.shutdown = true;
      this.stopFirewall();
   }

   public void enqueueLinuxCommand(String... command) {
      FirewallCommandQueue queue = this.firewallCommands;
      if (queue != null) {
         queue.enqueue(command);
      }

   }

   @Generated
   public static FlameCord getInstance() {
      return instance;
   }

   @Generated
   public FlameCordConfiguration getFlameCordConfiguration() {
      return this.flameCordConfiguration;
   }

   @Generated
   public ModulesConfiguration getModulesConfiguration() {
      return this.modulesConfiguration;
   }

   @Generated
   public MessagesConfiguration getMessagesConfiguration() {
      return this.messagesConfiguration;
   }

   @Generated
   public AddressDataManager getAddressDataManager() {
      return this.addressDataManager;
   }

   @Generated
   public CheckManager getCheckManager() {
      return this.checkManager;
   }

   @Generated
   public StatsData getStatsData() {
      return this.statsData;
   }

   @Generated
   public LoggerWrapper getLoggerWrapper() {
      return this.loggerWrapper;
   }

   @Generated
   public UserWhitelistManager getUserWhitelistManager() {
      return this.userWhitelistManager;
   }

   @Generated
   public BlockedPlayersNotifier getBlockedPlayersNotifier() {
      return this.blockedPlayersNotifier;
   }
}
