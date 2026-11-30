package net.md_5.bungee.command;

import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.plugin.Command;

public class CommandBungee extends Command {
   public CommandBungee() {
      super("bungee");
   }

   public void execute(CommandSender sender, String[] args) {
      String var10002 = ProxyServer.getInstance().getName();
      sender.sendMessage(TextComponent.fromLegacyText(ChatColor.translateAlternateColorCodes('&', "&8&m\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\n&eThis server is powered by &a" + var10002 + "&e version &c" + ProxyServer.getInstance().getVersion() + "&e.\n&7Created by &bArkFlame Development&7.\n&8 \u00bb &b&nhttps://flamecord.com\n&8&m\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\u2501\n&7&o\"Optimized performance, enhanced security.\"")));
   }
}
