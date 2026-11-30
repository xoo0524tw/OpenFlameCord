package net.md_5.bungee.conf;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.io.File;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import lombok.Generated;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.Favicon;
import net.md_5.bungee.api.ProxyConfig;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.config.ConfigurationAdapter;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.util.CaseInsensitiveMap;
import net.md_5.bungee.util.CaseInsensitiveSet;

public abstract class Configuration implements ProxyConfig {
   private int timeout = 17000;
   private String uuid = UUID.randomUUID().toString();
   private Collection<ListenerInfo> listeners;
   private final Object serversLock = new Object();
   private Map<String, ServerInfo> servers;
   private boolean onlineMode = true;
   private boolean enforceSecureProfile;
   private boolean logCommands;
   private boolean logPings = true;
   private int remotePingCache = -1;
   private int playerLimit = -1;
   private Collection<String> disabledCommands;
   private int serverConnectTimeout = 5000;
   private int remotePingTimeout = 5000;
   private int throttle = 4000;
   private int throttleLimit = 3;
   private boolean ipForward;
   private Favicon favicon;
   private int compressionThreshold = 256;
   private boolean preventProxyConnections;
   private boolean rejectTransfers;
   private int maxPacketsPerSecond = 4096;
   private int maxPacketDataPerSecond = 33554432;
   private boolean forgeSupport = true;

   public void updateServerIPs() {
      Map<String, ServerInfo> newServers = new CaseInsensitiveMap();

      for(ServerInfo info : this.servers.values()) {
         String var10000 = info.getAddress().getHostName();
         InetSocketAddress updated = (InetSocketAddress)Util.getAddr(var10000 + ":" + info.getAddress().getPort());
         ServerInfo updatedInfo = ProxyServer.getInstance().constructServerInfo(info.getName(), updated, info.getMotd(), info.isRestricted());
         newServers.put(info.getName(), updatedInfo);
      }

      this.servers = newServers;
   }

   public void load() {
      synchronized(this.serversLock) {
         ConfigurationAdapter adapter = ProxyServer.getInstance().getConfigurationAdapter();
         adapter.load();
         File fav = new File("server-icon.png");
         if (fav.exists()) {
            try {
               this.favicon = Favicon.create(ImageIO.read(fav));
            } catch (IllegalArgumentException | IOException ex) {
               ProxyServer.getInstance().getLogger().log(Level.WARNING, "Could not load server icon", ex);
            }
         }

         this.listeners = adapter.getListeners();
         this.timeout = adapter.getInt("timeout", this.timeout);
         this.uuid = adapter.getString("stats", this.uuid);
         this.onlineMode = adapter.getBoolean("online_mode", this.onlineMode);
         this.enforceSecureProfile = adapter.getBoolean("enforce_secure_profile", this.enforceSecureProfile);
         this.logCommands = adapter.getBoolean("log_commands", this.logCommands);
         this.logPings = adapter.getBoolean("log_pings", this.logPings);
         this.remotePingCache = adapter.getInt("remote_ping_cache", this.remotePingCache);
         this.playerLimit = adapter.getInt("player_limit", this.playerLimit);
         this.serverConnectTimeout = adapter.getInt("server_connect_timeout", this.serverConnectTimeout);
         this.remotePingTimeout = adapter.getInt("remote_ping_timeout", this.remotePingTimeout);
         this.throttle = adapter.getInt("connection_throttle", this.throttle);
         this.throttleLimit = adapter.getInt("connection_throttle_limit", this.throttleLimit);
         this.ipForward = adapter.getBoolean("ip_forward", this.ipForward);
         this.compressionThreshold = adapter.getInt("network_compression_threshold", this.compressionThreshold);
         this.preventProxyConnections = adapter.getBoolean("prevent_proxy_connections", this.preventProxyConnections);
         this.forgeSupport = adapter.getBoolean("forge_support", this.forgeSupport);
         this.rejectTransfers = adapter.getBoolean("reject_transfers", this.rejectTransfers);
         this.maxPacketsPerSecond = adapter.getInt("max_packets_per_second", this.maxPacketsPerSecond);
         this.maxPacketDataPerSecond = adapter.getInt("max_packets_data_per_second", this.maxPacketDataPerSecond);
         this.disabledCommands = new CaseInsensitiveSet((Collection<String>)adapter.getList("disabled_commands", Arrays.asList("disabledcommandhere")));
         Preconditions.checkArgument(this.listeners != null && !this.listeners.isEmpty(), "No listeners defined.");
         Map<String, ServerInfo> newServers = adapter.getServers();
         Preconditions.checkArgument(newServers != null && !newServers.isEmpty(), "No servers defined");
         if (this.servers == null) {
            this.servers = new CaseInsensitiveMap(newServers);
         } else {
            Map<String, ServerInfo> oldServers = this.getServersCopy();

            for(ServerInfo oldServer : oldServers.values()) {
               ServerInfo newServer = (ServerInfo)newServers.get(oldServer.getName());
               if ((newServer == null || !oldServer.getAddress().equals(newServer.getAddress())) && !oldServer.getPlayers().isEmpty()) {
                  BungeeCord.getInstance().getLogger().info("Moving players off of server: " + oldServer.getName());

                  for(ProxiedPlayer player : oldServer.getPlayers()) {
                     ListenerInfo listener = player.getPendingConnection().getListener();
                     String destinationName = newServers.get(listener.getDefaultServer()) == null ? listener.getDefaultServer() : listener.getFallbackServer();
                     ServerInfo destination = (ServerInfo)newServers.get(destinationName);
                     if (destination == null) {
                        Logger var10000 = BungeeCord.getInstance().getLogger();
                        String var10001 = listener.getDefaultServer();
                        var10000.severe("Couldn't find server " + var10001 + " or " + listener.getFallbackServer() + " to put player " + player.getName() + " on");
                        player.disconnect(BungeeCord.getInstance().getTranslation("fallback_kick", "Not found on reload"));
                     } else {
                        player.connect(destination, (Callback<Boolean>)(success, cause) -> {
                           if (!success) {
                              BungeeCord.getInstance().getLogger().log(Level.WARNING, "Failed to connect " + player.getName() + " to " + destination.getName(), cause);
                              player.disconnect(BungeeCord.getInstance().getTranslation("fallback_kick", cause.getCause().getClass().getName()));
                           }

                        });
                     }
                  }
               } else {
                  newServers.put(oldServer.getName(), oldServer);
               }
            }

            this.servers = new CaseInsensitiveMap(newServers);
         }

         for(ListenerInfo listener : this.listeners) {
            for(int i = 0; i < listener.getServerPriority().size(); ++i) {
               String server = (String)listener.getServerPriority().get(i);
               Preconditions.checkArgument(this.servers.containsKey(server), "Server %s (priority %s) is not defined", server, i);
            }

            for(String server : listener.getForcedHosts().values()) {
               if (!this.servers.containsKey(server)) {
                  ProxyServer.getInstance().getLogger().log(Level.WARNING, "Forced host server {0} is not defined", server);
               }
            }
         }

      }
   }

   /** @deprecated */
   @Deprecated
   public String getFavicon() {
      return this.getFaviconObject().getEncoded();
   }

   public Favicon getFaviconObject() {
      return this.favicon;
   }

   public Map<String, ServerInfo> getServersCopy() {
      synchronized(this.serversLock) {
         return ImmutableMap.copyOf(this.servers);
      }
   }

   public ServerInfo getServerInfo(String name) {
      synchronized(this.serversLock) {
         return (ServerInfo)this.servers.get(name);
      }
   }

   public ServerInfo addServer(ServerInfo server) {
      synchronized(this.serversLock) {
         return (ServerInfo)this.servers.put(server.getName(), server);
      }
   }

   public boolean addServers(Collection<ServerInfo> servers) {
      synchronized(this.serversLock) {
         boolean changed = false;

         for(ServerInfo server : servers) {
            if (server != this.servers.put(server.getName(), server)) {
               changed = true;
            }
         }

         return changed;
      }
   }

   public ServerInfo removeServerNamed(String name) {
      synchronized(this.serversLock) {
         return (ServerInfo)this.servers.remove(name);
      }
   }

   public ServerInfo removeServer(ServerInfo server) {
      synchronized(this.serversLock) {
         return (ServerInfo)this.servers.remove(server.getName());
      }
   }

   public boolean removeServersNamed(Collection<String> names) {
      synchronized(this.serversLock) {
         return this.servers.keySet().removeAll(names);
      }
   }

   public boolean removeServers(Collection<ServerInfo> servers) {
      synchronized(this.serversLock) {
         boolean changed = false;

         for(ServerInfo server : servers) {
            if (null != this.servers.remove(server.getName())) {
               changed = true;
            }
         }

         return changed;
      }
   }

   @Generated
   public int getTimeout() {
      return this.timeout;
   }

   @Generated
   public String getUuid() {
      return this.uuid;
   }

   @Generated
   public Collection<ListenerInfo> getListeners() {
      return this.listeners;
   }

   @Generated
   public Object getServersLock() {
      return this.serversLock;
   }

   @Generated
   public Map<String, ServerInfo> getServers() {
      return this.servers;
   }

   @Generated
   public boolean isOnlineMode() {
      return this.onlineMode;
   }

   @Generated
   public boolean isEnforceSecureProfile() {
      return this.enforceSecureProfile;
   }

   @Generated
   public boolean isLogCommands() {
      return this.logCommands;
   }

   @Generated
   public boolean isLogPings() {
      return this.logPings;
   }

   @Generated
   public int getRemotePingCache() {
      return this.remotePingCache;
   }

   @Generated
   public int getPlayerLimit() {
      return this.playerLimit;
   }

   @Generated
   public Collection<String> getDisabledCommands() {
      return this.disabledCommands;
   }

   @Generated
   public int getServerConnectTimeout() {
      return this.serverConnectTimeout;
   }

   @Generated
   public int getRemotePingTimeout() {
      return this.remotePingTimeout;
   }

   @Generated
   public int getThrottle() {
      return this.throttle;
   }

   @Generated
   public int getThrottleLimit() {
      return this.throttleLimit;
   }

   @Generated
   public boolean isIpForward() {
      return this.ipForward;
   }

   @Generated
   public int getCompressionThreshold() {
      return this.compressionThreshold;
   }

   @Generated
   public boolean isPreventProxyConnections() {
      return this.preventProxyConnections;
   }

   @Generated
   public boolean isRejectTransfers() {
      return this.rejectTransfers;
   }

   @Generated
   public int getMaxPacketsPerSecond() {
      return this.maxPacketsPerSecond;
   }

   @Generated
   public int getMaxPacketDataPerSecond() {
      return this.maxPacketDataPerSecond;
   }

   @Generated
   public boolean isForgeSupport() {
      return this.forgeSupport;
   }
}
