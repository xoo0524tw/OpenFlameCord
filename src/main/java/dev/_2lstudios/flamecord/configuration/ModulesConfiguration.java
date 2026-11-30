package dev._2lstudios.flamecord.configuration;

import java.io.File;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;

public class ModulesConfiguration extends FlameConfig {
   public boolean reconnectEnabled = false;
   public boolean alertEnabled = true;
   public boolean findEnabled = true;
   public boolean ipEnabled = true;
   public boolean listEnabled = true;
   public boolean permsEnabled = true;
   public boolean reloadEnabled = true;
   public boolean sendEnabled = true;
   public boolean serverEnabled = true;

   public ModulesConfiguration(ConfigurationProvider configurationProvider) {
      File configurationFile = new File("./modules.yml");
      Configuration configuration = this.load(configurationFile);
      this.alertEnabled = this.setIfUnexistant("alert.enabled", this.alertEnabled, configuration);
      this.findEnabled = this.setIfUnexistant("find.enabled", this.findEnabled, configuration);
      this.ipEnabled = this.setIfUnexistant("ip.enabled", this.ipEnabled, configuration);
      this.listEnabled = this.setIfUnexistant("list.enabled", this.listEnabled, configuration);
      this.permsEnabled = this.setIfUnexistant("perms.enabled", this.permsEnabled, configuration);
      this.reloadEnabled = this.setIfUnexistant("reload.enabled", this.reloadEnabled, configuration);
      this.sendEnabled = this.setIfUnexistant("send.enabled", this.sendEnabled, configuration);
      this.serverEnabled = this.setIfUnexistant("server.enabled", this.serverEnabled, configuration);
      this.reconnectEnabled = this.setIfUnexistant("reconnect.enabled", this.reconnectEnabled, configuration);
      this.save(configuration, configurationFile);
   }
}
