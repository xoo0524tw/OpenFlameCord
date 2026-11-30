package net.md_5.bungee.module.cmd.send;

import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.ServerConnectRequest;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ServerConnectEvent;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.TabExecutor;

public class CommandSend extends Command implements TabExecutor {
   public CommandSend() {
      super("send", "bungeecord.command.send");
   }

   public void execute(CommandSender sender, String[] args) {
      if (args.length != 2) {
         sender.sendMessage(ProxyServer.getInstance().getTranslation("send_cmd_usage"));
      } else {
         ServerInfo server = ProxyServer.getInstance().getServerInfo(args[1]);
         if (server == null) {
            sender.sendMessage(ProxyServer.getInstance().getTranslation("no_server"));
         } else {
            List<ProxiedPlayer> targets;
            if (args[0].equalsIgnoreCase("all")) {
               targets = new ArrayList(ProxyServer.getInstance().getPlayers());
            } else if (args[0].equalsIgnoreCase("current")) {
               if (!(sender instanceof ProxiedPlayer)) {
                  sender.sendMessage(ProxyServer.getInstance().getTranslation("player_only"));
                  return;
               }

               ProxiedPlayer player = (ProxiedPlayer)sender;
               targets = new ArrayList(player.getServer().getInfo().getPlayers());
            } else {
               ServerInfo serverTarget = ProxyServer.getInstance().getServerInfo(args[0]);
               if (serverTarget != null) {
                  targets = new ArrayList(serverTarget.getPlayers());
               } else {
                  ProxiedPlayer player = ProxyServer.getInstance().getPlayer(args[0]);
                  if (player == null) {
                     sender.sendMessage(ProxyServer.getInstance().getTranslation("user_not_online"));
                     return;
                  }

                  targets = Collections.singletonList(player);
               }
            }

            SendCallback callback = new SendCallback(sender);

            for(ProxiedPlayer player : targets) {
               ServerConnectRequest request = ServerConnectRequest.builder().target(server).reason(ServerConnectEvent.Reason.COMMAND).callback(new SendCallback.Entry(callback, player, server)).build();
               player.connect(request);
            }

            String var10001 = String.valueOf(ChatColor.DARK_GREEN);
            sender.sendMessage(var10001 + "Attempting to send " + targets.size() + " players to " + server.getName());
         }
      }
   }

   public Iterable<String> onTabComplete(CommandSender sender, String[] args) {
      if (args.length <= 2 && args.length != 0) {
         Set<String> matches = new HashSet();
         if (args.length == 1) {
            String search = args[0].toLowerCase(Locale.ROOT);

            for(ProxiedPlayer player : ProxyServer.getInstance().getPlayers()) {
               if (player.getName().toLowerCase(Locale.ROOT).startsWith(search)) {
                  matches.add(player.getName());
               }
            }

            if ("all".startsWith(search)) {
               matches.add("all");
            }

            if ("current".startsWith(search)) {
               matches.add("current");
            }
         } else {
            String search = args[1].toLowerCase(Locale.ROOT);

            for(String server : ProxyServer.getInstance().getServers().keySet()) {
               if (server.toLowerCase(Locale.ROOT).startsWith(search)) {
                  matches.add(server);
               }
            }
         }

         return matches;
      } else {
         return ImmutableSet.of();
      }
   }

   protected static class SendCallback {
      private final Map<ServerConnectRequest.Result, List<String>> results = new HashMap();
      private final CommandSender sender;
      private int count = 0;

      public SendCallback(CommandSender sender) {
         this.sender = sender;

         for(ServerConnectRequest.Result result : ServerConnectRequest.Result.values()) {
            this.results.put(result, Collections.synchronizedList(new ArrayList()));
         }

      }

      public void lastEntryDone() {
         CommandSender var10000 = this.sender;
         String var10001 = ChatColor.GREEN.toString();
         var10000.sendMessage(var10001 + String.valueOf(ChatColor.BOLD) + "Send Results:");

         for(Map.Entry<ServerConnectRequest.Result, List<String>> entry : this.results.entrySet()) {
            ComponentBuilder builder = new ComponentBuilder("");
            if (!((List)entry.getValue()).isEmpty()) {
               builder.event(new HoverEvent(HoverEvent.Action.SHOW_TEXT, (new ComponentBuilder(Joiner.on(", ").join((Iterable)entry.getValue()))).color(ChatColor.YELLOW).create()));
            }

            builder.append(((ServerConnectRequest.Result)entry.getKey()).name() + ": ").color(ChatColor.GREEN);
            builder.append("" + ((List)entry.getValue()).size()).bold(true);
            this.sender.sendMessage(builder.create());
         }

      }

      public static class Entry implements Callback<ServerConnectRequest.Result> {
         private final SendCallback callback;
         private final ProxiedPlayer player;
         private final ServerInfo target;

         public Entry(SendCallback callback, ProxiedPlayer player, ServerInfo target) {
            this.callback = callback;
            this.player = player;
            this.target = target;
            ++this.callback.count;
         }

         public void done(ServerConnectRequest.Result result, Throwable error) {
            ((List)this.callback.results.get(result)).add(this.player.getName());
            if (result == ServerConnectRequest.Result.SUCCESS) {
               this.player.sendMessage(ProxyServer.getInstance().getTranslation("you_got_summoned", this.target.getName(), this.callback.sender.getName()));
            }

            if (--this.callback.count == 0) {
               this.callback.lastEntryDone();
            }

         }
      }
   }
}
