package dev._2lstudios.flamecord.configuration;

import java.io.File;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;

public class MessagesConfiguration extends FlameConfig {
   private final Logger logger;
   private final Map<String, String> messages = new HashMap();

   public MessagesConfiguration(Logger logger, ConfigurationProvider configurationProvider) {
      this.logger = logger;
      File configurationFile = new File("./messages.yml");
      Configuration configuration = this.load(configurationFile);
      this.setIfUnexistant("flamecord_reload", "&aAll files had been successfully reloaded!", configuration);
      this.setIfUnexistant("flamecord_help", "&8&m\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\n&c&lFLAMECORD {0} COMMANDS\n&8&m\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\n&7 /flamecord help: &fShows this message\n&7 /flamecord reload: &fReloads FlameCord files\n&7 /flamecord firewall <add/remove> <ip>: &fFirewall certain IPs\n&7 /flamecord accounts <add/remove/clear> <ip> [name]: &fManage player accounts\n&7 /flamecord lockdown: &fCheck lockdown status\n&7 /bplugins: &fShow the plugin list\n&7 /bip <player>: &fShow the IP and info of a player\n&7 /bkick <player>: &fKick a player from the proxy\n&8&m\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\n&8 \u00bb &b&nhttps://flamecord.com", configuration);
      this.setIfUnexistant("flamecord_nopermission", "&cYou don't have permission to do this!", configuration);
      this.setIfUnexistant("alert", "&8[&4Alert&8]&r ", configuration);
      this.setIfUnexistant("already_connected", "&cYou are already connected to this server!", configuration);
      this.setIfUnexistant("already_connected_proxy", "&cYou are already connected to this proxy!", configuration);
      this.setIfUnexistant("already_connecting", "&cAlready connecting to this server!", configuration);
      this.setIfUnexistant("command_list", "&a[{0}] &e({1}): &r{2}", configuration);
      this.setIfUnexistant("connect_kick", "&cKicked whilst connecting to {0}: {1}", configuration);
      this.setIfUnexistant("current_server", "&6You are currently connected to {0}.", configuration);
      this.setIfUnexistant("fallback_kick", "&cCould not connect to a default or fallback server, please try again later: {0}", configuration);
      this.setIfUnexistant("fallback_lobby", "&cCould not connect to target server, you have been moved to a fallback server.", configuration);
      this.setIfUnexistant("lost_connection", "[Proxy] Lost connection to server.", configuration);
      this.setIfUnexistant("mojang_fail", "Error occurred while contacting login servers, are they down?", configuration);
      this.setIfUnexistant("no_permission", "&cYou do not have permission to execute this command!", configuration);
      this.setIfUnexistant("no_server", "&cThe specified server does not exist.", configuration);
      this.setIfUnexistant("no_server_permission", "&cYou don't have permission to access this server.", configuration);
      this.setIfUnexistant("outdated_client", "Outdated client! Please use {0}", configuration);
      this.setIfUnexistant("outdated_server", "Outdated server! I'm still on {0}", configuration);
      this.setIfUnexistant("proxy_full", "Server is full!", configuration);
      this.setIfUnexistant("restart", "[Proxy] Proxy restarting.", configuration);
      this.setIfUnexistant("server_list", "&6You may connect to the following servers at this time: ", configuration);
      this.setIfUnexistant("server_went_down", "&cThe server you were previously on went down, you have been connected to a fallback server", configuration);
      this.setIfUnexistant("total_players", "Total players online: {0}", configuration);
      this.setIfUnexistant("name_invalid", "Username contains invalid characters.", configuration);
      this.setIfUnexistant("ping_cannot_connect", "&c[Bungee] Can't connect to server.", configuration);
      this.setIfUnexistant("offline_mode_player", "Not authenticated with Minecraft.net", configuration);
      this.setIfUnexistant("secure_profile_required", "A secure profile is required to join this server.", configuration);
      this.setIfUnexistant("secure_profile_expired", "Secure profile expired.", configuration);
      this.setIfUnexistant("secure_profile_invalid", "Secure profile invalid.", configuration);
      this.setIfUnexistant("message_needed", "&cYou must supply a message.", configuration);
      this.setIfUnexistant("error_occurred_player", "&cAn error occurred while parsing your message. (Hover for details)", configuration);
      this.setIfUnexistant("error_occurred_console", "&cAn error occurred while parsing your message: {0}", configuration);
      this.setIfUnexistant("server_command_hover_players", "{0} players", configuration);
      this.setIfUnexistant("click_to_connect", "Click to connect to the server", configuration);
      this.setIfUnexistant("username_needed", "&cPlease follow this command by a user name.", configuration);
      this.setIfUnexistant("user_not_online", "&cThat user is not online.", configuration);
      this.setIfUnexistant("user_online_at", "&a{0} &ris online at {1}", configuration);
      this.setIfUnexistant("send_cmd_usage", "&cNot enough arguments, usage: /send <server|player|all|current> <target>", configuration);
      this.setIfUnexistant("player_only", "&cOnly in game players can use this command", configuration);
      this.setIfUnexistant("you_got_summoned", "&6Summoned to {0} by {1}", configuration);
      this.setIfUnexistant("command_perms_groups", "&6You have the following groups: {0}", configuration);
      this.setIfUnexistant("command_perms_permission", "&9- {0}", configuration);
      this.setIfUnexistant("command_ip", "&9IP of {0} is {1}", configuration);
      this.setIfUnexistant("illegal_chat_characters", "&cIllegal characters in chat ({0})", configuration);
      this.setIfUnexistant("antibot_latency", "&c&lFlameCord\n\n&c\u00a1Your ping is too high! ({0}ms)\n\n&cError? Contact us on discord.gg/gF36AT3", configuration);
      this.setIfUnexistant("antibot_accounts", "&c&lFlameCord\n\n&c\u00a1You have too many accounts! ({0})\n\n&cError? Contact us on discord.gg/gF36AT3", configuration);
      this.setIfUnexistant("antibot_fastchat", "&c&lFlameCord\n\n&c\u00a1You are chatting too fast!\n\n&cError? Contact us on discord.gg/gF36AT3", configuration);
      this.setIfUnexistant("antibot_fastchat_cancel", "&c\u00a1You are repeating chats too fast! Please &lSTOP!!!&r", configuration);
      this.setIfUnexistant("antibot_firewall", "&c&lFlameCord\n\n&c\u00a1You are blacklisted from this server!\n\n&cError? Contact us on discord.gg/gF36AT3", configuration);
      this.setIfUnexistant("antibot_nickname", "&c&lFlameCord\n\n&c\u00a1Your nickname was detected as bot! ({0})\n\n&cError? Contact us on discord.gg/gF36AT3", configuration);
      this.setIfUnexistant("antibot_password", "&c&lFlameCord\n\n&c\u00a1Use another password! ({0})\n\n&cError? Contact us on discord.gg/gF36AT3", configuration);
      this.setIfUnexistant("antibot_ratelimit", "&c&lFlameCord\n\n&c\u00a1You are connecting too fast! ({0})\n\n&cError? Contact us on discord.gg/gF36AT3", configuration);
      this.setIfUnexistant("antibot_reconnect_reconnect", "&cReconnect &b{0}&c more times", configuration);
      this.setIfUnexistant("antibot_reconnect_ping", "&cRefresh server list &b{0}&c more times", configuration);
      this.setIfUnexistant("antibot_reconnect_message", "&c&lFlameCord\n\n{0}\n{1}\n\n&c(Do it slowly)\n\n&cError? Contact us on discord.gg/gF36AT3", configuration);
      this.setIfUnexistant("antibot_country", "&c&lFlameCord\n\n&c\u00a1Your country {0} is blacklisted!\n\n&cError? Contact us on discord.gg/gF36AT3", configuration);
      this.setIfUnexistant("antibot_proxy", "&c&lFlameCord\n\n&c\u00a1You are using a Proxy/VPN!\n\n&cError? Contact us on discord.gg/gF36AT3", configuration);
      this.setIfUnexistant("antibot_lockdown", "&c&lFlameCord\n\n&cServer locked. \u00a1Wait a minute to join!\n\n&cError? Contact us on discord.gg/gF36AT3", configuration);
      this.setIfUnexistant("antibot_stats", "&c&lFlameCord Antibot Stats\n &7\u25a0 Total Pings: &a{0}\n &7\u25a0 Total Connections: &b{1}\n\n &7\u25a0 Current Pings: &a{2}/s\n &7\u25a0 Current Connections: &b{3}/s\n\n &7\u25a0 Total Firewalled: &b{4}\n &7\u25a0 Current Firewalled: &b{5}/s", configuration);
      this.setIfUnexistant("antibot_stats_actionbar", "&ePings: &f{0}/s &7- &eConnections: &f{1}/s&7 - &eFirewalled:&f {2}", configuration);
      this.setIfUnexistant("antibot_limbo_check_in_progress", "&eChecking...", configuration);
      this.setIfUnexistant("antibot_limbo_check_completed", "&aPassed!", configuration);
      this.setIfUnexistant("antibot_limbo_enter_captcha", "&cNeed Captcha", configuration);
      this.setIfUnexistant("antibot_limbo_wrong_captcha", "&cWrong captcha", configuration);
      this.setIfUnexistant("antibot_limbo_wait_verification", "&eVerification in progress...", configuration);
      this.setIfUnexistant("antibot_limbo_enter_number", "&cPlease write the captcha number", configuration);
      this.setIfUnexistant("antibot_limbo_verification_passed", "&aVerified!", configuration);
      this.setIfUnexistant("antibot_limbo_kick", "&c&lFlameCord\n\n&c\u00a1You failed the limbo check!\n\n&cError? Contact us on discord.gg/gF36AT3", configuration);
      this.setIfUnexistant("antibot_limbo_high_latency", "&c&lFlameCord\n\n&c\u00a1You failed the limbo check! (Latency)\n\n&cError? Contact us on discord.gg/gF36AT3", configuration);
      this.setIfUnexistant("antibot_limbo_too_big_packet", "&c&lFlameCord\n\n&c\u00a1You failed the limbo check! (Big Packet)\n\n&cError? Contact us on discord.gg/gF36AT3", configuration);
      this.setIfUnexistant("antibot_limbo_requires_ping", "&eRefresh the server list", configuration);
      this.setIfUnexistant("antibot_limbo_too_many_checks", "&cToo many checks. Wait 1 minute.", configuration);
      this.setIfUnexistant("antibot_notify_blocked_single", "&e[FlameCord] &cBlocked: &f{0}", configuration);
      this.setIfUnexistant("antibot_notify_blocked_multiple", "&e[FlameCord] &cBlocked: &f{0} players", configuration);
      this.setIfUnexistant("flamecord_firewall_help", "&c/flamecord firewall <add/remove> <ip>", configuration);
      this.setIfUnexistant("flamecord_firewall_add", "&cThe ip {0} was added to the firewall!", configuration);
      this.setIfUnexistant("flamecord_firewall_remove", "&cThe ip {0} was removed from the firewall!", configuration);
      this.setIfUnexistant("flamecord_accounts_help", "&9Usage: /accounts &e<add/remove> <ip> <name>", configuration);
      this.setIfUnexistant("flamecord_accounts_add", "&aNickname &e{0} &ahas been added to the account with IP &e{1}.", configuration);
      this.setIfUnexistant("flamecord_accounts_remove", "&aNickname &e{0} &ahas been removed from the account with IP &e{1}.", configuration);
      this.setIfUnexistant("flamecord_accounts_clear", "&aAll nicknames have been cleared from the account with IP &e{0}.", configuration);
      this.setIfUnexistant("flamecord_bplugins_nopermission", "&cYou don't have permission to do this!", configuration);
      this.setIfUnexistant("flamecord_bplugins_separator", ", ", configuration);
      this.setIfUnexistant("flamecord_bplugins_header", "&aPlugins ({0}): ", configuration);
      this.setIfUnexistant("flamecord_bip_nopermission", "&cYou don't have permission to do this!", configuration);
      this.setIfUnexistant("flamecord_bip_offline", "&cThe player is not online!", configuration);
      this.setIfUnexistant("flamecord_bip_usage", "&c/bip <player>", configuration);
      this.setIfUnexistant("flamecord_bip", "&aInformation about {0}&a:\n&aUUID: &b{1}\n&aIP: &b{2}\n&aPing: &b{3}ms\n&aLocale: &b{4}\n&aView Distance: &b{5}\n&aCurrent Server: &b{6}", configuration);
      this.setIfUnexistant("flamecord_bkick_nopermission", "&cYou don't have permission to use this command!", configuration);
      this.setIfUnexistant("flamecord_bkick_default", "&cYou have been kicked from the server.", configuration);
      this.setIfUnexistant("flamecord_bkick_notfound", "&cPlayer not found or is not currently connected.", configuration);
      this.setIfUnexistant("flamecord_bkick_usage", "&cUsage: /bkick <player> [reason]", configuration);
      this.setIfUnexistant("flamecord_bkick", "&c{0} has been kicked from the server.", configuration);
      this.setIfUnexistant("command_list_format", "&aServers:&r", configuration);
      this.setIfUnexistant("flamecord_lobby_not_from_console", "&cThis command cannot be used from the console.", configuration);
      this.setIfUnexistant("flamecord_lobby_command_disabled", "&cThe lobby command is disabled.", configuration);
      this.setIfUnexistant("flamecord_lobby_balancer_disabled", "&cBalancer is currently disabled.", configuration);
      this.setIfUnexistant("flamecord_lobby_no_fallback_configured", "&cThere is no fallback server configured.", configuration);
      this.setIfUnexistant("flamecord_lobby_already_connected", "&eYou are already connected to the fallback server.", configuration);
      this.setIfUnexistant("flamecord_lobby_command_blacklisted", "&cYou cannot use the lobby command from this server.", configuration);
      this.setIfUnexistant("flamecord_lobby_no_servers_available", "&cNo available servers to connect to.", configuration);
      this.setIfUnexistant("flamecord_lobby_connecting", "&aConnecting you to the best available lobby...", configuration);
      this.setIfUnexistant("flamecord_lobby_connection_failed", "&cFailed to connect to the server. Please try again later.", configuration);

      for(String key : configuration.getKeys()) {
         Object value = configuration.get(key);
         if (value instanceof String) {
            this.messages.put(key, ChatColor.translateAlternateColorCodes('&', (String)value));
         }
      }

      this.save(configuration, configurationFile);
   }

   public String getTranslation(String name, Object... args) {
      if (!this.messages.containsKey(name)) {
         this.logger.warning("[FlameCord] Tried to get translation '" + name + "' from messages.yml file but wasn't found. Please try resetting this file or report to a developer.");
      }

      return MessageFormat.format((String)this.messages.getOrDefault(name, "<translation '" + name + "' missing>"), args);
   }
}
