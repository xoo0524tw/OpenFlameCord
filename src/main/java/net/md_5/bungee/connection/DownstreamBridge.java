package net.md_5.bungee.connection;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.tree.CommandNode;
import dev._2lstudios.flamecord.FlameCord;
import dev._2lstudios.flamecord.balancer.Balancer;
import io.github.waterfallmc.waterfall.event.ProxyDefineCommandsEvent;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.channel.unix.DomainSocketAddress;
import java.io.DataInput;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import lombok.Generated;
import net.md_5.bungee.ServerConnection;
import net.md_5.bungee.ServerConnector;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.api.event.PlayerConfigurationEvent;
import net.md_5.bungee.api.event.PluginMessageEvent;
import net.md_5.bungee.api.event.ServerConnectEvent;
import net.md_5.bungee.api.event.ServerDisconnectEvent;
import net.md_5.bungee.api.event.ServerKickEvent;
import net.md_5.bungee.api.event.TabCompleteResponseEvent;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.TabExecutor;
import net.md_5.bungee.api.score.Objective;
import net.md_5.bungee.api.score.Position;
import net.md_5.bungee.api.score.Score;
import net.md_5.bungee.api.score.Scoreboard;
import net.md_5.bungee.forge.ForgeServerHandler;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.netty.PacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.packet.BossBar;
import net.md_5.bungee.protocol.packet.BundleDelimiter;
import net.md_5.bungee.protocol.packet.Commands;
import net.md_5.bungee.protocol.packet.FinishConfiguration;
import net.md_5.bungee.protocol.packet.KeepAlive;
import net.md_5.bungee.protocol.packet.Kick;
import net.md_5.bungee.protocol.packet.KnownPacks;
import net.md_5.bungee.protocol.packet.Login;
import net.md_5.bungee.protocol.packet.PlayerListItem;
import net.md_5.bungee.protocol.packet.PlayerListItemRemove;
import net.md_5.bungee.protocol.packet.PlayerListItemUpdate;
import net.md_5.bungee.protocol.packet.PluginMessage;
import net.md_5.bungee.protocol.packet.Respawn;
import net.md_5.bungee.protocol.packet.ScoreboardDisplay;
import net.md_5.bungee.protocol.packet.ScoreboardObjective;
import net.md_5.bungee.protocol.packet.ScoreboardScore;
import net.md_5.bungee.protocol.packet.ScoreboardScoreReset;
import net.md_5.bungee.protocol.packet.ServerData;
import net.md_5.bungee.protocol.packet.SetCompression;
import net.md_5.bungee.protocol.packet.TabCompleteResponse;
import net.md_5.bungee.protocol.packet.Team;
import net.md_5.bungee.tab.TabList;

public class DownstreamBridge extends PacketHandler {
   private static final com.mojang.brigadier.Command DUMMY_COMMAND = (context) -> 0;
   private final ProxyServer bungee;
   private final UserConnection con;
   private final ServerConnection server;
   private boolean receivedLogin;

   public void exception(Throwable t) throws Exception {
      if (!this.server.isObsolete()) {
         ServerInfo def = this.con.updateAndGetNextServer(this.server.getInfo());
         if (this.con.isActive() && Balancer.isEnabled() && Balancer.isFallback() && !Balancer.isServer(this.server) && !Balancer.isServerCommandBlacklisted(this.server.getInfo())) {
            def = Balancer.getBestServer();
         }

         if (def != null) {
            this.server.setObsolete(true);
            this.con.connectNow(def, ServerConnectEvent.Reason.SERVER_DOWN_REDIRECT);
            this.con.sendMessage(this.bungee.getTranslation("server_went_down", def.getName()));
         } else {
            this.con.disconnect(Util.exception(t));
         }

      }
   }

   public void disconnected(ChannelWrapper channel) throws Exception {
      this.server.getInfo().removePlayer(this.con);
      if (this.bungee.getReconnectHandler() != null) {
         this.bungee.getReconnectHandler().setServer(this.con);
      }

      ServerDisconnectEvent serverDisconnectEvent = new ServerDisconnectEvent(this.con, this.server.getInfo());
      this.bungee.getPluginManager().callEvent(serverDisconnectEvent);
      if (!this.server.isObsolete()) {
         ServerInfo def = this.con.updateAndGetNextServer(this.server.getInfo());
         if (this.con.isActive() && Balancer.isEnabled() && Balancer.isFallback() && !Balancer.isServer(this.server) && !Balancer.isServerCommandBlacklisted(this.server.getInfo())) {
            def = Balancer.getBestServer();
         }

         if (def != null) {
            this.server.setObsolete(true);
            this.con.connectNow(def, ServerConnectEvent.Reason.SERVER_DOWN_REDIRECT);
            this.con.sendMessage(this.bungee.getTranslation("server_went_down", def.getName()));
         } else {
            this.con.disconnect(this.bungee.getTranslation("lost_connection"));
         }

      }
   }

   public boolean shouldHandle(PacketWrapper packet) throws Exception {
      return !this.server.isObsolete();
   }

   public void handle(PacketWrapper packet) throws Exception {
      this.con.sendPacket(packet);
   }

   public void handle(KeepAlive alive) throws Exception {
      int timeout = this.bungee.getConfig().getTimeout();
      if (timeout <= 0 || this.server.getKeepAlives().size() < timeout / 50) {
         this.server.getKeepAlives().add(new ServerConnection.KeepAliveData(alive.getRandomId(), System.currentTimeMillis()));
      }

      this.con.unsafe().sendPacket(alive);
      throw CancelSendSignal.INSTANCE;
   }

   public void handle(PlayerListItem playerList) throws Exception {
      boolean skipRewrites = this.bungee.getConfig().isDisableTabListRewrite();
      this.con.getTabListHandler().onUpdate(skipRewrites ? playerList : TabList.rewrite(playerList));
      if (!skipRewrites) {
         throw CancelSendSignal.INSTANCE;
      }
   }

   public void handle(PlayerListItemRemove playerList) throws Exception {
      this.con.getTabListHandler().onUpdate(TabList.rewrite(playerList));
      throw CancelSendSignal.INSTANCE;
   }

   public void handle(PlayerListItemUpdate playerList) throws Exception {
      this.con.getTabListHandler().onUpdate(TabList.rewrite(playerList));
      throw CancelSendSignal.INSTANCE;
   }

   public void handle(ScoreboardObjective objective) throws Exception {
      Scoreboard serverScoreboard = this.con.getServerSentScoreboard();
      switch (objective.getAction()) {
         case 0:
            serverScoreboard.addObjective(new Objective(objective.getName(), objective.getValue().isLeft() ? (String)objective.getValue().getLeft() : this.con.getChatSerializer().toString((BaseComponent)objective.getValue().getRight()), objective.getType() != null ? objective.getType().toString() : null));
            break;
         case 1:
            serverScoreboard.removeObjective(objective.getName());
            break;
         case 2:
            Objective oldObjective = serverScoreboard.getObjective(objective.getName());
            if (oldObjective != null) {
               oldObjective.setValue(objective.getValue().isLeft() ? (String)objective.getValue().getLeft() : this.con.getChatSerializer().toString((BaseComponent)objective.getValue().getRight()));
               oldObjective.setType(objective.getType() != null ? objective.getType().toString() : null);
            }
            break;
         default:
            throw new IllegalArgumentException("Unknown objective action: " + objective.getAction());
      }

   }

   public void handle(ScoreboardScore score) throws Exception {
      Scoreboard serverScoreboard = this.con.getServerSentScoreboard();
      switch (score.getAction()) {
         case 0:
            Score s = new Score(score.getItemName(), score.getScoreName(), score.getValue());
            serverScoreboard.removeScore(score.getItemName());
            serverScoreboard.addScore(s);
            break;
         case 1:
            serverScoreboard.removeScore(score.getItemName());
            break;
         default:
            throw new IllegalArgumentException("Unknown scoreboard action: " + score.getAction());
      }

   }

   public void handle(ScoreboardScoreReset scoreboardScoreReset) throws Exception {
      Scoreboard serverScoreboard = this.con.getServerSentScoreboard();
      if (scoreboardScoreReset.getScoreName() == null) {
         serverScoreboard.removeScore(scoreboardScoreReset.getItemName());
      }

   }

   public void handle(ScoreboardDisplay displayScoreboard) throws Exception {
      Scoreboard serverScoreboard = this.con.getServerSentScoreboard();
      serverScoreboard.setName(displayScoreboard.getName());
      serverScoreboard.setPosition(Position.values()[displayScoreboard.getPosition()]);
   }

   public void handle(Team team) throws Exception {
      Scoreboard serverScoreboard = this.con.getServerSentScoreboard();
      if (team.getMode() == 1) {
         serverScoreboard.removeTeam(team.getName());
      } else {
         net.md_5.bungee.api.score.Team t;
         if (team.getMode() == 0) {
            t = new net.md_5.bungee.api.score.Team(team.getName());
            serverScoreboard.addTeam(t);
         } else {
            t = serverScoreboard.getTeam(team.getName());
         }

         if (t != null) {
            if (team.getMode() == 0 || team.getMode() == 2) {
               t.setDisplayName((String)team.getDisplayName().getLeftOrCompute((component) -> this.con.getChatSerializer().toString(component)));
               t.setPrefix((String)team.getPrefix().getLeftOrCompute((component) -> this.con.getChatSerializer().toString(component)));
               t.setSuffix((String)team.getSuffix().getLeftOrCompute((component) -> this.con.getChatSerializer().toString(component)));
               t.setFriendlyFire(team.getFriendlyFire());
               if (team.getNameTagVisibility() != null) {
                  t.setNameTagVisibility(team.getNameTagVisibility().isLeft() ? (String)team.getNameTagVisibility().getLeft() : ((Team.NameTagVisibility)team.getNameTagVisibility().getRight()).getKey());
               }

               t.setColor((Integer)team.getColor().orElse(0));
               if (team.getCollisionRule() != null) {
                  t.setCollisionRule(team.getCollisionRule().isLeft() ? (String)team.getCollisionRule().getLeft() : ((Team.CollisionRule)team.getCollisionRule().getRight()).getKey());
               }
            }

            if (team.getPlayers() != null) {
               for(String s : team.getPlayers()) {
                  if (team.getMode() != 0 && team.getMode() != 3) {
                     if (team.getMode() == 4) {
                        t.removePlayer(s);
                     }
                  } else {
                     t.addPlayer(s);
                  }
               }
            }
         }

      }
   }

   public void handle(PluginMessage pluginMessage) throws Exception {
      PluginMessageEvent event = new PluginMessageEvent(this.server, this.con, pluginMessage.getTag(), (byte[])pluginMessage.getData().clone());
      if (((PluginMessageEvent)this.bungee.getPluginManager().callEvent(event)).isCancelled()) {
         throw CancelSendSignal.INSTANCE;
      } else if (this.con.getPendingConnection().getVersion() <= 5 && pluginMessage.getTag().equals("MC|Brand")) {
         String serverBrand = new String(pluginMessage.getData(), StandardCharsets.UTF_8);
         pluginMessage.setData((this.bungee.getName() + " <- " + serverBrand).getBytes(StandardCharsets.UTF_8));
         this.con.unsafe().sendPacket(pluginMessage);
         throw CancelSendSignal.INSTANCE;
      } else if (pluginMessage.getTag().equals(this.con.getPendingConnection().getVersion() >= 393 ? "minecraft:brand" : "MC|Brand")) {
         ByteBuf brand = Unpooled.wrappedBuffer(pluginMessage.getData());
         String serverBrand = DefinedPacket.readString(brand);
         brand.release();
         Preconditions.checkState(!serverBrand.contains(this.bungee.getName()), "Cannot connect proxy to itself!");
         brand = ByteBufAllocator.DEFAULT.heapBuffer();
         DefinedPacket.writeString(this.bungee.getName() + " <- " + serverBrand, brand);
         pluginMessage.setData(DefinedPacket.toArray(brand));
         brand.release();
         this.con.unsafe().sendPacket(pluginMessage);
         throw CancelSendSignal.INSTANCE;
      } else if (pluginMessage.getTag().equals("BungeeCord")) {
         DataInput in = pluginMessage.getStream();
         ByteArrayDataOutput out = ByteStreams.newDataOutput();
         label225:
         switch (in.readUTF()) {
            case "ForwardToPlayer": {
               ProxiedPlayer target = this.bungee.getPlayer(in.readUTF());
               if (target != null) {
                  String channel = in.readUTF();
                  short len = in.readShort();
                  byte[] data = new byte[len];
                  in.readFully(data);
                  out.writeUTF(channel);
                  out.writeShort(data.length);
                  out.write(data);
                  byte[] payload = out.toByteArray();
                  target.getServer().sendData("BungeeCord", payload);
               }

               out = null;
               break;
            }
            case "Forward": {
               String target = in.readUTF();
               String channel = in.readUTF();
               short len = in.readShort();
               byte[] data = new byte[len];
               in.readFully(data);
               out.writeUTF(channel);
               out.writeShort(data.length);
               out.write(data);
               byte[] payload = out.toByteArray();
               out = null;
               switch (target) {
                  case "ALL":
                     Iterator var54 = this.bungee.getServers().values().iterator();

                     while(true) {
                        if (!var54.hasNext()) {
                           break label225;
                        }

                        ServerInfo server = (ServerInfo)var54.next();
                        if (server != this.server.getInfo()) {
                           server.sendData("BungeeCord", payload);
                        }
                     }
                  case "ONLINE":
                     Iterator var15 = this.bungee.getServers().values().iterator();

                     while(true) {
                        if (!var15.hasNext()) {
                           break label225;
                        }

                        ServerInfo server = (ServerInfo)var15.next();
                        if (server != this.server.getInfo()) {
                           server.sendData("BungeeCord", payload, false);
                        }
                     }
                  default:
                     ServerInfo server = this.bungee.getServerInfo(target);
                     if (server != null) {
                        server.sendData("BungeeCord", payload);
                     }
                     break label225;
               }
            }
            case "Connect": {
               ServerInfo server = this.bungee.getServerInfo(in.readUTF());
               if (server != null) {
                  this.con.connect(server, ServerConnectEvent.Reason.PLUGIN_MESSAGE);
               }
               break;
            }
            case "ConnectOther": {
               ProxiedPlayer player = this.bungee.getPlayer(in.readUTF());
               if (player != null) {
                  ServerInfo server = this.bungee.getServerInfo(in.readUTF());
                  if (server != null) {
                     player.connect(server);
                  }
               }
               break;
            }
            case "GetPlayerServer": {
               String name = in.readUTF();
               ProxiedPlayer player = this.bungee.getPlayer(name);
               out.writeUTF("GetPlayerServer");
               out.writeUTF(name);
               if (player == null) {
                  out.writeUTF("");
               } else {
                  Server srv = player.getServer();
                  if (srv == null) {
                     out.writeUTF("");
                  } else {
                     out.writeUTF(srv.getInfo().getName());
                  }
               }
               break;
            }
            case "IP":
               out.writeUTF("IP");
               if (this.con.getSocketAddress() instanceof InetSocketAddress) {
                  out.writeUTF(this.con.getAddress().getHostString());
                  out.writeInt(this.con.getAddress().getPort());
               } else {
                  out.writeUTF("unix://" + ((DomainSocketAddress)this.con.getSocketAddress()).path());
                  out.writeInt(0);
               }
               break;
            case "IPOther": {
               ProxiedPlayer player = this.bungee.getPlayer(in.readUTF());
               if (player != null) {
                  out.writeUTF("IPOther");
                  out.writeUTF(player.getName());
                  if (player.getSocketAddress() instanceof InetSocketAddress) {
                     InetSocketAddress address = (InetSocketAddress)player.getSocketAddress();
                     out.writeUTF(address.getHostString());
                     out.writeInt(address.getPort());
                  } else {
                     out.writeUTF("unix://" + ((DomainSocketAddress)player.getSocketAddress()).path());
                     out.writeInt(0);
                  }
               }
               break;
            }
            case "PlayerCount": {
               String target = in.readUTF();
               out.writeUTF("PlayerCount");
               if (target.equals("ALL")) {
                  out.writeUTF("ALL");
                  out.writeInt(this.bungee.getOnlineCount());
               } else {
                  ServerInfo server = this.bungee.getServerInfo(target);
                  if (server != null) {
                     out.writeUTF(server.getName());
                     out.writeInt(server.getPlayers().size());
                  }
               }
               break;
            }
            case "PlayerList": {
               String target = in.readUTF();
               out.writeUTF("PlayerList");
               if (target.equals("ALL")) {
                  out.writeUTF("ALL");
                  out.writeUTF(Util.csv(this.bungee.getPlayers()));
               } else {
                  ServerInfo server = this.bungee.getServerInfo(target);
                  if (server != null) {
                     out.writeUTF(server.getName());
                     out.writeUTF(Util.csv(server.getPlayers()));
                  }
               }
               break;
            }
            case "GetServers":
               out.writeUTF("GetServers");
               out.writeUTF(Util.csv(this.bungee.getServers().keySet()));
               break;
            case "Message": {
               String target = in.readUTF();
               String message = in.readUTF();
               if (target.equals("ALL")) {
                  for(ProxiedPlayer player : this.bungee.getPlayers()) {
                     player.sendMessage(message);
                  }
               } else {
                  ProxiedPlayer player = this.bungee.getPlayer(target);
                  if (player != null) {
                     player.sendMessage(message);
                  }
               }
               break;
            }
            case "MessageRaw": {
               String target = in.readUTF();
               BaseComponent[] message = this.con.getChatSerializer().parse(in.readUTF());
               if (target.equals("ALL")) {
                  for(ProxiedPlayer player : this.bungee.getPlayers()) {
                     player.sendMessage(message);
                  }
               } else {
                  ProxiedPlayer player = this.bungee.getPlayer(target);
                  if (player != null) {
                     player.sendMessage(message);
                  }
               }
               break;
            }
            case "GetServer":
               out.writeUTF("GetServer");
               out.writeUTF(this.server.getInfo().getName());
               break;
            case "UUID":
               out.writeUTF("UUID");
               out.writeUTF(this.con.getUUID());
               break;
            case "UUIDOther": {
               ProxiedPlayer player = this.bungee.getPlayer(in.readUTF());
               if (player != null) {
                  out.writeUTF("UUIDOther");
                  out.writeUTF(player.getName());
                  out.writeUTF(player.getUUID());
               }
               break;
            }
            case "ServerIP": {
               ServerInfo info = this.bungee.getServerInfo(in.readUTF());
               if (info != null && !info.getAddress().isUnresolved()) {
                  out.writeUTF("ServerIP");
                  out.writeUTF(info.getName());
                  out.writeUTF(info.getAddress().getAddress().getHostAddress());
                  out.writeShort(info.getAddress().getPort());
               }
               break;
            }
            case "KickPlayer": {
               ProxiedPlayer player = this.bungee.getPlayer(in.readUTF());
               if (player != null) {
                  String kickReason = in.readUTF();
                  player.disconnect(new TextComponent(kickReason));
               }
               break;
            }
            case "KickPlayerRaw": {
               ProxiedPlayer player = this.bungee.getPlayer(in.readUTF());
               if (player != null) {
                  BaseComponent[] kickReason = this.con.getChatSerializer().parse(in.readUTF());
                  player.disconnect(kickReason);
               }
            }
         }

         if (out != null) {
            byte[] b = out.toByteArray();
            if (b.length != 0) {
               this.server.sendData("BungeeCord", b);
            }
         }

         throw CancelSendSignal.INSTANCE;
      }
   }

   public void handle(Kick kick) throws Exception {
      ServerInfo def = this.con.updateAndGetNextServer(this.server.getInfo());
      if (Objects.equals(this.server.getInfo(), def)) {
         def = null;
      }

      ServerKickEvent event = (ServerKickEvent)this.bungee.getPluginManager().callEvent(new ServerKickEvent(this.con, this.server.getInfo(), new BaseComponent[]{kick.getMessage()}, def, ServerKickEvent.State.CONNECTED, ServerKickEvent.Cause.SERVER));
      if (Balancer.isEnabled() && Balancer.isFallback() && !Balancer.isServer(this.server) && !Balancer.isServerCommandBlacklisted(this.server.getInfo())) {
         event.setCancelled(true);
         event.setCancelServer(Balancer.getBestServer());
      }

      if (event.isCancelled() && event.getCancelServer() != null) {
         this.con.connectNow(event.getCancelServer(), ServerConnectEvent.Reason.KICK_REDIRECT);
      } else {
         this.con.disconnect(event.getKickReasonComponent());
      }

      this.server.setObsolete(true);
      throw CancelSendSignal.INSTANCE;
   }

   public void handle(SetCompression setCompression) throws Exception {
      this.server.getCh().setCompressionThreshold(setCompression.getThreshold());
   }

   public void handle(TabCompleteResponse tabCompleteResponse) throws Exception {
      List<String> commands = tabCompleteResponse.getCommands();
      if (commands == null) {
         commands = Lists.transform(tabCompleteResponse.getSuggestions().getList(), new Function<Suggestion, String>() {
            public String apply(Suggestion input) {
               return input.getText();
            }
         });
      } else {
         String last = this.con.getLastCommandTabbed();
         if (last != null) {
            String commandName = last.toLowerCase(Locale.ROOT);
            commands.addAll((Collection)this.bungee.getPluginManager().getCommands().stream().filter((entry) -> {
               String lowerCase = ((String)entry.getKey()).toLowerCase(Locale.ROOT);
               return lowerCase.startsWith(commandName) && ((Command)entry.getValue()).hasPermission(this.con) && !this.bungee.getDisabledCommands().contains(lowerCase);
            }).map((stringCommandEntry) -> "/" + (String)stringCommandEntry.getKey()).collect(Collectors.toList()));
            commands.sort((Comparator)null);
            this.con.setLastCommandTabbed((String)null);
         }
      }

      TabCompleteResponseEvent tabCompleteResponseEvent = new TabCompleteResponseEvent(this.server, this.con, new ArrayList(commands));
      if (!((TabCompleteResponseEvent)this.bungee.getPluginManager().callEvent(tabCompleteResponseEvent)).isCancelled()) {
         if (!commands.equals(tabCompleteResponseEvent.getSuggestions())) {
            if (tabCompleteResponse.getCommands() != null) {
               tabCompleteResponse.setCommands(tabCompleteResponseEvent.getSuggestions());
            } else {
               final StringRange range = tabCompleteResponse.getSuggestions().getRange();
               tabCompleteResponse.setSuggestions(new Suggestions(range, Lists.transform(tabCompleteResponseEvent.getSuggestions(), new Function<String, Suggestion>() {
                  public Suggestion apply(String input) {
                     return new Suggestion(range, input);
                  }
               })));
            }
         }

         this.con.unsafe().sendPacket(tabCompleteResponse);
      }

      throw CancelSendSignal.INSTANCE;
   }

   public void handle(BossBar bossBar) {
      switch (bossBar.getAction()) {
         case 0 -> this.con.getSentBossBars().add(bossBar.getUuid());
         case 1 -> this.con.getSentBossBars().remove(bossBar.getUuid());
      }

   }

   public void handle(Respawn respawn) {
      this.con.setDimension(respawn.getDimension());
   }

   public void handle(Commands commands) throws Exception {
      boolean modified = false;
      Map<String, Command> commandMap = new HashMap();

      for(Map.Entry<String, Command> commandEntry : this.bungee.getPluginManager().getCommands()) {
         if (!this.bungee.getDisabledCommands().contains(commandEntry.getKey()) && commands.getRoot().getChild((String)commandEntry.getKey()) == null && ((Command)commandEntry.getValue()).hasPermission(this.con)) {
            commandMap.put((String)commandEntry.getKey(), (Command)commandEntry.getValue());
         }
      }

      ProxyDefineCommandsEvent event = new ProxyDefineCommandsEvent(this.server, this.con, commandMap);
      this.bungee.getPluginManager().callEvent(event);

      for(Map.Entry<String, Command> command : event.getCommands().entrySet()) {
         boolean insertDummy = true;
         CommandNode child = commands.getRoot().getChild((String)command.getKey());
         if (child != null) {
            if (command.getValue() instanceof TabExecutor) {
               commands.getRoot().getChildren().remove(child);
            } else {
               insertDummy = false;
            }
         }

         if (insertDummy) {
            CommandNode dummy = ((LiteralArgumentBuilder)LiteralArgumentBuilder.literal((String)command.getKey()).executes(DUMMY_COMMAND)).then(RequiredArgumentBuilder.argument("args", StringArgumentType.greedyString()).suggests(Commands.SuggestionRegistry.ASK_SERVER).executes(DUMMY_COMMAND)).build();
            commands.getRoot().addChild(dummy);
            modified = true;
         }
      }

      if (modified) {
         this.con.unsafe().sendPacket(commands);
         throw CancelSendSignal.INSTANCE;
      }
   }

   public void handle(ServerData serverData) throws Exception {
      throw CancelSendSignal.INSTANCE;
   }

   public void handle(Login login) throws Exception {
      if (!FlameCord.getInstance().getFlameCordConfiguration().isChainedDownstreamProxySupportEnabled()) {
         Preconditions.checkState(!this.receivedLogin, "Not expecting login");
      }

      this.receivedLogin = true;
      ServerConnector.handleLogin(this.bungee, this.server.getCh(), this.con, this.server.getInfo(), (ForgeServerHandler)null, this.server, login);
      throw CancelSendSignal.INSTANCE;
   }

   public void handle(FinishConfiguration finishConfiguration) throws Exception {
      Runnable finish = () -> {
         this.con.unsafe().sendPacket(finishConfiguration);
         this.con.sendQueuedPackets();
      };
      if (this.con.getPendingConnection().getVersion() <= 765) {
         this.callConfigEvent(finish);
      } else {
         finish.run();
      }

      throw CancelSendSignal.INSTANCE;
   }

   public void handle(KnownPacks knownPacks) throws Exception {
      this.callConfigEvent(() -> this.con.unsafe().sendPacket(knownPacks));
      throw CancelSendSignal.INSTANCE;
   }

   public void handle(BundleDelimiter bundleDelimiter) throws Exception {
      this.con.toggleBundling();
   }

   public String toString() {
      String var10000 = this.con.getName();
      return "[" + var10000 + "] <-> DownstreamBridge <-> [" + this.server.getInfo().getName() + "]";
   }

   private <T> Callback<T> eventLoopCallback(Callback<T> callback) {
      return (result, error) -> this.server.getCh().scheduleIfNecessary(() -> {
            if (!this.server.getCh().isClosing() && !this.con.getCh().isClosing()) {
               if (this.server.getInfo().equals(this.con.getServer().getInfo())) {
                  callback.done(result, error);
               }
            }
         });
   }

   private void callConfigEvent(Runnable runnable) {
      PlayerConfigurationEvent event = new PlayerConfigurationEvent(this.con, this.server.isFirstLogin() ? PlayerConfigurationEvent.Reason.LOGIN : PlayerConfigurationEvent.Reason.RECONFIGURE, this.eventLoopCallback((result, error) -> runnable.run()));
      this.server.setFirstLogin(false);
      this.bungee.getPluginManager().callEvent(event);
   }

   @Generated
   public DownstreamBridge(ProxyServer bungee, UserConnection con, ServerConnection server) {
      this.bungee = bungee;
      this.con = con;
      this.server = server;
   }
}
