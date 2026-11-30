package net.md_5.bungee.module.cmd.find;

import net.md_5.bungee.api.plugin.Plugin;

public class PluginFind extends Plugin {
   public void onEnable() {
      this.getProxy().getPluginManager().registerCommand(this, new CommandFind());
   }
}
