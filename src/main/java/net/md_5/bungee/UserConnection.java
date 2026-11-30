package net.md_5.bungee;

import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Multimap;
import dev._2lstudios.flamecord.FlameCord;
import dev._2lstudios.flamecord.forge.ModernForgeClientHandler;
import dev._2lstudios.flamecord.forge.ModernForgeServerConnector;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelOption;
import io.netty.util.internal.PlatformDependent;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Level;
import java.util.logging.Logger;
import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.ServerConnectRequest;
import net.md_5.bungee.api.ServerLink;
import net.md_5.bungee.api.SkinConfiguration;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.dialog.Dialog;
import net.md_5.bungee.api.event.PermissionCheckEvent;
import net.md_5.bungee.api.event.ServerConnectEvent;
import net.md_5.bungee.api.score.Scoreboard;
import net.md_5.bungee.chat.VersionedComponentSerializer;
import net.md_5.bungee.connection.InitialHandler;
import net.md_5.bungee.forge.ForgeClientHandler;
import net.md_5.bungee.forge.ForgeConstants;
import net.md_5.bungee.forge.ForgeServerHandler;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.netty.HandlerBoss;
import net.md_5.bungee.netty.PipelineUtils;
import net.md_5.bungee.protocol.ChatSerializer;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.MinecraftEncoder;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.packet.Chat;
import net.md_5.bungee.protocol.packet.ClearDialog;
import net.md_5.bungee.protocol.packet.ClientSettings;
import net.md_5.bungee.protocol.packet.Kick;
import net.md_5.bungee.protocol.packet.PlayerListHeaderFooter;
import net.md_5.bungee.protocol.packet.PluginMessage;
import net.md_5.bungee.protocol.packet.ServerLinks;
import net.md_5.bungee.protocol.packet.SetCompression;
import net.md_5.bungee.protocol.packet.ShowDialog;
import net.md_5.bungee.protocol.packet.ShowDialogDirect;
import net.md_5.bungee.protocol.packet.StoreCookie;
import net.md_5.bungee.protocol.packet.SystemChat;
import net.md_5.bungee.protocol.packet.Title;
import net.md_5.bungee.protocol.packet.Transfer;
import net.md_5.bungee.protocol.util.Either;
import net.md_5.bungee.tab.ServerUnique;
import net.md_5.bungee.tab.TabList;
import net.md_5.bungee.util.CaseInsensitiveSet;
import net.md_5.bungee.util.ChatComponentTransformer;
import net.md_5.bungee.util.QuietException;

public final class UserConnection implements ProxiedPlayer {
   private final @NonNull ProxyServer bungee;
   private final @NonNull ChannelWrapper ch;
   private final @NonNull String name;
   private final InitialHandler pendingConnection;
   private ServerConnection server;
   private Object dimension;
   private boolean dimensionChange = true;
   private final Collection<ServerInfo> pendingConnects = new HashSet();
   private int ping = 100;
   private ServerInfo reconnectServer;
   private TabList tabListHandler;
   private int gamemode;
   private int compressionThreshold = -1;
   private Queue<String> serverJoinQueue;
   private boolean bundling;
   private final Collection<String> groups = new CaseInsensitiveSet();
   private final Collection<String> permissions = new CaseInsensitiveSet();
   private final UUID sessionId = UUID.randomUUID();
   private int clientEntityId;
   private int serverEntityId;
   private ClientSettings settings;
   private final Scoreboard serverSentScoreboard = new Scoreboard();
   private final Collection<UUID> sentBossBars = new HashSet();
   private final Multimap<Integer, Integer> potions = HashMultimap.create();
   private String lastCommandTabbed;
   private String displayName;
   private VersionedComponentSerializer chatSerializer;
   private Locale locale;
   private ForgeClientHandler forgeClientHandler;
   private ForgeServerHandler forgeServerHandler;
   private final Queue<DefinedPacket> packetQueue = new ArrayDeque();
   private final Connection.Unsafe unsafe = new Connection.Unsafe() {
      public void sendPacket(DefinedPacket packet) {
         UserConnection.this.ch.write((Object)packet);
      }

      public void sendPacketQueued(DefinedPacket packet) {
         if (UserConnection.this.pendingConnection.getVersion() >= 764) {
            UserConnection.this.sendPacketQueued(packet);
         } else {
            this.sendPacket(packet);
         }

      }
   };
   private boolean needLogin = true;
   private boolean modernForge = false;

   public void toggleBundling() {
      this.bundling = !this.bundling;
   }

   public boolean init() {
      this.chatSerializer = ChatSerializer.forVersion(this.getPendingConnection().getVersion());
      this.displayName = this.name;
      this.tabListHandler = new ServerUnique(this);
      Collection<String> g = this.bungee.getConfigurationAdapter().getGroups(this.name);
      g.addAll(this.bungee.getConfigurationAdapter().getGroups(this.getUniqueId().toString()));

      for(String s : g) {
         this.addGroups(s);
      }

      if (ForgeConstants.FORGE_1_20_4_TOKEN.matcher(this.getPendingConnection().getExtraDataInHandshake()).find()) {
         this.forgeClientHandler = new ModernForgeClientHandler(this);
         this.forgeClientHandler.setFmlTokenInHandshake(true);
      } else if (!this.getPendingConnection().getExtraDataInHandshake().contains("\u0000FML2\u0000") && !this.getPendingConnection().getExtraDataInHandshake().contains("\u0000FML3\u0000")) {
         this.forgeClientHandler = new ForgeClientHandler(this);
         if (this.getPendingConnection().getExtraDataInHandshake().contains("\u0000FML\u0000")) {
            this.forgeClientHandler.setFmlTokenInHandshake(true);
         }
      } else {
         this.forgeClientHandler = new ModernForgeClientHandler(this);
         this.forgeClientHandler.setFmlTokenInHandshake(true);
         this.modernForge = true;
      }

      return BungeeCord.getInstance().addConnection(this);
   }

   public void sendPacket(PacketWrapper packet) {
      this.ch.write(packet);
   }

   public void sendPacketQueued(DefinedPacket packet) {
      this.ch.scheduleIfNecessary(() -> {
         if (!this.ch.isClosed()) {
            Protocol encodeProtocol = this.ch.getEncodeProtocol();
            if (!encodeProtocol.TO_CLIENT.hasPacket(packet.getClass(), this.getPendingConnection().getVersion())) {
               Preconditions.checkState(this.packetQueue.size() <= 4096, "too many queued packets");
               this.packetQueue.add(packet);
            } else {
               this.unsafe().sendPacket(packet);
            }

         }
      });
   }

   public void sendQueuedPackets() {
      this.ch.scheduleIfNecessary(() -> {
         if (!this.ch.isClosed()) {
            DefinedPacket packet;
            while((packet = (DefinedPacket)this.packetQueue.poll()) != null) {
               this.unsafe().sendPacket(packet);
            }

         }
      });
   }

   /** @deprecated */
   @Deprecated
   public boolean isActive() {
      return !this.ch.isClosed();
   }

   public void setDisplayName(String name) {
      Preconditions.checkNotNull(name, "displayName");
      this.displayName = name;
   }

   public void connect(ServerInfo target) {
      this.connect(target, (Callback)null, ServerConnectEvent.Reason.PLUGIN);
   }

   public void connect(ServerInfo target, ServerConnectEvent.Reason reason) {
      this.connect(target, (Callback)null, false, reason);
   }

   public void connect(ServerInfo target, Callback<Boolean> callback) {
      this.connect(target, callback, false, ServerConnectEvent.Reason.PLUGIN);
   }

   public void connect(ServerInfo target, Callback<Boolean> callback, ServerConnectEvent.Reason reason) {
      this.connect(target, callback, false, reason);
   }

   /** @deprecated */
   @Deprecated
   public void connectNow(ServerInfo target) {
      this.connectNow(target, ServerConnectEvent.Reason.UNKNOWN);
   }

   public void connectNow(ServerInfo target, ServerConnectEvent.Reason reason) {
      this.dimensionChange = true;
      this.connect(target, reason);
   }

   public ServerInfo updateAndGetNextServer(ServerInfo currentTarget) {
      if (this.serverJoinQueue == null) {
         this.serverJoinQueue = new LinkedList(this.getPendingConnection().getListener().getServerPriority());
      }

      ServerInfo next = null;

      while(!this.serverJoinQueue.isEmpty()) {
         ServerInfo candidate = ProxyServer.getInstance().getServerInfo((String)this.serverJoinQueue.remove());
         if (!Objects.equals(currentTarget, candidate)) {
            next = candidate;
            break;
         }
      }

      return next;
   }

   public void connect(ServerInfo info, Callback<Boolean> callback, boolean retry) {
      this.connect(info, callback, retry, ServerConnectEvent.Reason.PLUGIN);
   }

   public void connect(ServerInfo info, Callback<Boolean> callback, boolean retry, ServerConnectEvent.Reason reason) {
      this.connect(info, callback, retry, reason, this.bungee.getConfig().getServerConnectTimeout());
   }

   public void connect(ServerInfo info, Callback<Boolean> callback, boolean retry, int timeout) {
      this.connect(info, callback, retry, ServerConnectEvent.Reason.PLUGIN, timeout);
   }

   public void connect(ServerInfo info, Callback<Boolean> callback, boolean retry, ServerConnectEvent.Reason reason, int timeout) {
      this.connect(info, callback, retry, reason, timeout, true);
   }

   public void connect(ServerInfo info, final Callback<Boolean> callback, boolean retry, ServerConnectEvent.Reason reason, int timeout, boolean sendFeedback) {
      Preconditions.checkNotNull(info, "info");
      if (this.isActive()) {
         ServerConnectRequest.Builder builder = ServerConnectRequest.builder().retry(retry).reason(reason).target(info).sendFeedback(sendFeedback);
         builder.connectTimeout(timeout);
         if (callback != null) {
            builder.callback(new Callback<ServerConnectRequest.Result>() {
               public void done(ServerConnectRequest.Result result, Throwable error) {
                  callback.done(result == ServerConnectRequest.Result.SUCCESS ? Boolean.TRUE : Boolean.FALSE, error);
               }
            });
         }

         this.connect(builder.build());
      }
   }

   public void connect(ServerConnectRequest request) {
      Preconditions.checkNotNull(request, "request");
      this.ch.scheduleIfNecessary(() -> this.connect0(request));
   }

   private void connect0(final ServerConnectRequest request) {
      final Callback<ServerConnectRequest.Result> callback = request.getCallback();
      ServerConnectEvent event = new ServerConnectEvent(this, request.getTarget(), request.getReason(), request);
      if (((ServerConnectEvent)this.bungee.getPluginManager().callEvent(event)).isCancelled()) {
         if (callback != null) {
            callback.done(ServerConnectRequest.Result.EVENT_CANCEL, (Throwable)null);
         }

         if (this.getServer() == null && !this.ch.isClosing()) {
            throw new QuietException("A plugin cancelled ServerConnectEvent with no server or disconnect.");
         }
      } else {
         final BungeeServerInfo target = (BungeeServerInfo)event.getTarget();
         if (this.getServer() != null && Objects.equals(this.getServer().getInfo(), target)) {
            if (callback != null) {
               callback.done(ServerConnectRequest.Result.ALREADY_CONNECTED, (Throwable)null);
            }

            if (request.isSendFeedback()) {
               this.sendMessage(this.bungee.getTranslation("already_connected"));
            }

         } else if (this.pendingConnects.contains(target)) {
            if (callback != null) {
               callback.done(ServerConnectRequest.Result.ALREADY_CONNECTING, (Throwable)null);
            }

            if (request.isSendFeedback()) {
               this.sendMessage(this.bungee.getTranslation("already_connecting"));
            }

         } else {
            this.pendingConnects.add(target);
            ChannelFutureListener listener = new ChannelFutureListener() {
               public void operationComplete(ChannelFuture future) throws Exception {
                  if (callback != null) {
                     callback.done(future.isSuccess() ? ServerConnectRequest.Result.SUCCESS : ServerConnectRequest.Result.FAIL, future.cause());
                  }

                  if (!future.isSuccess()) {
                     future.channel().close();
                     UserConnection.this.pendingConnects.remove(target);
                     InetSocketAddress targetAddress = target.getAddress();
                     InetAddress targetInetAddress = targetAddress.getAddress();
                     String var10000 = targetAddress.getHostName();
                     InetSocketAddress updated = (InetSocketAddress)Util.getAddr(var10000 + ":" + targetAddress.getPort());
                     InetAddress updatedAddress = updated.getAddress();
                     if (updatedAddress != null && targetInetAddress != null && !updatedAddress.getHostAddress().equals(targetInetAddress.getHostAddress())) {
                        ServerInfo updatedInfo = ProxyServer.getInstance().constructServerInfo(target.getName(), updated, target.getMotd(), target.isRestricted());
                        ProxyServer.getInstance().getConfig().addServer(updatedInfo);
                        UserConnection.this.connect(updatedInfo, (Callback)null, false, ServerConnectEvent.Reason.UNKNOWN);
                     } else {
                        Logger var8 = UserConnection.this.bungee.getLogger();
                        Level var10001 = Level.WARNING;
                        String var10002 = UserConnection.this.getName() != null ? UserConnection.this.getName() : "unknown";
                        var8.log(var10001, "[FlameCord] Backend connection failed for player: " + var10002);
                        UserConnection.this.bungee.getLogger().log(Level.WARNING, "[FlameCord] Target server: " + target.getName());
                        var8 = UserConnection.this.bungee.getLogger();
                        var10001 = Level.WARNING;
                        var10002 = targetAddress.getHostString();
                        var8.log(var10001, "[FlameCord] Configured address: " + var10002 + ":" + targetAddress.getPort());
                        var8 = UserConnection.this.bungee.getLogger();
                        var10001 = Level.WARNING;
                        var10002 = updated.getHostString();
                        var8.log(var10001, "[FlameCord] Re-resolved address: " + var10002 + ":" + updated.getPort());
                        var8 = UserConnection.this.bungee.getLogger();
                        var10001 = Level.WARNING;
                        var10002 = future.cause().getClass().getName();
                        var8.log(var10001, "[FlameCord] Exception: " + var10002 + " - " + (future.cause().getMessage() != null ? future.cause().getMessage() : "no message"));
                        UserConnection.this.bungee.getLogger().log(Level.WARNING, "[FlameCord] Operator guidance: Verify the backend server is online and reachable. If the target should be healthy, review ViaVersion or other protocol/manipulating plugins that may intercept the connection.");
                        ServerInfo def = UserConnection.this.updateAndGetNextServer(target);
                        if (!request.isRetry() || def == null || UserConnection.this.getServer() != null && def == UserConnection.this.getServer().getInfo()) {
                           if (!UserConnection.this.dimensionChange && !UserConnection.this.isDuringModernHandshake()) {
                              UserConnection.this.sendMessage(UserConnection.this.bungee.getTranslation("fallback_kick", future.cause().getClass().getName()));
                           } else {
                              UserConnection.this.disconnect(UserConnection.this.bungee.getTranslation("fallback_kick", future.cause().getClass().getName()));
                           }
                        } else {
                           UserConnection.this.sendMessage(UserConnection.this.bungee.getTranslation("fallback_lobby"));
                           UserConnection.this.connect(def, (Callback)null, true, ServerConnectEvent.Reason.LOBBY_FALLBACK);
                        }
                     }
                  } else if (UserConnection.this.isModernForge()) {
                     ((HandlerBoss)future.channel().pipeline().get(HandlerBoss.class)).setHandler(new ModernForgeServerConnector(UserConnection.this.bungee, UserConnection.this, target));
                  } else {
                     ((HandlerBoss)future.channel().pipeline().get(HandlerBoss.class)).setHandler(new ServerConnector(UserConnection.this.bungee, UserConnection.this, target));
                  }

               }
            };
            io.netty.bootstrap.Bootstrap b = ((io.netty.bootstrap.Bootstrap)((io.netty.bootstrap.Bootstrap)((io.netty.bootstrap.Bootstrap)((io.netty.bootstrap.Bootstrap)(new io.netty.bootstrap.Bootstrap()).channelFactory(PipelineUtils.getChannelFactory(target.getAddress()))).group(this.ch.getHandle().eventLoop())).handler(this.bungee.unsafe().getBackendChannelInitializer().getChannelInitializer())).option(ChannelOption.CONNECT_TIMEOUT_MILLIS, request.getConnectTimeout())).remoteAddress(target.getAddress());
            ListenerInfo listenerInfo = this.getPendingConnection().getListener();
            if (listenerInfo.isSetLocalAddress() && !PlatformDependent.isWindows() && listenerInfo.getSocketAddress() instanceof InetSocketAddress) {
               b.localAddress(listenerInfo.getHost().getHostString(), 0);
            }

            b.connect().addListener(listener);
         }
      }
   }

   private String connectionFailMessage(Throwable cause) {
      if (FlameCord.getInstance().getFlameCordConfiguration().isLoggerDetailedConnection()) {
         Logger var10000 = this.bungee.getLogger();
         String var10002 = this.name;
         var10000.log(Level.WARNING, "Error occurred processing connection for " + var10002 + " " + Util.exception(cause, false));
         return this.groups.contains("admin") ? cause.getMessage() : cause.getClass().getName();
      } else {
         return cause.getClass().getName();
      }
   }

   public void disconnect(String reason) {
      this.disconnect(TextComponent.fromLegacy(reason));
   }

   public void disconnect(BaseComponent... reason) {
      this.disconnect(TextComponent.fromArray(reason));
   }

   public void disconnect(BaseComponent reason) {
      this.disconnect0(reason);
   }

   public void disconnect0(BaseComponent reason) {
      if (!this.ch.isClosing()) {
         this.bungee.getLogger().log(Level.INFO, "[{0}] disconnected with: {1}", new Object[]{this.getName(), BaseComponent.toLegacyText(reason)});
         this.ch.close(new Kick(reason));
         if (this.server != null) {
            this.server.disconnect("Quitting");
         }
      }

   }

   public void chat(String message) {
      Preconditions.checkState(this.server != null, "Not connected to server");
      if (this.getPendingConnection().getVersion() >= 759) {
         throw new UnsupportedOperationException("Cannot spoof chat on this client version!");
      } else {
         this.server.getCh().write((Object)(new Chat(message)));
      }
   }

   public void sendMessage(String message) {
      if (message != null && !message.equals("")) {
         this.sendMessage(TextComponent.fromLegacy(message));
      }

   }

   public void sendMessages(String... messages) {
      for(String message : messages) {
         this.sendMessage(message);
      }

   }

   public void sendMessage(BaseComponent... message) {
      this.sendMessage(ChatMessageType.SYSTEM, message);
   }

   public void sendMessage(BaseComponent message) {
      this.sendMessage(ChatMessageType.SYSTEM, message);
   }

   public void sendMessage(ChatMessageType position, BaseComponent... message) {
      this.sendMessage(position, (UUID)null, TextComponent.fromArray(message));
   }

   public void sendMessage(ChatMessageType position, BaseComponent message) {
      this.sendMessage(position, (UUID)null, message);
   }

   public void sendMessage(UUID sender, BaseComponent... message) {
      this.sendMessage(ChatMessageType.CHAT, sender, TextComponent.fromArray(message));
   }

   public void sendMessage(UUID sender, BaseComponent message) {
      this.sendMessage(ChatMessageType.CHAT, sender, message);
   }

   private void sendMessage(ChatMessageType position, UUID sender, BaseComponent message) {
      BaseComponent var5 = ChatComponentTransformer.getInstance().transform(this, true, message);
      if (position == ChatMessageType.ACTION_BAR && this.getPendingConnection().getVersion() < 755 && this.getPendingConnection().getVersion() >= 47) {
         if (this.getPendingConnection().getVersion() > 210) {
            Title title = new Title();
            title.setAction(Title.Action.ACTIONBAR);
            title.setText((BaseComponent)var5);
            this.sendPacketQueued(title);
            return;
         }

         var5 = new TextComponent(BaseComponent.toLegacyText((BaseComponent)var5));
      }

      if (this.getPendingConnection().getVersion() >= 759) {
         if (position == ChatMessageType.CHAT) {
            position = ChatMessageType.SYSTEM;
         }

         this.sendPacketQueued(new SystemChat((BaseComponent)var5, position.ordinal()));
      } else {
         this.sendPacketQueued(new Chat(this.chatSerializer.toString((BaseComponent)var5), (byte)position.ordinal(), sender));
      }

   }

   public void sendData(String channel, byte[] data) {
      this.sendPacketQueued(new PluginMessage(channel, data, this.forgeClientHandler.isForgeUser()));
   }

   public InetSocketAddress getAddress() {
      return (InetSocketAddress)this.getSocketAddress();
   }

   public SocketAddress getSocketAddress() {
      return this.ch.getRemoteAddress();
   }

   public Collection<String> getGroups() {
      return Collections.unmodifiableCollection(this.groups);
   }

   public void addGroups(String... groups) {
      for(String group : groups) {
         this.groups.add(group);

         for(String permission : this.bungee.getConfigurationAdapter().getPermissions(group)) {
            this.setPermission(permission, true);
         }
      }

   }

   public void removeGroups(String... groups) {
      for(String group : groups) {
         this.groups.remove(group);

         for(String permission : this.bungee.getConfigurationAdapter().getPermissions(group)) {
            this.setPermission(permission, false);
         }
      }

   }

   public boolean hasPermission(String permission) {
      return ((PermissionCheckEvent)this.bungee.getPluginManager().callEvent(new PermissionCheckEvent(this, permission, this.permissions.contains(permission)))).hasPermission();
   }

   public void setPermission(String permission, boolean value) {
      if (value) {
         this.permissions.add(permission);
      } else {
         this.permissions.remove(permission);
      }

   }

   public Collection<String> getPermissions() {
      return Collections.unmodifiableCollection(this.permissions);
   }

   public String toString() {
      return this.name;
   }

   public Connection.Unsafe unsafe() {
      return this.unsafe;
   }

   public String getUUID() {
      return this.getPendingConnection().getUUID();
   }

   public UUID getUniqueId() {
      return this.getPendingConnection().getUniqueId();
   }

   public UUID getRewriteId() {
      return this.getPendingConnection().getRewriteId();
   }

   public void setSettings(ClientSettings settings) {
      this.settings = settings;
      this.locale = null;
   }

   public Locale getLocale() {
      return this.locale == null && this.settings != null ? (this.locale = Locale.forLanguageTag(this.settings.getLocale().replace('_', '-'))) : this.locale;
   }

   public byte getViewDistance() {
      return this.settings != null ? this.settings.getViewDistance() : 10;
   }

   public ProxiedPlayer.ChatMode getChatMode() {
      if (this.settings == null) {
         return ProxiedPlayer.ChatMode.SHOWN;
      } else {
         switch (this.settings.getChatFlags()) {
            case 0:
            default:
               return ProxiedPlayer.ChatMode.SHOWN;
            case 1:
               return ProxiedPlayer.ChatMode.COMMANDS_ONLY;
            case 2:
               return ProxiedPlayer.ChatMode.HIDDEN;
         }
      }
   }

   public boolean hasChatColors() {
      return this.settings == null || this.settings.isChatColours();
   }

   public SkinConfiguration getSkinParts() {
      return (SkinConfiguration)(this.settings != null ? new PlayerSkinConfiguration(this.settings.getSkinParts()) : PlayerSkinConfiguration.SKIN_SHOW_ALL);
   }

   public ProxiedPlayer.MainHand getMainHand() {
      return this.settings != null && this.settings.getMainHand() != 1 ? ProxiedPlayer.MainHand.LEFT : ProxiedPlayer.MainHand.RIGHT;
   }

   public boolean isForgeUser() {
      return this.forgeClientHandler.isForgeUser();
   }

   public Map<String, String> getModList() {
      return this.forgeClientHandler.getClientModList() == null ? ImmutableMap.of() : ImmutableMap.copyOf(this.forgeClientHandler.getClientModList());
   }

   public void setTabHeader(BaseComponent header, BaseComponent footer) {
      if (!ProtocolConstants.isBeforeOrEq(this.pendingConnection.getVersion(), 5)) {
         header = ChatComponentTransformer.getInstance().transform(this, true, header);
         footer = ChatComponentTransformer.getInstance().transform(this, true, footer);
         this.sendPacketQueued(new PlayerListHeaderFooter(header, footer));
      }
   }

   public void setTabHeader(BaseComponent[] header, BaseComponent[] footer) {
      this.setTabHeader(TextComponent.fromArray(header), TextComponent.fromArray(footer));
   }

   public void resetTabHeader() {
      this.setTabHeader((BaseComponent)((BaseComponent)null), (BaseComponent)null);
   }

   public void sendTitle(net.md_5.bungee.api.Title title) {
      title.send(this);
   }

   public String getExtraDataInHandshake() {
      return this.getPendingConnection().getExtraDataInHandshake();
   }

   public String getClientBrand() {
      return this.getPendingConnection().getClientBrand();
   }

   public void setCompressionThreshold(int compressionThreshold) {
      if (!ProtocolConstants.isBeforeOrEq(this.pendingConnection.getVersion(), 5)) {
         if (!this.ch.isClosing() && this.compressionThreshold == -1 && compressionThreshold >= 0) {
            this.compressionThreshold = compressionThreshold;
            this.unsafe.sendPacket(new SetCompression(compressionThreshold));
            this.ch.setCompressionThreshold(compressionThreshold);
         }

      }
   }

   public boolean isConnected() {
      return !this.ch.isClosed();
   }

   public Scoreboard getScoreboard() {
      return this.serverSentScoreboard;
   }

   public CompletableFuture<byte[]> retrieveCookie(String cookie) {
      return this.pendingConnection.retrieveCookie(cookie);
   }

   public void storeCookie(String cookie, byte[] data) {
      Preconditions.checkState(this.getPendingConnection().getVersion() >= 766, "Cookies are only supported in 1.20.5 and above");
      this.unsafe().sendPacket(new StoreCookie(cookie, data));
   }

   public void transfer(String host, int port) {
      Preconditions.checkState(this.getPendingConnection().getVersion() >= 766, "Transfers are only supported in 1.20.5 and above");
      this.unsafe().sendPacket(new Transfer(host, port));
   }

   public void clearDialog() {
      Preconditions.checkState(this.getPendingConnection().getVersion() >= 771, "Dialogs are only supported in 1.21.6 and above");
      this.unsafe().sendPacket(new ClearDialog());
   }

   public void showDialog(Dialog dialog) {
      Preconditions.checkState(this.getPendingConnection().getVersion() >= 771, "Dialogs are only supported in 1.21.6 and above");
      if (this.ch.getEncodeProtocol() == Protocol.CONFIGURATION) {
         this.unsafe.sendPacket(new ShowDialogDirect(dialog));
      } else {
         this.unsafe.sendPacket(new ShowDialog(Either.right(dialog)));
      }
   }

   public void sendServerLinks(List<ServerLink> serverLinks) {
      Preconditions.checkState(this.getPendingConnection().getVersion() >= 767, "Server links are only supported in 1.21 and above");
      ServerLinks.Link[] links = (ServerLinks.Link[])serverLinks.stream().map((link) -> new ServerLinks.Link(link.getType() != null ? Either.left(link.getType().ordinal()) : Either.right(link.getLabel()), link.getUrl())).toArray((x$0) -> new ServerLinks.Link[x$0]);
      this.unsafe.sendPacket(new ServerLinks(links));
   }

   public boolean isDuringModernHandshake() {
      return this.modernForge && ((MinecraftEncoder)this.getCh().getHandle().pipeline().get(MinecraftEncoder.class)).getProtocol() == Protocol.LOGIN;
   }

   @Generated
   public UserConnection(@NonNull ProxyServer bungee, @NonNull ChannelWrapper ch, @NonNull String name, InitialHandler pendingConnection) {
      if (bungee == null) {
         throw new NullPointerException("bungee is marked non-null but is null");
      } else if (ch == null) {
         throw new NullPointerException("ch is marked non-null but is null");
      } else if (name == null) {
         throw new NullPointerException("name is marked non-null but is null");
      } else {
         this.bungee = bungee;
         this.ch = ch;
         this.name = name;
         this.pendingConnection = pendingConnection;
      }
   }

   @Generated
   public @NonNull ChannelWrapper getCh() {
      return this.ch;
   }

   @Generated
   public @NonNull String getName() {
      return this.name;
   }

   @Generated
   public InitialHandler getPendingConnection() {
      return this.pendingConnection;
   }

   @Generated
   public ServerConnection getServer() {
      return this.server;
   }

   @Generated
   public void setServer(ServerConnection server) {
      this.server = server;
   }

   @Generated
   public Object getDimension() {
      return this.dimension;
   }

   @Generated
   public void setDimension(Object dimension) {
      this.dimension = dimension;
   }

   @Generated
   public boolean isDimensionChange() {
      return this.dimensionChange;
   }

   @Generated
   public void setDimensionChange(boolean dimensionChange) {
      this.dimensionChange = dimensionChange;
   }

   @Generated
   public Collection<ServerInfo> getPendingConnects() {
      return this.pendingConnects;
   }

   @Generated
   public int getPing() {
      return this.ping;
   }

   @Generated
   public void setPing(int ping) {
      this.ping = ping;
   }

   @Generated
   public ServerInfo getReconnectServer() {
      return this.reconnectServer;
   }

   @Generated
   public void setReconnectServer(ServerInfo reconnectServer) {
      this.reconnectServer = reconnectServer;
   }

   @Generated
   public TabList getTabListHandler() {
      return this.tabListHandler;
   }

   @Generated
   public int getGamemode() {
      return this.gamemode;
   }

   @Generated
   public void setGamemode(int gamemode) {
      this.gamemode = gamemode;
   }

   @Generated
   public int getCompressionThreshold() {
      return this.compressionThreshold;
   }

   @Generated
   public void setServerJoinQueue(Queue<String> serverJoinQueue) {
      this.serverJoinQueue = serverJoinQueue;
   }

   @Generated
   public boolean isBundling() {
      return this.bundling;
   }

   @Generated
   public void setBundling(boolean bundling) {
      this.bundling = bundling;
   }

   @Generated
   public UUID getSessionId() {
      return this.sessionId;
   }

   @Generated
   public int getClientEntityId() {
      return this.clientEntityId;
   }

   @Generated
   public void setClientEntityId(int clientEntityId) {
      this.clientEntityId = clientEntityId;
   }

   @Generated
   public int getServerEntityId() {
      return this.serverEntityId;
   }

   @Generated
   public void setServerEntityId(int serverEntityId) {
      this.serverEntityId = serverEntityId;
   }

   @Generated
   public ClientSettings getSettings() {
      return this.settings;
   }

   @Generated
   public Scoreboard getServerSentScoreboard() {
      return this.serverSentScoreboard;
   }

   @Generated
   public Collection<UUID> getSentBossBars() {
      return this.sentBossBars;
   }

   @Generated
   public Multimap<Integer, Integer> getPotions() {
      return this.potions;
   }

   @Generated
   public String getLastCommandTabbed() {
      return this.lastCommandTabbed;
   }

   @Generated
   public void setLastCommandTabbed(String lastCommandTabbed) {
      this.lastCommandTabbed = lastCommandTabbed;
   }

   @Generated
   public String getDisplayName() {
      return this.displayName;
   }

   @Generated
   public VersionedComponentSerializer getChatSerializer() {
      return this.chatSerializer;
   }

   @Generated
   public ForgeClientHandler getForgeClientHandler() {
      return this.forgeClientHandler;
   }

   @Generated
   public void setForgeClientHandler(ForgeClientHandler forgeClientHandler) {
      this.forgeClientHandler = forgeClientHandler;
   }

   @Generated
   public ForgeServerHandler getForgeServerHandler() {
      return this.forgeServerHandler;
   }

   @Generated
   public void setForgeServerHandler(ForgeServerHandler forgeServerHandler) {
      this.forgeServerHandler = forgeServerHandler;
   }

   @Generated
   public boolean isNeedLogin() {
      return this.needLogin;
   }

   @Generated
   public void setNeedLogin(boolean needLogin) {
      this.needLogin = needLogin;
   }

   @Generated
   public boolean isModernForge() {
      return this.modernForge;
   }

   @Generated
   public void setModernForge(boolean modernForge) {
      this.modernForge = modernForge;
   }
}
