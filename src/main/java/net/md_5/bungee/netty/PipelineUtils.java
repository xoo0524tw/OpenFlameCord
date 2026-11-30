package net.md_5.bungee.netty;

import com.google.common.base.Preconditions;
import dev._2lstudios.flamecord.FlameCord;
import io.github.waterfallmc.waterfall.event.ConnectionInitEvent;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelFactory;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.MultiThreadIoEventLoopGroup;
import io.netty.channel.ServerChannel;
import io.netty.channel.WriteBufferWaterMark;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollDatagramChannel;
import io.netty.channel.epoll.EpollDomainSocketChannel;
import io.netty.channel.epoll.EpollIoHandler;
import io.netty.channel.epoll.EpollServerDomainSocketChannel;
import io.netty.channel.epoll.EpollServerSocketChannel;
import io.netty.channel.epoll.EpollSocketChannel;
import io.netty.channel.nio.NioIoHandler;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.channel.socket.SocketProtocolFamily;
import io.netty.channel.socket.nio.NioDatagramChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.channel.unix.DomainSocketAddress;
import io.netty.channel.uring.IoUring;
import io.netty.channel.uring.IoUringDatagramChannel;
import io.netty.channel.uring.IoUringIoHandler;
import io.netty.channel.uring.IoUringServerSocketChannel;
import io.netty.channel.uring.IoUringSocketChannel;
import io.netty.handler.codec.haproxy.HAProxyMessageDecoder;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import io.netty.util.AttributeKey;
import io.netty.util.internal.PlatformDependent;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.spi.SelectorProvider;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import lombok.Generated;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.config.ListenerInfo;
import net.md_5.bungee.api.event.ClientConnectEvent;
import net.md_5.bungee.connection.InitialHandler;
import net.md_5.bungee.protocol.KickStringWriter;
import net.md_5.bungee.protocol.LegacyDecoder;
import net.md_5.bungee.protocol.MinecraftDecoder;
import net.md_5.bungee.protocol.MinecraftEncoder;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.Varint21FrameDecoder;
import net.md_5.bungee.protocol.channel.BungeeChannelInitializer;
import net.md_5.bungee.protocol.channel.ChannelAcceptor;
import net.md_5.bungee.util.PacketLimiter;

public class PipelineUtils {
   public static final AttributeKey<ListenerInfo> LISTENER = AttributeKey.valueOf("ListerInfo");
   public static final AttributeKey<Boolean> TO_SERVER = AttributeKey.newInstance("FlameCordToServer");
   private static final ChannelAcceptor BASE = new Base(false);
   public static final ChannelAcceptor BASE_SERVERSIDE = new Base(true);
   private static final KickStringWriter legacyKicker = new KickStringWriter();
   public static final String TIMEOUT_HANDLER = "timeout";
   public static final String WRITE_TIMEOUT_HANDLER = "write-timeout";
   public static final String PACKET_DECODER = "packet-decoder";
   public static final String PACKET_ENCODER = "packet-encoder";
   public static final String BOSS_HANDLER = "inbound-boss";
   public static final String ENCRYPT_HANDLER = "encrypt";
   public static final String DECRYPT_HANDLER = "decrypt";
   public static final String FRAME_DECODER = "frame-decoder";
   public static final String FRAME_PREPENDER_AND_COMPRESS = "frame-prepender-compress";
   public static final String LEGACY_DECODER = "legacy-decoder";
   public static final String LEGACY_KICKER = "legacy-kick";
   private static boolean epoll;
   private static boolean io_uring;
   private static final ChannelFactory<? extends ServerChannel> serverChannelFactory;
   private static final ChannelFactory<? extends ServerChannel> serverChannelDomainFactory;
   private static final ChannelFactory<? extends Channel> channelFactory;
   private static final ChannelFactory<? extends Channel> channelDomainFactory;
   private static final int LOW_MARK;
   private static final int HIGH_MARK;
   private static final WriteBufferWaterMark MARK;

   private static void setChannelInitializerHolders() {
      ProxyServer.getInstance().unsafe().setFrontendChannelInitializer(BungeeChannelInitializer.create((ch) -> {
         SocketAddress remoteAddress = ch.remoteAddress() == null ? ch.parent().localAddress() : ch.remoteAddress();
         if (BungeeCord.getInstance().getConnectionThrottle() != null && BungeeCord.getInstance().getConnectionThrottle().throttle(remoteAddress)) {
            return false;
         } else {
            ListenerInfo listener = (ListenerInfo)ch.attr(LISTENER).get();
            if (!listener.isProxyProtocol()) {
               FlameCord flameCord = FlameCord.getInstance();
               String firewallReason = flameCord.getAddressDataManager().getAddressData(remoteAddress).getFirewallReason();
               if (firewallReason != null) {
                  if (flameCord.getFlameCordConfiguration().isAntibotFirewallLog()) {
                     flameCord.getLoggerWrapper().log(Level.INFO, "[{0}] is firewalled from the server. ({1})", remoteAddress, firewallReason);
                  }

                  ch.close();
                  return false;
               }
            }

            if (((ClientConnectEvent)BungeeCord.getInstance().getPluginManager().callEvent(new ClientConnectEvent(remoteAddress, listener))).isCancelled()) {
               return false;
            } else {
               ConnectionInitEvent connectionInitEvent = new ConnectionInitEvent(ch.remoteAddress(), listener, (result, throwable) -> {
                  if (result.isCancelled()) {
                     ch.close();
                  } else {
                     try {
                        BASE.accept(ch);
                     } catch (Exception e) {
                        e.printStackTrace();
                        ch.close();
                        return;
                     }

                     ch.pipeline().addBefore("frame-decoder", "legacy-decoder", new LegacyDecoder());
                     ch.pipeline().addAfter("frame-decoder", "packet-decoder", new MinecraftDecoder(Protocol.HANDSHAKE, true, ProxyServer.getInstance().getProtocolVersion()));
                     ch.pipeline().addAfter("frame-prepender-compress", "packet-encoder", new MinecraftEncoder(Protocol.HANDSHAKE, true, ProxyServer.getInstance().getProtocolVersion()));
                     ch.pipeline().addBefore("frame-prepender-compress", "legacy-kick", legacyKicker);
                     HandlerBoss handlerBoss = (HandlerBoss)ch.pipeline().get(HandlerBoss.class);
                     handlerBoss.setHandler(new InitialHandler(BungeeCord.getInstance(), listener));
                     int packetLimit = BungeeCord.getInstance().getConfig().getMaxPacketsPerSecond();
                     int packetDataLimit = BungeeCord.getInstance().getConfig().getMaxPacketDataPerSecond();
                     if (packetLimit > 0 || packetDataLimit > 0) {
                        handlerBoss.setLimiter(new PacketLimiter(packetLimit, packetDataLimit));
                     }

                     if (listener.isProxyProtocol()) {
                        ch.pipeline().addFirst(new ChannelHandler[]{new HAProxyMessageDecoder()});
                     }

                  }
               });
               BungeeCord.getInstance().getPluginManager().callEvent(connectionInitEvent);
               return true;
            }
         }
      }));
      ProxyServer.getInstance().unsafe().setBackendChannelInitializer(BungeeChannelInitializer.create((ch) -> {
         BASE_SERVERSIDE.accept(ch);
         ch.pipeline().addAfter("frame-decoder", "packet-decoder", new MinecraftDecoder(Protocol.HANDSHAKE, false, ProxyServer.getInstance().getProtocolVersion()));
         ch.pipeline().addAfter("frame-prepender-compress", "packet-encoder", new MinecraftEncoder(Protocol.HANDSHAKE, false, ProxyServer.getInstance().getProtocolVersion()));
         return true;
      }));
      ProxyServer.getInstance().unsafe().setServerInfoChannelInitializer(BungeeChannelInitializer.create(BASE_SERVERSIDE));
   }

   public static EventLoopGroup newEventLoopGroup(int threads, ThreadFactory factory) {
      return new MultiThreadIoEventLoopGroup(threads, factory, io_uring ? IoUringIoHandler.newFactory() : (epoll ? EpollIoHandler.newFactory() : NioIoHandler.newFactory()));
   }

   public static Class<? extends ServerChannel> getServerChannel(SocketAddress address) {
      if (address instanceof DomainSocketAddress) {
         Preconditions.checkState(epoll, "Epoll required to have UNIX sockets");
         return EpollServerDomainSocketChannel.class;
      } else {
         return io_uring ? IoUringServerSocketChannel.class : (epoll ? EpollServerSocketChannel.class : NioServerSocketChannel.class);
      }
   }

   public static Class<? extends Channel> getChannel(SocketAddress address) {
      if (address instanceof DomainSocketAddress) {
         Preconditions.checkState(epoll, "Epoll required to have UNIX sockets");
         return EpollDomainSocketChannel.class;
      } else {
         return io_uring ? IoUringSocketChannel.class : (epoll ? EpollSocketChannel.class : NioSocketChannel.class);
      }
   }

   public static ChannelFactory<? extends ServerChannel> getServerChannelFactory(SocketAddress address) {
      return createServerChannelFactory(io_uring, epoll, address);
   }

   public static ChannelFactory<? extends Channel> getChannelFactory(SocketAddress address) {
      return createChannelFactory(io_uring, epoll, address);
   }

   static ChannelFactory<? extends ServerChannel> createServerChannelFactory(boolean io_uring, boolean epoll, SocketAddress address) {
      if (address instanceof DomainSocketAddress) {
         ChannelFactory<? extends ServerChannel> factory = serverChannelDomainFactory;
         Preconditions.checkState(factory != null, "Epoll required to have UNIX sockets");
         return factory;
      } else if (isIpv6(address)) {
         if (io_uring) {
            return IoUringServerSocketChannel::new;
         } else {
            return epoll ? () -> new EpollServerSocketChannel(InternetProtocolFamily.IPv6) : () -> new NioServerSocketChannel(SelectorProvider.provider(), InternetProtocolFamily.IPv6);
         }
      } else {
         return io_uring ? IoUringServerSocketChannel::new : (epoll ? EpollServerSocketChannel::new : NioServerSocketChannel::new);
      }
   }

   static ChannelFactory<? extends Channel> createChannelFactory(boolean io_uring, boolean epoll, SocketAddress address) {
      if (address instanceof DomainSocketAddress) {
         ChannelFactory<? extends Channel> factory = channelDomainFactory;
         Preconditions.checkState(factory != null, "Epoll required to have UNIX sockets");
         return factory;
      } else if (isIpv6(address)) {
         if (io_uring) {
            return IoUringSocketChannel::new;
         } else {
            return epoll ? () -> new EpollSocketChannel(InternetProtocolFamily.IPv6) : () -> new NioSocketChannel(SelectorProvider.provider(), InternetProtocolFamily.IPv6);
         }
      } else {
         return io_uring ? IoUringSocketChannel::new : (epoll ? EpollSocketChannel::new : NioSocketChannel::new);
      }
   }

   public static Class<? extends DatagramChannel> getDatagramChannel() {
      return io_uring ? IoUringDatagramChannel.class : (epoll ? EpollDatagramChannel.class : NioDatagramChannel.class);
   }

   public static ChannelFactory<? extends DatagramChannel> getDatagramChannelFactory(SocketAddress address) {
      return createDatagramChannelFactory(io_uring, epoll, address);
   }

   static ChannelFactory<? extends DatagramChannel> createDatagramChannelFactory(boolean io_uring, boolean epoll, SocketAddress address) {
      if (isIpv6(address)) {
         if (io_uring) {
            return () -> new IoUringDatagramChannel(SocketProtocolFamily.INET6);
         } else {
            return epoll ? () -> new EpollDatagramChannel(InternetProtocolFamily.IPv6) : () -> new NioDatagramChannel(InternetProtocolFamily.IPv6);
         }
      } else {
         return io_uring ? IoUringDatagramChannel::new : (epoll ? EpollDatagramChannel::new : NioDatagramChannel::new);
      }
   }

   public static boolean isIpv6(SocketAddress address) {
      if (address instanceof InetSocketAddress inet) {
         InetAddress resolved = inet.getAddress();
         if (resolved instanceof Inet6Address) {
            return true;
         }

         if (resolved == null) {
            String host = inet.getHostString();
            return host != null && host.indexOf(58) != -1;
         }
      }

      return false;
   }

   static {
      ProxyServer proxyServer = ProxyServer.getInstance();
      Logger logger = proxyServer == null ? Logger.getLogger("FlameCord") : proxyServer.getLogger();
      if (!PlatformDependent.isWindows()) {
         if (Boolean.parseBoolean(System.getProperty("bungee.io_uring", "false"))) {
            logger.info("Not on Windows, attempting to use enhanced IOUringEventLoopGroup");
            if (io_uring = IoUring.isAvailable()) {
               logger.log(Level.WARNING, "io_uring is enabled and working, utilising it! (experimental feature)");
            } else {
               logger.log(Level.WARNING, "io_uring is not working: {0}", Util.exception(IoUring.unavailabilityCause()));
            }
         }

         if (!io_uring && Boolean.parseBoolean(System.getProperty("bungee.epoll", "true"))) {
            logger.info("Not on Windows, attempting to use enhanced EpollEventLoop");
            if (epoll = Epoll.isAvailable()) {
               logger.info("Epoll is working, utilising it!");
            } else {
               logger.log(Level.WARNING, "Epoll is not working, falling back to NIO: {0}", Util.exception(Epoll.unavailabilityCause()));
            }
         }
      }

      if (proxyServer != null) {
         setChannelInitializerHolders();
      }

      serverChannelFactory = io_uring ? IoUringServerSocketChannel::new : (epoll ? EpollServerSocketChannel::new : NioServerSocketChannel::new);
      serverChannelDomainFactory = io_uring ? IoUringServerSocketChannel::new : (epoll ? EpollServerDomainSocketChannel::new : null);
      channelFactory = io_uring ? IoUringSocketChannel::new : (epoll ? EpollSocketChannel::new : NioSocketChannel::new);
      channelDomainFactory = io_uring ? IoUringSocketChannel::new : (epoll ? EpollDomainSocketChannel::new : null);
      LOW_MARK = Integer.getInteger("net.md_5.bungee.low_mark", 524288);
      HIGH_MARK = Integer.getInteger("net.md_5.bungee.high_mark", 2097152);
      MARK = new WriteBufferWaterMark(LOW_MARK, HIGH_MARK);
   }

   public static final class Base implements ChannelAcceptor {
      private boolean toServer = false;

      public boolean accept(Channel ch) {
         ChannelPipeline pipeline = ch.pipeline();
         ChannelConfig channelConfig = ch.config();
         channelConfig.setOption(ChannelOption.TCP_FASTOPEN, FlameCord.getInstance().getFlameCordConfiguration().getTcpFastOpen());
         channelConfig.setWriteBufferWaterMark(PipelineUtils.MARK);
         ch.attr(PipelineUtils.TO_SERVER).set(this.toServer);
         pipeline.addLast("frame-decoder", new Varint21FrameDecoder());
         pipeline.addLast("timeout", new ReadTimeoutHandler((long)BungeeCord.getInstance().config.getTimeout(), TimeUnit.MILLISECONDS));
         pipeline.addLast("write-timeout", new WriteTimeoutHandler((long)BungeeCord.getInstance().config.getTimeout(), TimeUnit.MILLISECONDS));
         pipeline.addLast("frame-prepender-compress", new LengthPrependerAndCompressor(true, this.toServer));
         pipeline.addLast("inbound-boss", new HandlerBoss());
         return true;
      }

      @Generated
      public Base() {
      }

      @Generated
      public Base(boolean toServer) {
         this.toServer = toServer;
      }
   }
}
