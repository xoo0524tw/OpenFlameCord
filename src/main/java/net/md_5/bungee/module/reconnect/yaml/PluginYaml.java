package net.md_5.bungee.module.reconnect.yaml;

import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.plugin.Plugin;

public class PluginYaml extends Plugin {
   public void onEnable() {
      for(ListenerInfo info : this.getProxy().getConfig().getListeners()) {
         if (!info.isForceDefault() && this.getProxy().getReconnectHandler() == null) {
            this.getProxy().setReconnectHandler(new YamlReconnectHandler());
            break;
         }
      }

   }
}
