package dev._2lstudios.flamecord.commands;

import dev._2lstudios.flamecord.FlameCord;
import dev._2lstudios.flamecord.antibot.check.LockdownCheck;
import dev._2lstudios.flamecord.configuration.FlameCordConfiguration;
import dev._2lstudios.flamecord.configuration.MessagesConfiguration;
import java.util.Collection;
import java.util.HashSet;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.plugin.Command;

public class FlameCordCommand extends Command {
   private final BungeeCord bungeeCord;
   private FlameCordStatsCommand flameCordStatsCommand = new FlameCordStatsCommand();
   private FlameCordWhitelistCommand flameCordWhitelistCommand = new FlameCordWhitelistCommand();

   public FlameCordCommand(BungeeCord bungeeCord) {
      super("flamecord");
      this.bungeeCord = bungeeCord;
   }

   public FlameCordStatsCommand getStatsCommand() {
      return this.flameCordStatsCommand;
   }

   public void execute(CommandSender sender, String[] args) {
      FlameCord flameCord = FlameCord.getInstance();
      MessagesConfiguration messagesConfiguration = flameCord.getMessagesConfiguration();
      if (args.length > 0) {
         switch (args[0].toLowerCase()) {
            case "whitelist":
               if (!sender.hasPermission("flamecord.whitelist")) {
                  sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_nopermission")));
                  return;
               }

               this.flameCordWhitelistCommand.execute(sender, args);
               break;
            case "reload":
               if (!sender.hasPermission("flamecord.reload")) {
                  sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_nopermission")));
                  return;
               }

               Collection<String> whitelistedAddresses = new HashSet();

               for(ServerInfo serverInfo : this.bungeeCord.getServers().values()) {
                  whitelistedAddresses.add(serverInfo.getSocketAddress().toString());
               }

               FlameCord.initialize(this.bungeeCord.getLogger(), whitelistedAddresses);
               sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_reload")));
               break;
            case "stats":
               if (!sender.hasPermission("flamecord.stats")) {
                  sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_nopermission")));
                  return;
               }

               this.flameCordStatsCommand.execute(sender);
               break;
            case "firewall":
               if (!sender.hasPermission("flamecord.firewall")) {
                  sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_nopermission")));
                  return;
               }

               if (args.length > 2) {
                  String ip = args[2];
                  switch (args[1]) {
                     case "add":
                        FlameCord.getInstance().getAddressDataManager().getAddressData(ip).firewall("Blacklisted by command");
                        sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_firewall_add", ip)));
                        return;
                     case "remove":
                        FlameCord.getInstance().getAddressDataManager().getAddressData(ip).unfirewall();
                        sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_firewall_remove", ip)));
                        return;
                     default:
                        sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_firewall_help")));
                  }
               } else {
                  sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_firewall_help")));
               }
               break;
            case "accounts":
               if (!sender.hasPermission("flamecord.accounts")) {
                  sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_nopermission")));
                  return;
               }

               if (args.length <= 1) {
                  sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_accounts_help")));
                  return;
               }

               String subCommand = args[1];
               switch (subCommand) {
                  case "add":
                  case "remove":
                     if (args.length <= 3) {
                        sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_accounts_help")));
                        return;
                     }

                     String ip = args[2];
                     String name = args[3];
                     if (subCommand.equals("add")) {
                        FlameCord.getInstance().getAddressDataManager().getAddressData(ip).addNickname(name);
                     } else {
                        FlameCord.getInstance().getAddressDataManager().getAddressData(ip).removeNickname(name);
                     }

                     sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_accounts_" + subCommand, name, ip)));
                     return;
                  case "clear":
                     if (args.length <= 2) {
                        sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_accounts_help")));
                        return;
                     }

                     String clearIp = args[2];
                     FlameCord.getInstance().getAddressDataManager().getAddressData(clearIp).clearNicknames();
                     sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_accounts_clear", clearIp)));
                     return;
                  default:
                     sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_accounts_help")));
                     return;
               }
            case "lockdown":
               if (!sender.hasPermission("flamecord.lockdown")) {
                  sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_nopermission")));
                  return;
               }

               if (args.length > 1) {
                  switch (args[1]) {
                     case "start":
                        FlameCord.getInstance().getCheckManager().getLockdownCheck().lock();
                        sender.sendMessage(TextComponent.fromLegacyText(String.valueOf(ChatColor.GREEN) + "Lockdown started!"));
                        return;
                     case "stop":
                        FlameCord.getInstance().getCheckManager().getLockdownCheck().unlock();
                        sender.sendMessage(TextComponent.fromLegacyText(String.valueOf(ChatColor.RED) + "Lockdown stopped!"));
                        return;
                     case "clear":
                        FlameCord.getInstance().getCheckManager().getLockdownCheck().clearWhitelist();
                        sender.sendMessage(TextComponent.fromLegacyText(String.valueOf(ChatColor.YELLOW) + "Whitelist cleared!"));
                        return;
                     default:
                        String var10001 = String.valueOf(ChatColor.GOLD);
                        sender.sendMessage(TextComponent.fromLegacyText(var10001 + "Remaining time: " + FlameCord.getInstance().getCheckManager().getLockdownCheck().getTimeAsString()));
                  }
               } else {
                  FlameCordConfiguration config = FlameCord.getInstance().getFlameCordConfiguration();
                  LockdownCheck lockdownCheck = FlameCord.getInstance().getCheckManager().getLockdownCheck();
                  if (config.isAntibotLockdownEnabled()) {
                     String var23 = String.valueOf(ChatColor.GOLD);
                     sender.sendMessage(TextComponent.fromLegacyText(var23 + "Remaining time: " + String.valueOf(ChatColor.YELLOW) + lockdownCheck.getTimeAsString()));
                  }

                  String var24 = String.valueOf(ChatColor.GOLD);
                  sender.sendMessage(TextComponent.fromLegacyText(var24 + "Lockdown Enabled: " + String.valueOf(config.isAntibotLockdownEnabled() ? ChatColor.GREEN : ChatColor.RED) + config.isAntibotLockdownEnabled()));
                  if (config.isAntibotLockdownEnabled()) {
                     var24 = String.valueOf(ChatColor.GOLD);
                     sender.sendMessage(TextComponent.fromLegacyText(var24 + "Lockdown Log: " + String.valueOf(config.isAntibotLockdownLog() ? ChatColor.GREEN : ChatColor.RED) + config.isAntibotLockdownLog()));
                     var24 = String.valueOf(ChatColor.GOLD);
                     sender.sendMessage(TextComponent.fromLegacyText(var24 + "Lockdown Period: " + String.valueOf(ChatColor.AQUA) + config.getAntibotLockdownPeriod()));
                     var24 = String.valueOf(ChatColor.GOLD);
                     sender.sendMessage(TextComponent.fromLegacyText(var24 + "Lockdown Period Limit: " + String.valueOf(ChatColor.AQUA) + config.getAntibotLockdownPeriodLimit()));
                     var24 = String.valueOf(ChatColor.GOLD);
                     sender.sendMessage(TextComponent.fromLegacyText(var24 + "Lockdown Duration: " + String.valueOf(ChatColor.AQUA) + config.getAntibotLockdownDuration()));
                     var24 = String.valueOf(ChatColor.GOLD);
                     sender.sendMessage(TextComponent.fromLegacyText(var24 + "Count in Current Period: " + String.valueOf(ChatColor.YELLOW) + lockdownCheck.getCounter()));
                  }

                  sender.sendMessage(TextComponent.fromLegacyText(String.valueOf(ChatColor.GOLD) + "Available subcommands:"));
                  var24 = String.valueOf(ChatColor.YELLOW);
                  sender.sendMessage(TextComponent.fromLegacyText(var24 + "/flamecord lockdown start - " + String.valueOf(ChatColor.GREEN) + "Start lockdown"));
                  var24 = String.valueOf(ChatColor.YELLOW);
                  sender.sendMessage(TextComponent.fromLegacyText(var24 + "/flamecord lockdown stop - " + String.valueOf(ChatColor.RED) + "Stop lockdown"));
                  var24 = String.valueOf(ChatColor.YELLOW);
                  sender.sendMessage(TextComponent.fromLegacyText(var24 + "/flamecord lockdown clear - " + String.valueOf(ChatColor.AQUA) + "Clear whitelist"));
               }
               break;
            default:
               sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_help", BungeeCord.getInstance().getVersion())));
         }
      } else {
         sender.sendMessage(TextComponent.fromLegacyText(messagesConfiguration.getTranslation("flamecord_help", BungeeCord.getInstance().getVersion())));
      }

   }
}
