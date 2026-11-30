package dev._2lstudios.flamecord.configuration;

import dev._2lstudios.flamecord.utils.ColorUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import lombok.Generated;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;

public class FlameCordConfiguration extends FlameConfig {
   private boolean reviewReminderEnabled = true;
   private boolean allowInvalidNames = false;
   private boolean largePayloads = false;
   private boolean optimisticExceptionsEnabled = true;
   private int optimisticExceptionsDefaultThreshold = 1;
   private int optimisticExceptionsDefaultPeriod = 60000;
   private int optimisticExceptionsClientChatAcknowledgementThreshold = 1;
   private int optimisticExceptionsClientChatAcknowledgementPeriod = 1000;
   private boolean balancerEnabled = false;
   private boolean balancerOnJoin = true;
   private boolean balancerFallback = true;
   private boolean balancerLobbyCommand = true;
   private List<String> balancerCommandBlacklist = Arrays.asList("auth");
   private List<String> balancerServers = Arrays.asList("lobby");
   private boolean antibotAccountsEnabled = true;
   private boolean antibotAccountsFirewall = true;
   private int antibotAccountsLimit = 3;
   private boolean antibotAccountsLog = true;
   private Collection<String> antibotAccountsWhitelist = Arrays.asList("Nickname");
   private boolean antibotLatencyEnabled = true;
   private boolean antibotLatencyFirewall = true;
   private int antibotLatencyLimit = 900;
   private boolean antibotLatencyLog = true;
   private boolean antibotCountryEnabled = true;
   private boolean antibotCountryFirewall = true;
   private Collection<String> antibotCountryBlacklist = Arrays.asList("CN", "HK", "RU", "IN", "TH", "ID", "DZ", "VN", "IR", "PK");
   private Collection<String> antibotCountryWhitelist = new ArrayList();
   private Collection<String> antibotFirewalledExceptions = Arrays.asList("BadPacketException", "QuietException", "IllegalStateConfig", "FastException");
   private boolean antibotCountryLog = true;
   private boolean antibotFastChatEnabled = true;
   private boolean antibotFastChatFirewall = true;
   private int antibotFastChatTime = 1000;
   private boolean antibotFastChatLog = true;
   private int antibotFastChatLogCooldown = 1000;
   private boolean isAntibotFastChatRepetitionEnabled = true;
   private boolean isAntibotFastChatRepetitionChat = true;
   private boolean isAntibotFastChatRepetitionFirewall = false;
   private boolean isAntibotFastChatRepetitionKick = false;
   private int antibotFastChatRepetitionThreshold = 2;
   private int antibotFastChatRepetitionLength = 16;
   private int antibotFastChatRepetitionPeriod = 5000;
   private List<String> antibotFastChatRepetitionCommands = Arrays.asList("/r", "/reg", "/register");
   private boolean antibotFirewallEnabled = true;
   private int antibotFirewallExpire = 60;
   private int compressionLevel = 6;
   private boolean antibotFirewallLog = true;
   private boolean antibotFirewallIpset = true;
   private Collection<String> antibotFirewallWhitelist = Arrays.asList("127.0.0.1");
   private boolean antibotNicknameEnabled = true;
   private boolean antibotNicknameFirewall = true;
   private Collection<String> antibotNicknameBlacklist = Arrays.asList("mcstorm", "mcdown", "mcbot", "theresa_bot", "dropbot", "kingbot");
   private boolean antibotNicknameLog = true;
   private boolean antibotPasswordEnabled = true;
   private boolean antibotPasswordFirewall = true;
   private int antibotPasswordLimit = 3;
   private boolean antibotPasswordLog = true;
   private Collection<String> antibotPasswordLoginCommands = Arrays.asList("/login ", "/l ", "/register ", "/reg ");
   private boolean antibotRatelimitEnabled = true;
   private boolean antibotRatelimitFirewall = true;
   private int antibotRatelimitConnectionsPerSecond = 3;
   private int antibotRatelimitPingsPerSecond = 8;
   private boolean antibotRatelimitLog = true;
   private Collection<String> antibotRatelimitWhitelist = Arrays.asList("127.0.0.1");
   private boolean antibotReconnectEnabled = true;
   private int antibotReconnectAttempts = 2;
   private int antibotReconnectPings = 0;
   private int antibotReconnectMaxTime = 15000;
   private int antibotReconnectMinTime = 1000;
   private boolean antibotReconnectLog = true;
   private int antibotReconnectConnectionsTrigger = 1;
   private int antibotReconnectSecondsActive = 5;
   private boolean antibotReconnectGeyserBypass = true;
   private boolean antibotReconnectWhitelist = true;
   private boolean antibotPacketsEnabled = true;
   private boolean antibotPacketsFirewall = true;
   private boolean antibotPacketsLog = true;
   private boolean antibotPacketsDebug = false;
   private double antibotPacketsVlsPerByte = 0.0017;
   private double antibotPacketsVlsPerPacket = 0.01;
   private double antibotPacketsVlsToKick = (double)100.0F;
   private double antibotPacketsVlsToCancel = (double)25.0F;
   private boolean antibotProxyEnabled = true;
   private boolean antibotProxyLog = true;
   private boolean antibotProxyFirewall = true;
   private boolean antibotProxyOnlineCheck = false;
   private String antibotProxyEmail = "flamecord@gmail.com";
   private Collection<String> antibotProxyWhitelist = Arrays.asList("127.0.0.1");
   private List<String> antibotProxyLists = Arrays.asList("https://raw.githubusercontent.com/TheSpeedX/PROXY-List/master/http.txt", "https://raw.githubusercontent.com/clarketm/proxy-list/master/proxy-list-raw.txt", "https://raw.githubusercontent.com/scriptzteam/ProtonVPN-VPN-IPs/main/exit_ips.txt", "https://raw.githubusercontent.com/mmpx12/proxy-list/master/ips-list.txt", "https://check.torproject.org/torbulkexitlist?ip=1.1.1.1", "https://cinsscore.com/list/ci-badguys.txt", "https://lists.blocklist.de/lists/all.txt", "https://blocklist.greensnow.co/greensnow.txt", "https://raw.githubusercontent.com/firehol/blocklist-ipsets/master/stopforumspam_7d.ipset", "https://raw.githubusercontent.com/jetkai/proxy-list/main/online-proxies/txt/proxies.txt", "https://raw.githubusercontent.com/monosans/proxy-list/main/proxies/socks4.txt", "https://raw.githubusercontent.com/X4BNet/lists_vpn/refs/heads/main/output/vpn/ipv4.txt", "https://raw.githubusercontent.com/X4BNet/lists_vpn/refs/heads/main/output/datacenter/ipv4.txt", "https://raw.githubusercontent.com/TheSpeedX/SOCKS-List/master/http.txt", "https://raw.githubusercontent.com/TheSpeedX/SOCKS-List/master/socks4.txt", "https://raw.githubusercontent.com/TheSpeedX/SOCKS-List/master/socks5.txt", "https://raw.githubusercontent.com/ShiftyTR/Proxy-List/master/proxy.txt", "https://raw.githubusercontent.com/dpangestuw/Free-Proxy/main/allive.txt", "https://raw.githubusercontent.com/dpangestuw/Free-Proxy/main/http_proxies.txt", "https://raw.githubusercontent.com/dpangestuw/Free-Proxy/main/socks4_proxies.txt", "https://raw.githubusercontent.com/dpangestuw/Free-Proxy/main/socks5_proxies.txt", "https://raw.githubusercontent.com/officialputuid/KangProxy/main/http/http.txt", "https://raw.githubusercontent.com/officialputuid/KangProxy/main/https/https.txt", "https://raw.githubusercontent.com/officialputuid/KangProxy/main/socks4/socks4.txt", "https://raw.githubusercontent.com/officialputuid/KangProxy/main/socks5/socks5.txt", "https://vakhov.github.io/fresh-proxy-list/http.txt", "https://vakhov.github.io/fresh-proxy-list/https.txt", "https://vakhov.github.io/fresh-proxy-list/socks4.txt", "https://vakhov.github.io/fresh-proxy-list/socks5.txt", "https://raw.githubusercontent.com/monosans/proxy-list/main/proxies.json", "https://raw.githubusercontent.com/Coocoobau/vpn-ip-lists/main/nordvpn-ips.txt", "https://raw.githubusercontent.com/Coocoobau/vpn-ip-lists/main/protonvpn-ips.txt", "https://raw.githubusercontent.com/Coocoobau/vpn-ip-lists/main/windscribevpn-ips.txt", "https://raw.githubusercontent.com/scriptzteam/ProtonVPN-VPN-IPs/main/entry_ips.txt", "http://az0-vpnip-public.oooninja.com/ip.txt", "https://www.dan.me.uk/tornodes", "https://raw.githubusercontent.com/avastel/proxy-bot-ips-lists/main/avastel-proxy-bot-ips-1day.txt", "https://raw.githubusercontent.com/avastel/proxy-bot-ips-lists/main/avastel-proxy-bot-ips-blocklist-5days.txt", "https://raw.githubusercontent.com/avastel/proxy-bot-ips-lists/main/avastel-proxy-bot-ips-blocklist-8days.txt");
   private boolean antibotLockdownEnabled = true;
   private boolean antibotLockdownLog = true;
   private int antibotLockdownPeriodLimit = 4;
   private int antibotLockdownPeriod = 5000;
   private int antibotLockdownDuration = 5000;
   private boolean antibotLimboEnabled = true;
   private boolean antibotLimboLog = true;
   private boolean antibotLimboWhitelist = true;
   private int antibotLimboTriggerConnections = 2;
   private int antibotLimboTriggerPeriod = 5;
   private int antibotLimboTriggerSecondsActive = 5;
   private int antibotLimboDimension = 0;
   private int antibotLimboCaptchaCount = 100;
   private int antibotLimboTimeout = 30;
   private List<String> antibotLimboCaptchaFonts = Arrays.asList("SANS_SERIF", "SERIF", "MONOSPACED");
   private int antibotLimboCaptchaFontSizeMin = 45;
   private int antibotLimboCaptchaFontSizeMax = 55;
   private int antibotLimboCaptchaLengthMin = 4;
   private int antibotLimboCaptchaLengthMax = 6;
   private String antibotLimboCaptchaBackground = "WHITE";
   private int antibotLimboCaptchaForegroundMin = 50;
   private int antibotLimboCaptchaForegroundMax = 205;
   private boolean antibotLimboCaptchaLineRandomColor = true;
   private int antibotLimboCaptchaLineCount = 5;
   private boolean antibotBlockedActionbarEnabled = false;
   private boolean chainedProxySupportEnabled = false;
   private boolean chainedDownstreamProxySupportEnabled = false;
   private int tcpFastOpen = 3;
   private boolean motdEnabled = false;
   private boolean motdServerPlaceholders = false;
   private List<String> motds = Collections.singletonList("&eDefault &cFlameCord&e server &7(%onlineplayers%/%maxplayers%)\n&eEdit on &cflamecord.yml&7 (IridiumColorAPI HEX)");
   private List<String> hexMotds;
   private boolean sampleEnabled = false;
   private List<String> samples = Collections.singletonList("&eDefault &cFlameCord&e server &7(%onlineplayers%/%maxplayers%)\n&eEdit on &cflamecord.yml&7 (IridiumColorAPI HEX)");
   private List<String> hexSamples;
   private boolean protocolEnabled = false;
   private String protocolName = "&c&lMaintenance";
   private boolean protocolAlwaysShow = false;
   private boolean maxPlayersEnabled = false;
   private int maxPlayersAmount = 1000;
   private boolean maxPlayersOneMore = false;
   private boolean fakePlayersEnabled = false;
   private int fakePlayersAmount = 3;
   private String fakePlayersMode = "DIVISION";
   private boolean loggerInitialhandler = false;
   private boolean loggerExceptions = false;
   private boolean loggerDump = false;
   private boolean loggerHaProxy = false;
   private boolean loggerDetailedConnection = true;
   private boolean maintenanceEnabled = false;
   private String maintenanceProtocol = "&c&lMaintenance";
   private String maintenanceMotd = "&c&lMaintenance\n&cCome back later!";
   private List<String> maintenanceSample = Arrays.asList("&c&lMaintenance", "&cCome back later!");
   private String maintenanceKick = "&c&lMaintenance\n\n&cCome back later!";
   private List<String> maintenanceWhitelist = Arrays.asList("");

   public void loadAntibot(Configuration config, Collection<String> whitelistedAddresses) {
      this.antibotBlockedActionbarEnabled = this.setIfUnexistant("antibot.notifications.blocked-actionbar.enabled", this.antibotBlockedActionbarEnabled, config);
      this.antibotLatencyEnabled = this.setIfUnexistant("antibot.latency.enabled", this.antibotLatencyEnabled, config);
      this.antibotLatencyFirewall = this.setIfUnexistant("antibot.latency.firewall", this.antibotLatencyFirewall, config);
      this.antibotLatencyLimit = this.setIfUnexistant("antibot.latency.limit", this.antibotLatencyLimit, config);
      this.antibotLatencyLog = this.setIfUnexistant("antibot.latency.log", this.antibotLatencyLog, config);
      this.antibotAccountsEnabled = this.setIfUnexistant("antibot.accounts.enabled", this.antibotAccountsEnabled, config);
      this.antibotAccountsFirewall = this.setIfUnexistant("antibot.accounts.firewall", this.antibotAccountsFirewall, config);
      this.antibotAccountsLimit = this.setIfUnexistant("antibot.accounts.limit", this.antibotAccountsLimit, config);
      this.antibotAccountsLog = this.setIfUnexistant("antibot.accounts.log", this.antibotAccountsLog, config);
      this.antibotAccountsWhitelist = this.setIfUnexistant("antibot.accounts.whitelist", this.antibotAccountsWhitelist, config);
      this.antibotCountryEnabled = this.setIfUnexistant("antibot.country.enabled", this.antibotCountryEnabled, config);
      this.antibotCountryFirewall = this.setIfUnexistant("antibot.country.firewall", this.antibotCountryFirewall, config);
      this.antibotCountryBlacklist = this.setIfUnexistant("antibot.country.blacklist", this.antibotCountryBlacklist, config);
      this.antibotCountryWhitelist = this.setIfUnexistant("antibot.country.whitelist", this.antibotCountryWhitelist, config);
      this.antibotCountryLog = this.setIfUnexistant("antibot.country.log", this.antibotCountryLog, config);
      this.antibotFastChatEnabled = this.setIfUnexistant("antibot.fastchat.enabled", this.antibotFastChatEnabled, config);
      this.antibotFastChatFirewall = this.setIfUnexistant("antibot.fastchat.firewall", this.antibotFastChatFirewall, config);
      this.antibotFastChatTime = this.setIfUnexistant("antibot.fastchat.time", this.antibotFastChatTime, config);
      this.antibotFastChatLog = this.setIfUnexistant("antibot.fastchat.log", this.antibotFastChatLog, config);
      this.antibotFastChatLogCooldown = this.setIfUnexistant("antibot.fastchat.log_cooldown", this.antibotFastChatLogCooldown, config);
      this.isAntibotFastChatRepetitionEnabled = this.setIfUnexistant("antibot.fastchat.repetition.enabled", this.isAntibotFastChatRepetitionEnabled, config);
      this.isAntibotFastChatRepetitionChat = this.setIfUnexistant("antibot.fastchat.repetition.chat", this.isAntibotFastChatRepetitionChat, config);
      this.antibotFastChatRepetitionThreshold = this.setIfUnexistant("antibot.fastchat.repetition.threshold", this.antibotFastChatRepetitionThreshold, config);
      this.antibotFastChatRepetitionLength = this.setIfUnexistant("antibot.fastchat.repetition.length", this.antibotFastChatRepetitionLength, config);
      this.antibotFastChatRepetitionPeriod = this.setIfUnexistant("antibot.fastchat.repetition.period", this.antibotFastChatRepetitionPeriod, config);
      this.antibotFastChatRepetitionCommands = this.setIfUnexistant("antibot.fastchat.repetition.commands", this.antibotFastChatRepetitionCommands, config);
      this.isAntibotFastChatRepetitionFirewall = this.setIfUnexistant("antibot.fastchat.repetition.firewall", this.isAntibotFastChatRepetitionFirewall, config);
      this.isAntibotFastChatRepetitionKick = this.setIfUnexistant("antibot.fastchat.repetition.kick", this.isAntibotFastChatRepetitionKick, config);
      this.antibotFirewallEnabled = this.setIfUnexistant("antibot.firewall.enabled", this.antibotFirewallEnabled, config);
      this.antibotFirewalledExceptions = this.setIfUnexistant("antibot.firewall.exceptions", this.antibotFirewalledExceptions, config);
      this.antibotFirewallExpire = this.setIfUnexistant("antibot.firewall.time", this.antibotFirewallExpire, config);
      this.antibotFirewallLog = this.setIfUnexistant("antibot.firewall.log", this.antibotFirewallLog, config);
      this.antibotFirewallWhitelist = new HashSet(this.setIfUnexistant("antibot.firewall.whitelist", this.antibotFirewallWhitelist, config));
      this.antibotFirewallIpset = this.setIfUnexistant("antibot.firewall.ipset", this.antibotFirewallIpset, config);
      this.antibotFirewallWhitelist.addAll(whitelistedAddresses);
      this.antibotNicknameEnabled = this.setIfUnexistant("antibot.nickname.enabled", this.antibotNicknameEnabled, config);
      this.antibotNicknameFirewall = this.setIfUnexistant("antibot.nickname.firewall", this.antibotNicknameFirewall, config);
      this.antibotNicknameBlacklist = this.setIfUnexistant("antibot.nickname.blacklist", this.antibotNicknameBlacklist, config);
      this.antibotNicknameLog = this.setIfUnexistant("antibot.nickname.log", this.antibotNicknameLog, config);
      this.antibotPasswordEnabled = this.setIfUnexistant("antibot.password.enabled", this.antibotPasswordEnabled, config);
      this.antibotPasswordFirewall = this.setIfUnexistant("antibot.password.firewall", this.antibotPasswordFirewall, config);
      this.antibotPasswordLimit = this.setIfUnexistant("antibot.password.limit", this.antibotPasswordLimit, config);
      this.antibotPasswordLoginCommands = this.setIfUnexistant("antibot.password.login-commands", this.antibotPasswordLoginCommands, config);
      this.antibotPasswordLog = this.setIfUnexistant("antibot.password.log", this.antibotPasswordLog, config);
      this.antibotRatelimitEnabled = this.setIfUnexistant("antibot.ratelimit.enabled", this.antibotRatelimitEnabled, config);
      this.antibotRatelimitFirewall = this.setIfUnexistant("antibot.ratelimit.firewall", this.antibotRatelimitFirewall, config);
      this.antibotRatelimitConnectionsPerSecond = this.setIfUnexistant("antibot.ratelimit.connections-per-second", this.antibotRatelimitConnectionsPerSecond, config);
      this.antibotRatelimitPingsPerSecond = this.setIfUnexistant("antibot.ratelimit.pings-per-second", this.antibotRatelimitPingsPerSecond, config);
      this.antibotRatelimitLog = this.setIfUnexistant("antibot.ratelimit.log", this.antibotRatelimitLog, config);
      this.antibotRatelimitWhitelist = new HashSet(this.setIfUnexistant("antibot.ratelimit.whitelist", this.antibotRatelimitWhitelist, config));
      this.antibotReconnectEnabled = this.setIfUnexistant("antibot.reconnect.enabled", this.antibotReconnectEnabled, config);
      this.antibotReconnectAttempts = this.setIfUnexistant("antibot.reconnect.attempts", this.antibotReconnectAttempts, config);
      this.antibotReconnectPings = this.setIfUnexistant("antibot.reconnect.ping-attempts", this.antibotReconnectPings, config);
      this.antibotReconnectMaxTime = this.setIfUnexistant("antibot.reconnect.max-time", this.antibotReconnectMaxTime, config);
      this.antibotReconnectMinTime = this.setIfUnexistant("antibot.reconnect.min-time", this.antibotReconnectMinTime, config);
      this.antibotReconnectLog = this.setIfUnexistant("antibot.reconnect.log", this.antibotReconnectLog, config);
      this.antibotReconnectConnectionsTrigger = this.setIfUnexistant("antibot.reconnect.connections-trigger", this.antibotReconnectConnectionsTrigger, config);
      this.antibotReconnectSecondsActive = this.setIfUnexistant("antibot.reconnect.seconds-active", this.antibotReconnectSecondsActive, config);
      this.antibotReconnectGeyserBypass = this.setIfUnexistant("antibot.reconnect.geyser-bypass", this.antibotReconnectGeyserBypass, config);
      this.antibotReconnectWhitelist = this.setIfUnexistant("antibot.reconnect.whitelist", this.antibotReconnectWhitelist, config);
      this.antibotPacketsEnabled = this.setIfUnexistant("antibot.packets.enabled", this.antibotPacketsEnabled, config);
      this.antibotPacketsFirewall = this.setIfUnexistant("antibot.packets.firewall", this.antibotPacketsFirewall, config);
      this.antibotPacketsLog = this.setIfUnexistant("antibot.packets.log", this.antibotPacketsLog, config);
      this.antibotPacketsDebug = this.setIfUnexistant("antibot.packets.debug", this.antibotPacketsDebug, config);
      this.antibotPacketsVlsPerByte = this.setIfUnexistant("antibot.packets.vls-per-byte", this.antibotPacketsVlsPerByte, config);
      this.antibotPacketsVlsPerPacket = this.setIfUnexistant("antibot.packets.vls-per-packet", this.antibotPacketsVlsPerPacket, config);
      this.antibotPacketsVlsToKick = this.setIfUnexistant("antibot.packets.vls-to-kick", this.antibotPacketsVlsToKick, config);
      this.antibotPacketsVlsToCancel = this.setIfUnexistant("antibot.packets.vls-to-cancel", this.antibotPacketsVlsToCancel, config);
      this.antibotProxyEnabled = this.setIfUnexistant("antibot.proxy.enabled", this.antibotProxyEnabled, config);
      this.antibotProxyLog = this.setIfUnexistant("antibot.proxy.log", this.antibotProxyLog, config);
      this.antibotProxyFirewall = this.setIfUnexistant("antibot.proxy.firewall", this.antibotProxyFirewall, config);
      this.antibotProxyOnlineCheck = this.setIfUnexistant("antibot.proxy.online-check", this.antibotProxyOnlineCheck, config);
      this.antibotProxyEmail = this.setIfUnexistant("antibot.proxy.email", this.antibotProxyEmail, config);
      this.antibotProxyWhitelist = this.setIfUnexistant("antibot.proxy.whitelist", this.antibotProxyWhitelist, config);
      this.antibotProxyLists = this.setIfUnexistant("antibot.proxy.lists", this.antibotProxyLists, config);
      this.antibotLockdownEnabled = this.setIfUnexistant("antibot.lockdown.enabled", this.antibotLockdownEnabled, config);
      this.antibotLockdownLog = this.setIfUnexistant("antibot.lockdown.log", this.antibotLockdownLog, config);
      this.antibotLockdownDuration = this.setIfUnexistant("antibot.lockdown.duration", this.antibotLockdownDuration, config);
      this.antibotLockdownPeriod = this.setIfUnexistant("antibot.lockdown.period", this.antibotLockdownPeriod, config);
      this.antibotLockdownPeriodLimit = this.setIfUnexistant("antibot.lockdown.period-limit", this.antibotLockdownPeriodLimit, config);
      this.antibotLimboEnabled = this.setIfUnexistant("antibot.limbo.enabled", this.antibotLimboEnabled, config);
      this.antibotLimboLog = this.setIfUnexistant("antibot.limbo.log", this.antibotLimboLog, config);
      this.antibotLimboWhitelist = this.setIfUnexistant("antibot.limbo.whitelist", this.antibotLimboWhitelist, config);
      this.antibotLimboTriggerConnections = this.setIfUnexistant("antibot.limbo.trigger.connections", this.antibotLimboTriggerConnections, config);
      this.antibotLimboTriggerPeriod = this.setIfUnexistant("antibot.limbo.trigger.period", this.antibotLimboTriggerPeriod, config);
      this.antibotLimboTriggerSecondsActive = this.setIfUnexistant("antibot.limbo.trigger.seconds-active", this.antibotLimboTriggerSecondsActive, config);
      this.antibotLimboDimension = this.setIfUnexistant("antibot.limbo.dimension", this.antibotLimboDimension, config);
      this.antibotLimboCaptchaCount = this.setIfUnexistant("antibot.limbo.captcha-count", this.antibotLimboCaptchaCount, config);
      this.antibotLimboTimeout = this.setIfUnexistant("antibot.limbo.timeout", this.antibotLimboTimeout, config);
      this.antibotLimboCaptchaFonts = this.setIfUnexistant("antibot.limbo.captcha.fonts", this.antibotLimboCaptchaFonts, config);
      this.antibotLimboCaptchaFontSizeMin = this.setIfUnexistant("antibot.limbo.captcha.font-size-min", this.antibotLimboCaptchaFontSizeMin, config);
      this.antibotLimboCaptchaFontSizeMax = this.setIfUnexistant("antibot.limbo.captcha.font-size-max", this.antibotLimboCaptchaFontSizeMax, config);
      this.antibotLimboCaptchaLengthMin = this.setIfUnexistant("antibot.limbo.captcha.length-min", this.antibotLimboCaptchaLengthMin, config);
      this.antibotLimboCaptchaLengthMax = this.setIfUnexistant("antibot.limbo.captcha.length-max", this.antibotLimboCaptchaLengthMax, config);
      this.antibotLimboCaptchaBackground = this.setIfUnexistant("antibot.limbo.captcha.background", this.antibotLimboCaptchaBackground, config);
      this.antibotLimboCaptchaForegroundMin = this.setIfUnexistant("antibot.limbo.captcha.foreground-min", this.antibotLimboCaptchaForegroundMin, config);
      this.antibotLimboCaptchaForegroundMax = this.setIfUnexistant("antibot.limbo.captcha.foreground-max", this.antibotLimboCaptchaForegroundMax, config);
      this.antibotLimboCaptchaLineRandomColor = this.setIfUnexistant("antibot.limbo.captcha.line-random-color", this.antibotLimboCaptchaLineRandomColor, config);
      this.antibotLimboCaptchaLineCount = this.setIfUnexistant("antibot.limbo.captcha.line-count", this.antibotLimboCaptchaLineCount, config);
      this.balancerEnabled = this.setIfUnexistant("balancer.enabled", this.balancerEnabled, config);
      this.balancerOnJoin = this.setIfUnexistant("balancer.on-join", this.balancerOnJoin, config);
      this.balancerFallback = this.setIfUnexistant("balancer.fallback", this.balancerFallback, config);
      this.balancerLobbyCommand = this.setIfUnexistant("balancer.lobby-command", this.balancerLobbyCommand, config);
      this.balancerCommandBlacklist = this.setIfUnexistant("balancer.command-blacklist", this.balancerCommandBlacklist, config);
      this.balancerServers = this.setIfUnexistant("balancer.servers", this.balancerServers, config);
      this.chainedProxySupportEnabled = this.setIfUnexistant("chained-proxy-support", this.chainedProxySupportEnabled, config);
      this.chainedDownstreamProxySupportEnabled = this.setIfUnexistant("chained-proxy.support-downstream", this.chainedDownstreamProxySupportEnabled, config);
   }

   public String getMOTD(int maxPlayers, int onlinePlayers, int protocol) {
      String motd;
      if (protocol >= 735) {
         motd = (String)this.hexMotds.get((new Random()).nextInt(this.hexMotds.size()));
      } else {
         motd = (String)this.motds.get((new Random()).nextInt(this.motds.size()));
      }

      motd = motd.replace("%maxplayers%", String.valueOf(maxPlayers)).replace("%onlineplayers%", String.valueOf(onlinePlayers));
      return motd;
   }

   public String[] getSample(int maxPlayers, int onlinePlayers, int protocol) {
      String sample;
      if (protocol >= 735) {
         sample = (String)this.hexSamples.get((new Random()).nextInt(this.hexSamples.size()));
      } else {
         sample = (String)this.samples.get((new Random()).nextInt(this.samples.size()));
      }

      sample = sample.replace("%maxplayers%", String.valueOf(maxPlayers)).replace("%onlineplayers%", String.valueOf(onlinePlayers));
      return sample.split("\n");
   }

   public String getProtocolName(int maxPlayers, int onlinePlayers) {
      return this.protocolName.replace("%maxplayers%", String.valueOf(maxPlayers)).replace("%onlineplayers%", String.valueOf(onlinePlayers));
   }

   public int getFakePlayersAmount(int players) {
      switch (this.fakePlayersMode) {
         case "STATIC" -> {
            return this.fakePlayersAmount;
         }
         case "RANDOM" -> {
            return (int)(Math.floor(Math.random() * (double)this.fakePlayersAmount) + (double)1.0F);
         }
         case "DIVISION" -> {
            return players / this.fakePlayersAmount;
         }
         default -> {
            return 0;
         }
      }
   }

   public FlameCordConfiguration(ConfigurationProvider configurationProvider, Collection<String> whitelistedAddresses) {
      File configurationFile = new File("./flamecord.yml");
      Configuration configuration = this.load(configurationFile);
      this.reviewReminderEnabled = this.setIfUnexistant("review-reminder.enabled", this.reviewReminderEnabled, configuration);
      this.loggerInitialhandler = this.setIfUnexistant("logger.initialhandler", this.loggerInitialhandler, configuration);
      this.loggerExceptions = this.setIfUnexistant("logger.exceptions", this.loggerExceptions, configuration);
      this.loggerDump = this.setIfUnexistant("logger.dump", this.loggerDump, configuration);
      this.loggerHaProxy = this.setIfUnexistant("logger.haproxy", this.loggerHaProxy, configuration);
      this.loggerDetailedConnection = this.setIfUnexistant("logger.detailed-connect-errors", this.loggerDetailedConnection, configuration);
      this.motdEnabled = this.setIfUnexistant("custom-motd.motd.enabled", this.motdEnabled, configuration);
      this.motdServerPlaceholders = this.setIfUnexistant("custom-motd.motd.server-placeholders", this.motdServerPlaceholders, configuration);
      this.hexMotds = ColorUtil.hexColor((List)(new ArrayList(this.setIfUnexistant("custom-motd.motd.motds", this.motds, configuration))), 735);
      this.motds = ColorUtil.hexColor((List)(new ArrayList(this.setIfUnexistant("custom-motd.motd.motds", this.motds, configuration))), 734);
      this.sampleEnabled = this.setIfUnexistant("custom-motd.sample.enabled", this.sampleEnabled, configuration);
      this.hexSamples = ColorUtil.hexColor((List)(new ArrayList(this.setIfUnexistant("custom-motd.sample.samples", this.samples, configuration))), 735);
      this.samples = ColorUtil.hexColor((List)(new ArrayList(this.setIfUnexistant("custom-motd.sample.samples", this.samples, configuration))), 734);
      this.protocolEnabled = this.setIfUnexistant("custom-motd.protocol.enabled", this.protocolEnabled, configuration);
      this.protocolName = ColorUtil.hexColor(this.setIfUnexistant("custom-motd.protocol.name", this.protocolName, configuration), 735);
      this.protocolAlwaysShow = this.setIfUnexistant("custom-motd.protocol.always-show", this.protocolAlwaysShow, configuration);
      this.maxPlayersEnabled = this.setIfUnexistant("custom-motd.maxplayers.enabled", this.maxPlayersEnabled, configuration);
      this.maxPlayersAmount = this.setIfUnexistant("custom-motd.maxplayers.amount", this.maxPlayersAmount, configuration);
      this.maxPlayersOneMore = this.setIfUnexistant("custom-motd.maxplayers.justonemore", this.maxPlayersOneMore, configuration);
      this.fakePlayersEnabled = this.setIfUnexistant("custom-motd.fakeplayers.enabled", this.fakePlayersEnabled, configuration);
      this.fakePlayersAmount = this.setIfUnexistant("custom-motd.fakeplayers.amount", this.fakePlayersAmount, configuration);
      this.fakePlayersMode = this.setIfUnexistant("custom-motd.fakeplayers.mode", this.fakePlayersMode, configuration);
      this.tcpFastOpen = this.setIfUnexistant("tcp-fast-open", this.tcpFastOpen, configuration);
      this.loadAntibot(configuration, whitelistedAddresses);
      this.allowInvalidNames = this.setIfUnexistant("allow-invalid-names", this.allowInvalidNames, configuration);
      this.balancerEnabled = this.setIfUnexistant("balancer.enabled", this.balancerEnabled, configuration);
      this.balancerOnJoin = this.setIfUnexistant("balancer.on-join", this.balancerOnJoin, configuration);
      this.balancerFallback = this.setIfUnexistant("balancer.fallback", this.balancerFallback, configuration);
      this.balancerLobbyCommand = this.setIfUnexistant("balancer.lobby-command", this.balancerLobbyCommand, configuration);
      this.balancerCommandBlacklist = this.setIfUnexistant("balancer.command-blacklist", this.balancerCommandBlacklist, configuration);
      this.balancerServers = this.setIfUnexistant("balancer.servers", this.balancerServers, configuration);
      this.largePayloads = this.setIfUnexistant("large-payloads", this.largePayloads, configuration);
      this.optimisticExceptionsEnabled = this.setIfUnexistant("optimistic-exceptions.enabled", this.optimisticExceptionsEnabled, configuration);
      this.optimisticExceptionsDefaultThreshold = this.setIfUnexistant("optimistic-exceptions.default.threshold", this.optimisticExceptionsDefaultThreshold, configuration);
      this.optimisticExceptionsDefaultPeriod = this.setIfUnexistant("optimistic-exceptions.default.period", this.optimisticExceptionsDefaultPeriod, configuration);
      this.optimisticExceptionsClientChatAcknowledgementThreshold = this.setIfUnexistant("optimistic-exceptions.client-chat-acknowledgement.threshold", this.optimisticExceptionsClientChatAcknowledgementThreshold, configuration);
      this.optimisticExceptionsClientChatAcknowledgementPeriod = this.setIfUnexistant("optimistic-exceptions.client-chat-acknowledgement.period", this.optimisticExceptionsClientChatAcknowledgementPeriod, configuration);
      this.maintenanceEnabled = this.setIfUnexistant("maintenance.enabled", this.maintenanceEnabled, configuration);
      this.maintenanceProtocol = ColorUtil.hexColor(this.setIfUnexistant("maintenance.protocol", this.maintenanceProtocol, configuration), 735);
      this.maintenanceMotd = ColorUtil.hexColor(this.setIfUnexistant("maintenance.motd", this.maintenanceMotd, configuration), 735);
      this.maintenanceSample = ColorUtil.hexColor((List)this.setIfUnexistant("maintenance.sample", this.maintenanceSample, configuration), 735);
      this.maintenanceKick = ColorUtil.hexColor(this.setIfUnexistant("maintenance.kick", this.maintenanceKick, configuration), 735);
      this.maintenanceWhitelist = this.setIfUnexistant("maintenance.whitelist", this.maintenanceWhitelist, configuration);
      this.save(configuration, configurationFile);
   }

   @Generated
   public boolean isReviewReminderEnabled() {
      return this.reviewReminderEnabled;
   }

   @Generated
   public boolean isAllowInvalidNames() {
      return this.allowInvalidNames;
   }

   @Generated
   public boolean isLargePayloads() {
      return this.largePayloads;
   }

   @Generated
   public boolean isOptimisticExceptionsEnabled() {
      return this.optimisticExceptionsEnabled;
   }

   @Generated
   public int getOptimisticExceptionsDefaultThreshold() {
      return this.optimisticExceptionsDefaultThreshold;
   }

   @Generated
   public int getOptimisticExceptionsDefaultPeriod() {
      return this.optimisticExceptionsDefaultPeriod;
   }

   @Generated
   public int getOptimisticExceptionsClientChatAcknowledgementThreshold() {
      return this.optimisticExceptionsClientChatAcknowledgementThreshold;
   }

   @Generated
   public int getOptimisticExceptionsClientChatAcknowledgementPeriod() {
      return this.optimisticExceptionsClientChatAcknowledgementPeriod;
   }

   @Generated
   public boolean isBalancerEnabled() {
      return this.balancerEnabled;
   }

   @Generated
   public boolean isBalancerOnJoin() {
      return this.balancerOnJoin;
   }

   @Generated
   public boolean isBalancerFallback() {
      return this.balancerFallback;
   }

   @Generated
   public boolean isBalancerLobbyCommand() {
      return this.balancerLobbyCommand;
   }

   @Generated
   public List<String> getBalancerCommandBlacklist() {
      return this.balancerCommandBlacklist;
   }

   @Generated
   public List<String> getBalancerServers() {
      return this.balancerServers;
   }

   @Generated
   public boolean isAntibotAccountsEnabled() {
      return this.antibotAccountsEnabled;
   }

   @Generated
   public boolean isAntibotAccountsFirewall() {
      return this.antibotAccountsFirewall;
   }

   @Generated
   public int getAntibotAccountsLimit() {
      return this.antibotAccountsLimit;
   }

   @Generated
   public boolean isAntibotAccountsLog() {
      return this.antibotAccountsLog;
   }

   @Generated
   public Collection<String> getAntibotAccountsWhitelist() {
      return this.antibotAccountsWhitelist;
   }

   @Generated
   public boolean isAntibotLatencyEnabled() {
      return this.antibotLatencyEnabled;
   }

   @Generated
   public boolean isAntibotLatencyFirewall() {
      return this.antibotLatencyFirewall;
   }

   @Generated
   public int getAntibotLatencyLimit() {
      return this.antibotLatencyLimit;
   }

   @Generated
   public boolean isAntibotLatencyLog() {
      return this.antibotLatencyLog;
   }

   @Generated
   public boolean isAntibotCountryEnabled() {
      return this.antibotCountryEnabled;
   }

   @Generated
   public boolean isAntibotCountryFirewall() {
      return this.antibotCountryFirewall;
   }

   @Generated
   public Collection<String> getAntibotCountryBlacklist() {
      return this.antibotCountryBlacklist;
   }

   @Generated
   public Collection<String> getAntibotCountryWhitelist() {
      return this.antibotCountryWhitelist;
   }

   @Generated
   public Collection<String> getAntibotFirewalledExceptions() {
      return this.antibotFirewalledExceptions;
   }

   @Generated
   public boolean isAntibotCountryLog() {
      return this.antibotCountryLog;
   }

   @Generated
   public boolean isAntibotFastChatEnabled() {
      return this.antibotFastChatEnabled;
   }

   @Generated
   public boolean isAntibotFastChatFirewall() {
      return this.antibotFastChatFirewall;
   }

   @Generated
   public int getAntibotFastChatTime() {
      return this.antibotFastChatTime;
   }

   @Generated
   public boolean isAntibotFastChatLog() {
      return this.antibotFastChatLog;
   }

   @Generated
   public int getAntibotFastChatLogCooldown() {
      return this.antibotFastChatLogCooldown;
   }

   @Generated
   public boolean isAntibotFastChatRepetitionEnabled() {
      return this.isAntibotFastChatRepetitionEnabled;
   }

   @Generated
   public boolean isAntibotFastChatRepetitionChat() {
      return this.isAntibotFastChatRepetitionChat;
   }

   @Generated
   public boolean isAntibotFastChatRepetitionFirewall() {
      return this.isAntibotFastChatRepetitionFirewall;
   }

   @Generated
   public boolean isAntibotFastChatRepetitionKick() {
      return this.isAntibotFastChatRepetitionKick;
   }

   @Generated
   public int getAntibotFastChatRepetitionThreshold() {
      return this.antibotFastChatRepetitionThreshold;
   }

   @Generated
   public int getAntibotFastChatRepetitionLength() {
      return this.antibotFastChatRepetitionLength;
   }

   @Generated
   public int getAntibotFastChatRepetitionPeriod() {
      return this.antibotFastChatRepetitionPeriod;
   }

   @Generated
   public List<String> getAntibotFastChatRepetitionCommands() {
      return this.antibotFastChatRepetitionCommands;
   }

   @Generated
   public boolean isAntibotFirewallEnabled() {
      return this.antibotFirewallEnabled;
   }

   @Generated
   public int getAntibotFirewallExpire() {
      return this.antibotFirewallExpire;
   }

   @Generated
   public int getCompressionLevel() {
      return this.compressionLevel;
   }

   @Generated
   public boolean isAntibotFirewallLog() {
      return this.antibotFirewallLog;
   }

   @Generated
   public boolean isAntibotFirewallIpset() {
      return this.antibotFirewallIpset;
   }

   @Generated
   public Collection<String> getAntibotFirewallWhitelist() {
      return this.antibotFirewallWhitelist;
   }

   @Generated
   public boolean isAntibotNicknameEnabled() {
      return this.antibotNicknameEnabled;
   }

   @Generated
   public boolean isAntibotNicknameFirewall() {
      return this.antibotNicknameFirewall;
   }

   @Generated
   public Collection<String> getAntibotNicknameBlacklist() {
      return this.antibotNicknameBlacklist;
   }

   @Generated
   public boolean isAntibotNicknameLog() {
      return this.antibotNicknameLog;
   }

   @Generated
   public boolean isAntibotPasswordEnabled() {
      return this.antibotPasswordEnabled;
   }

   @Generated
   public boolean isAntibotPasswordFirewall() {
      return this.antibotPasswordFirewall;
   }

   @Generated
   public int getAntibotPasswordLimit() {
      return this.antibotPasswordLimit;
   }

   @Generated
   public boolean isAntibotPasswordLog() {
      return this.antibotPasswordLog;
   }

   @Generated
   public Collection<String> getAntibotPasswordLoginCommands() {
      return this.antibotPasswordLoginCommands;
   }

   @Generated
   public boolean isAntibotRatelimitEnabled() {
      return this.antibotRatelimitEnabled;
   }

   @Generated
   public boolean isAntibotRatelimitFirewall() {
      return this.antibotRatelimitFirewall;
   }

   @Generated
   public int getAntibotRatelimitConnectionsPerSecond() {
      return this.antibotRatelimitConnectionsPerSecond;
   }

   @Generated
   public int getAntibotRatelimitPingsPerSecond() {
      return this.antibotRatelimitPingsPerSecond;
   }

   @Generated
   public boolean isAntibotRatelimitLog() {
      return this.antibotRatelimitLog;
   }

   @Generated
   public Collection<String> getAntibotRatelimitWhitelist() {
      return this.antibotRatelimitWhitelist;
   }

   @Generated
   public boolean isAntibotReconnectEnabled() {
      return this.antibotReconnectEnabled;
   }

   @Generated
   public int getAntibotReconnectAttempts() {
      return this.antibotReconnectAttempts;
   }

   @Generated
   public int getAntibotReconnectPings() {
      return this.antibotReconnectPings;
   }

   @Generated
   public int getAntibotReconnectMaxTime() {
      return this.antibotReconnectMaxTime;
   }

   @Generated
   public int getAntibotReconnectMinTime() {
      return this.antibotReconnectMinTime;
   }

   @Generated
   public boolean isAntibotReconnectLog() {
      return this.antibotReconnectLog;
   }

   @Generated
   public int getAntibotReconnectConnectionsTrigger() {
      return this.antibotReconnectConnectionsTrigger;
   }

   @Generated
   public int getAntibotReconnectSecondsActive() {
      return this.antibotReconnectSecondsActive;
   }

   @Generated
   public boolean isAntibotReconnectGeyserBypass() {
      return this.antibotReconnectGeyserBypass;
   }

   @Generated
   public boolean isAntibotReconnectWhitelist() {
      return this.antibotReconnectWhitelist;
   }

   @Generated
   public boolean isAntibotPacketsEnabled() {
      return this.antibotPacketsEnabled;
   }

   @Generated
   public boolean isAntibotPacketsFirewall() {
      return this.antibotPacketsFirewall;
   }

   @Generated
   public boolean isAntibotPacketsLog() {
      return this.antibotPacketsLog;
   }

   @Generated
   public boolean isAntibotPacketsDebug() {
      return this.antibotPacketsDebug;
   }

   @Generated
   public double getAntibotPacketsVlsPerByte() {
      return this.antibotPacketsVlsPerByte;
   }

   @Generated
   public double getAntibotPacketsVlsPerPacket() {
      return this.antibotPacketsVlsPerPacket;
   }

   @Generated
   public double getAntibotPacketsVlsToKick() {
      return this.antibotPacketsVlsToKick;
   }

   @Generated
   public double getAntibotPacketsVlsToCancel() {
      return this.antibotPacketsVlsToCancel;
   }

   @Generated
   public boolean isAntibotProxyEnabled() {
      return this.antibotProxyEnabled;
   }

   @Generated
   public boolean isAntibotProxyLog() {
      return this.antibotProxyLog;
   }

   @Generated
   public boolean isAntibotProxyFirewall() {
      return this.antibotProxyFirewall;
   }

   @Generated
   public boolean isAntibotProxyOnlineCheck() {
      return this.antibotProxyOnlineCheck;
   }

   @Generated
   public String getAntibotProxyEmail() {
      return this.antibotProxyEmail;
   }

   @Generated
   public Collection<String> getAntibotProxyWhitelist() {
      return this.antibotProxyWhitelist;
   }

   @Generated
   public List<String> getAntibotProxyLists() {
      return this.antibotProxyLists;
   }

   @Generated
   public boolean isAntibotLockdownEnabled() {
      return this.antibotLockdownEnabled;
   }

   @Generated
   public boolean isAntibotLockdownLog() {
      return this.antibotLockdownLog;
   }

   @Generated
   public int getAntibotLockdownPeriodLimit() {
      return this.antibotLockdownPeriodLimit;
   }

   @Generated
   public int getAntibotLockdownPeriod() {
      return this.antibotLockdownPeriod;
   }

   @Generated
   public int getAntibotLockdownDuration() {
      return this.antibotLockdownDuration;
   }

   @Generated
   public boolean isAntibotLimboEnabled() {
      return this.antibotLimboEnabled;
   }

   @Generated
   public boolean isAntibotLimboLog() {
      return this.antibotLimboLog;
   }

   @Generated
   public boolean isAntibotLimboWhitelist() {
      return this.antibotLimboWhitelist;
   }

   @Generated
   public int getAntibotLimboTriggerConnections() {
      return this.antibotLimboTriggerConnections;
   }

   @Generated
   public int getAntibotLimboTriggerPeriod() {
      return this.antibotLimboTriggerPeriod;
   }

   @Generated
   public int getAntibotLimboTriggerSecondsActive() {
      return this.antibotLimboTriggerSecondsActive;
   }

   @Generated
   public int getAntibotLimboDimension() {
      return this.antibotLimboDimension;
   }

   @Generated
   public int getAntibotLimboCaptchaCount() {
      return this.antibotLimboCaptchaCount;
   }

   @Generated
   public int getAntibotLimboTimeout() {
      return this.antibotLimboTimeout;
   }

   @Generated
   public List<String> getAntibotLimboCaptchaFonts() {
      return this.antibotLimboCaptchaFonts;
   }

   @Generated
   public int getAntibotLimboCaptchaFontSizeMin() {
      return this.antibotLimboCaptchaFontSizeMin;
   }

   @Generated
   public int getAntibotLimboCaptchaFontSizeMax() {
      return this.antibotLimboCaptchaFontSizeMax;
   }

   @Generated
   public int getAntibotLimboCaptchaLengthMin() {
      return this.antibotLimboCaptchaLengthMin;
   }

   @Generated
   public int getAntibotLimboCaptchaLengthMax() {
      return this.antibotLimboCaptchaLengthMax;
   }

   @Generated
   public String getAntibotLimboCaptchaBackground() {
      return this.antibotLimboCaptchaBackground;
   }

   @Generated
   public int getAntibotLimboCaptchaForegroundMin() {
      return this.antibotLimboCaptchaForegroundMin;
   }

   @Generated
   public int getAntibotLimboCaptchaForegroundMax() {
      return this.antibotLimboCaptchaForegroundMax;
   }

   @Generated
   public boolean isAntibotLimboCaptchaLineRandomColor() {
      return this.antibotLimboCaptchaLineRandomColor;
   }

   @Generated
   public int getAntibotLimboCaptchaLineCount() {
      return this.antibotLimboCaptchaLineCount;
   }

   @Generated
   public boolean isAntibotBlockedActionbarEnabled() {
      return this.antibotBlockedActionbarEnabled;
   }

   @Generated
   public boolean isChainedProxySupportEnabled() {
      return this.chainedProxySupportEnabled;
   }

   @Generated
   public boolean isChainedDownstreamProxySupportEnabled() {
      return this.chainedDownstreamProxySupportEnabled;
   }

   @Generated
   public int getTcpFastOpen() {
      return this.tcpFastOpen;
   }

   @Generated
   public boolean isMotdEnabled() {
      return this.motdEnabled;
   }

   @Generated
   public boolean isMotdServerPlaceholders() {
      return this.motdServerPlaceholders;
   }

   @Generated
   public boolean isSampleEnabled() {
      return this.sampleEnabled;
   }

   @Generated
   public boolean isProtocolEnabled() {
      return this.protocolEnabled;
   }

   @Generated
   public String getProtocolName() {
      return this.protocolName;
   }

   @Generated
   public boolean isProtocolAlwaysShow() {
      return this.protocolAlwaysShow;
   }

   @Generated
   public boolean isMaxPlayersEnabled() {
      return this.maxPlayersEnabled;
   }

   @Generated
   public int getMaxPlayersAmount() {
      return this.maxPlayersAmount;
   }

   @Generated
   public boolean isMaxPlayersOneMore() {
      return this.maxPlayersOneMore;
   }

   @Generated
   public boolean isFakePlayersEnabled() {
      return this.fakePlayersEnabled;
   }

   @Generated
   public int getFakePlayersAmount() {
      return this.fakePlayersAmount;
   }

   @Generated
   public boolean isLoggerInitialhandler() {
      return this.loggerInitialhandler;
   }

   @Generated
   public boolean isLoggerExceptions() {
      return this.loggerExceptions;
   }

   @Generated
   public boolean isLoggerDump() {
      return this.loggerDump;
   }

   @Generated
   public boolean isLoggerHaProxy() {
      return this.loggerHaProxy;
   }

   @Generated
   public boolean isLoggerDetailedConnection() {
      return this.loggerDetailedConnection;
   }

   @Generated
   public boolean isMaintenanceEnabled() {
      return this.maintenanceEnabled;
   }

   @Generated
   public String getMaintenanceProtocol() {
      return this.maintenanceProtocol;
   }

   @Generated
   public String getMaintenanceMotd() {
      return this.maintenanceMotd;
   }

   @Generated
   public List<String> getMaintenanceSample() {
      return this.maintenanceSample;
   }

   @Generated
   public String getMaintenanceKick() {
      return this.maintenanceKick;
   }

   @Generated
   public List<String> getMaintenanceWhitelist() {
      return this.maintenanceWhitelist;
   }
}
