package net.md_5.bungee.module.cmd.server;

import java.util.Locale;
import java.util.Map;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ServerConnectEvent;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.TabExecutor;

public class CommandServer extends Command implements TabExecutor {
   public CommandServer() {
      super("server", "bungeecord.command.server");
   }

   public void execute(CommandSender sender, String[] args) {
      Map<String, ServerInfo> servers = ProxyServer.getInstance().getServers();
      if (args.length == 0) {
         if (sender instanceof ProxiedPlayer) {
            sender.sendMessage(ProxyServer.getInstance().getTranslation("current_server", ((ProxiedPlayer)sender).getServer().getInfo().getName()));
         }

         ComponentBuilder serverList = (new ComponentBuilder()).appendLegacy(ProxyServer.getInstance().getTranslation("server_list"));
         boolean first = true;

         for(ServerInfo server : servers.values()) {
            if (server.canAccess(sender)) {
               TextComponent serverTextComponent = new TextComponent(first ? server.getName() : ", " + server.getName());
               int count = server.getPlayers().size();
               HoverEvent.Action var10003 = HoverEvent.Action.SHOW_TEXT;
               ProxyServer var10006 = ProxyServer.getInstance();
               Object[] var10008 = new Object[]{count};
               serverTextComponent.setHoverEvent(new HoverEvent(var10003, (new ComponentBuilder(var10006.getTranslation("server_command_hover_players", var10008) + "\n")).appendLegacy(ProxyServer.getInstance().getTranslation("click_to_connect")).create()));
               serverTextComponent.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/server " + server.getName()));
               serverList.append((BaseComponent)serverTextComponent);
               first = false;
            }
         }

         sender.sendMessage(serverList.create());
      } else {
         if (!(sender instanceof ProxiedPlayer)) {
            return;
         }

         ProxiedPlayer player = (ProxiedPlayer)sender;
         ServerInfo server = (ServerInfo)servers.get(args[0]);
         if (server == null) {
            player.sendMessage(ProxyServer.getInstance().getTranslation("no_server"));
         } else if (!server.canAccess(player)) {
            player.sendMessage(ProxyServer.getInstance().getTranslation("no_server_permission"));
         } else {
            player.connect(server, ServerConnectEvent.Reason.COMMAND);
         }
      }

   }

   public Iterable<String> onTabComplete(CommandSender sender, String[] args) {
      String serverFilter = args.length == 0 ? "" : args[0].toLowerCase(Locale.ROOT);
      return () -> ProxyServer.getInstance().getServersCopy().values().stream().filter((serverInfo) -> serverInfo.getName().toLowerCase(Locale.ROOT).startsWith(serverFilter) && serverInfo.canAccess(sender)).map(ServerInfo::getName).iterator();
   }
}
