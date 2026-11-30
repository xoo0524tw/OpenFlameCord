package net.md_5.bungee.conf;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.SocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import lombok.Generated;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.config.ConfigurationAdapter;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.util.CaseInsensitiveMap;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.DumperOptions.FlowStyle;
import org.yaml.snakeyaml.error.YAMLException;

public class YamlConfig implements ConfigurationAdapter {
   private final Yaml yaml;
   private Map<String, Object> config;
   private final File file;

   public YamlConfig() {
      this(new File("config.yml"));
   }

   public YamlConfig(File file) {
      this.file = file;
      DumperOptions options = new DumperOptions();
      options.setDefaultFlowStyle(FlowStyle.BLOCK);
      this.yaml = new Yaml(options);
   }

   public void load() {
      this.load(true);
   }

   public void load(boolean doPermissions) {
      try {
         this.file.createNewFile();
         InputStream is = new FileInputStream(this.file);

         try {
            try {
               this.config = (Map)this.yaml.load(is);
            } catch (YAMLException ex) {
               throw new RuntimeException("Invalid configuration encountered - this is a configuration error and NOT a bug! Please attempt to fix the error or see https://www.spigotmc.org/ for help.", ex);
            }
         } catch (Throwable var7) {
            try {
               is.close();
            } catch (Throwable var5) {
               var7.addSuppressed(var5);
            }

            throw var7;
         }

         is.close();
         if (this.config == null) {
            this.config = new CaseInsensitiveMap();
         } else {
            this.config = new CaseInsensitiveMap(this.config);
         }
      } catch (IOException ex) {
         throw new RuntimeException("Could not load configuration!", ex);
      }

      if (doPermissions) {
         Map<String, Object> permissions = (Map)this.get("permissions", (Object)null);
         if (permissions == null) {
            this.set("permissions.default", Arrays.asList("bungeecord.command.server", "bungeecord.command.list"));
            this.set("permissions.admin", Arrays.asList("bungeecord.command.alert", "bungeecord.command.alertraw", "bungeecord.command.end", "bungeecord.command.ip", "bungeecord.command.reload", "bungeecord.command.kick", "bungeecord.command.send", "bungeecord.command.find", "bungeecord.command.perms"));
         }

         Map<String, Object> groups = (Map)this.get("groups", (Object)null);
         if (groups == null) {
            this.set("groups.md_5", Collections.singletonList("default"));
         }

      }
   }

   private <T> T get(String path, T def) {
      return (T)this.get(path, def, this.config);
   }

   private <T> T get(String path, T def, Map submap) {
      int index = path.indexOf(46);
      if (index == -1) {
         Object val = submap.get(path);
         if (val == null && def != null) {
            val = def;
            submap.put(path, def);
            this.save();
         }

         return (T)val;
      } else {
         String first = path.substring(0, index);
         String second = path.substring(index + 1, path.length());
         Map sub = (Map)submap.get(first);
         if (sub == null) {
            sub = new LinkedHashMap();
            submap.put(first, sub);
         }

         return (T)this.get(second, def, sub);
      }
   }

   private void set(String path, Object val) {
      this.set(path, val, this.config);
   }

   private void set(String path, Object val, Map submap) {
      int index = path.indexOf(46);
      if (index == -1) {
         if (val == null) {
            submap.remove(path);
         } else {
            submap.put(path, val);
         }

         this.save();
      } else {
         String first = path.substring(0, index);
         String second = path.substring(index + 1, path.length());
         Map sub = (Map)submap.get(first);
         if (sub == null) {
            sub = new LinkedHashMap();
            submap.put(first, sub);
         }

         this.set(second, val, sub);
      }

   }

   private void save() {
      try {
         Writer wr = new OutputStreamWriter(new FileOutputStream(this.file), StandardCharsets.UTF_8);

         try {
            this.yaml.dump(this.config, wr);
         } catch (Throwable var5) {
            try {
               wr.close();
            } catch (Throwable var4) {
               var5.addSuppressed(var4);
            }

            throw var5;
         }

         wr.close();
      } catch (IOException ex) {
         ProxyServer.getInstance().getLogger().log(Level.WARNING, "Could not save config", ex);
      }

   }

   public int getInt(String path, int def) {
      Number number = (Number)this.get(path, def);
      return number.intValue();
   }

   public String getString(String path, String def) {
      return (String)this.get(path, def);
   }

   public boolean getBoolean(String path, boolean def) {
      return (Boolean)this.get(path, def);
   }

   public Map<String, ServerInfo> getServers() {
      Map<String, Map<String, Object>> base = (Map)this.get("servers", Collections.singletonMap("lobby", new HashMap()));
      Map<String, ServerInfo> ret = new HashMap();

      for(Map.Entry<String, Map<String, Object>> entry : base.entrySet()) {
         Map<String, Object> val = (Map)entry.getValue();
         String name = (String)entry.getKey();
         String addr = (String)this.get("address", "localhost:25565", val);
         String motd = ChatColor.translateAlternateColorCodes('&', (String)this.get("motd", "&1Just another " + BungeeCord.getInstance().getName() + " - Forced Host", val));
         boolean restricted = (Boolean)this.get("restricted", false, val);
         SocketAddress address = Util.getAddr(addr);
         ServerInfo info = ProxyServer.getInstance().constructServerInfo(name, address, motd, restricted);
         ret.put(name, info);
      }

      return ret;
   }

   public Collection<ListenerInfo> getListeners() {
      Collection<Map<String, Object>> base = (Collection)this.get("listeners", Arrays.asList(new HashMap()));
      Map<String, String> forcedDef = new HashMap();
      forcedDef.put("pvp.md-5.net", "pvp");
      Collection<ListenerInfo> ret = new HashSet();

      for(Map<String, Object> val : base) {
         String motd = (String)this.get("motd", "&1Another " + BungeeCord.getInstance().getName() + " server", val);
         motd = ChatColor.translateAlternateColorCodes('&', motd);
         int maxPlayers = (Integer)this.get("max_players", 1, val);
         boolean forceDefault = (Boolean)this.get("force_default_server", false, val);
         String host = (String)this.get("host", "0.0.0.0:25577", val);
         int tabListSize = (Integer)this.get("tab_size", 60, val);
         SocketAddress address = Util.getAddr(host);
         Map<String, String> forced = new CaseInsensitiveMap((Map)this.get("forced_hosts", forcedDef, val));
         String tabListName = (String)this.get("tab_list", "GLOBAL_PING", val);
         DefaultTabList value = YamlConfig.DefaultTabList.valueOf(tabListName.toUpperCase(Locale.ROOT));
         if (value == null) {
            value = YamlConfig.DefaultTabList.GLOBAL_PING;
         }

         boolean setLocalAddress = (Boolean)this.get("bind_local_address", true, val);
         boolean pingPassthrough = (Boolean)this.get("ping_passthrough", false, val);
         boolean query = (Boolean)this.get("query_enabled", false, val);
         int queryPort = (Integer)this.get("query_port", 25577, val);
         boolean proxyProtocol = (Boolean)this.get("proxy_protocol", false, val);
         List<String> serverPriority = new ArrayList((Collection)this.get("priorities", Collections.EMPTY_LIST, val));
         String defaultServer = (String)this.get("default_server", (Object)null, val);
         String fallbackServer = (String)this.get("fallback_server", (Object)null, val);
         if (defaultServer != null) {
            serverPriority.add(defaultServer);
            this.set("default_server", (Object)null, val);
         }

         if (fallbackServer != null) {
            serverPriority.add(fallbackServer);
            this.set("fallback_server", (Object)null, val);
         }

         if (serverPriority.isEmpty()) {
            serverPriority.add("lobby");
         }

         this.set("priorities", serverPriority, val);
         ListenerInfo info = new ListenerInfo(address, motd, maxPlayers, tabListSize, serverPriority, forceDefault, forced, value.toString(), setLocalAddress, pingPassthrough, queryPort, query, proxyProtocol);
         ret.add(info);
      }

      return ret;
   }

   public Collection<String> getGroups(String player) {
      Map<String, Collection<String>> raw = (Map)this.get("groups", Collections.emptyMap());
      Collection<String> groups = (Collection)raw.get(player);
      Collection<String> ret = groups == null ? new HashSet() : new HashSet(groups);
      ret.add("default");
      return ret;
   }

   public Collection<?> getList(String path, Collection<?> def) {
      return (Collection)this.get(path, def);
   }

   public Collection<String> getPermissions(String group) {
      Collection<String> permissions = (Collection)this.get("permissions." + group, (Object)null);
      return (Collection<String>)(permissions == null ? Collections.EMPTY_SET : permissions);
   }

   private static enum DefaultTabList {
      GLOBAL,
      GLOBAL_PING,
      SERVER;
   }
}
