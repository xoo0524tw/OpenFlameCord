package net.md_5.bungee.module.reconnect.yaml;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;
import net.md_5.bungee.api.AbstractReconnectHandler;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.util.CaseInsensitiveMap;
import org.yaml.snakeyaml.Yaml;

public class YamlReconnectHandler extends AbstractReconnectHandler {
   private final Yaml yaml = new Yaml();
   private final File file = new File("locations.yml");
   private final ReadWriteLock lock = new ReentrantReadWriteLock();
   private CaseInsensitiveMap<String> data;

   public YamlReconnectHandler() {
      try {
         this.file.createNewFile();
         FileReader rd = new FileReader(this.file);

         try {
            Map map = (Map)this.yaml.loadAs(rd, Map.class);
            if (map != null) {
               this.data = new CaseInsensitiveMap<String>(map);
            }
         } catch (Throwable var5) {
            try {
               rd.close();
            } catch (Throwable var4) {
               var5.addSuppressed(var4);
            }

            throw var5;
         }

         rd.close();
      } catch (Exception var6) {
         this.file.renameTo(new File("locations.yml.old"));
         ProxyServer.getInstance().getLogger().log(Level.WARNING, "Could not load reconnect locations, resetting them");
      }

      if (this.data == null) {
         this.data = new CaseInsensitiveMap<String>();
      }

   }

   protected ServerInfo getStoredServer(ProxiedPlayer player) {
      this.lock.readLock().lock();

      ServerInfo var2;
      try {
         var2 = ProxyServer.getInstance().getServerInfo((String)this.data.get(this.key(player)));
      } finally {
         this.lock.readLock().unlock();
      }

      return var2;
   }

   public void setServer(ProxiedPlayer player) {
      this.lock.writeLock().lock();

      try {
         this.data.put(this.key(player), player.getReconnectServer() != null ? player.getReconnectServer().getName() : player.getServer().getInfo().getName());
      } finally {
         this.lock.writeLock().unlock();
      }

   }

   private String key(ProxiedPlayer player) {
      InetSocketAddress host = player.getPendingConnection().getVirtualHost();
      String var10000 = player.getName();
      return var10000 + ";" + host.getHostString() + ":" + host.getPort();
   }

   public void save() {
      Map<String, String> copy = new HashMap();
      this.lock.readLock().lock();

      try {
         copy.putAll(this.data);
      } finally {
         this.lock.readLock().unlock();
      }

      try {
         FileWriter wr = new FileWriter(this.file);

         try {
            this.yaml.dump(copy, wr);
         } catch (Throwable var10) {
            try {
               wr.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }

            throw var10;
         }

         wr.close();
      } catch (IOException ex) {
         ProxyServer.getInstance().getLogger().log(Level.WARNING, "Could not save reconnect locations", ex);
      }

   }

   public void close() {
   }
}
