package net.md_5.bungee.module;

import com.google.common.io.ByteStreams;
import com.google.common.io.Files;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.util.logging.Logger;
import lombok.Generated;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.ProxyServer;

public class JenkinsModuleSource implements ModuleSource {
   public void retrieve(ModuleSpec module, ModuleVersion version) {
      Logger var10000 = ProxyServer.getInstance().getLogger();
      String var10001 = module.getName();
      var10000.info("Attempting to Jenkins download module " + var10001 + " v" + version.getBuild());

      try {
         String url = String.format("https://api.papermc.io/v2/projects/%1$s/versions/%2$s/builds/%3$s/downloads/%4$s-%2$s-%3$s.jar", "waterfall", ProxyServer.getInstance().getVersion().split(":")[2].split("-")[0], version.getBuild(), module.getName());
         URL website = new URL(url);
         URLConnection con = website.openConnection();
         con.setConnectTimeout(15000);
         con.setReadTimeout(15000);
         con.setRequestProperty("User-Agent", "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/47.0.2526.106 Safari/537.36");
         Files.write(ByteStreams.toByteArray(con.getInputStream()), module.getFile());
         ProxyServer.getInstance().getLogger().info("Download complete");
      } catch (IOException ex) {
         ProxyServer.getInstance().getLogger().warning("Failed to download: " + Util.exception(ex));
      }

   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof JenkinsModuleSource)) {
         return false;
      } else {
         JenkinsModuleSource other = (JenkinsModuleSource)o;
         return other.canEqual(this);
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof JenkinsModuleSource;
   }

   @Generated
   public int hashCode() {
      int result = 1;
      return 1;
   }

   @Generated
   public String toString() {
      return "JenkinsModuleSource()";
   }
}
