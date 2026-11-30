package net.md_5.bungee.api.plugin;

import java.util.logging.LogRecord;
import java.util.logging.Logger;

public class PluginLogger extends Logger {
   private final String pluginName;

   protected PluginLogger(Plugin plugin) {
      super(plugin.getClass().getCanonicalName(), (String)null);
      this.pluginName = "[" + plugin.getDescription().getName() + "] ";
      this.setParent(plugin.getProxy().getLogger());
   }

   public void log(LogRecord logRecord) {
      String var10001 = this.pluginName;
      logRecord.setMessage(var10001 + logRecord.getMessage());
      super.log(logRecord);
   }
}
