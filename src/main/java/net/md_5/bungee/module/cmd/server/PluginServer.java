package net.md_5.bungee.module.cmd.server;

import net.md_5.bungee.api.plugin.Plugin;

public class PluginServer extends Plugin {
   public void onEnable() {
      this.getProxy().getPluginManager().registerCommand(this, new CommandServer());
   }
}
