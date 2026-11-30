package net.md_5.bungee.netty;

import com.google.common.base.Preconditions;
import dev._2lstudios.flamecord.FlameCord;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.haproxy.HAProxyMessage;
import io.netty.handler.timeout.ReadTimeoutException;
import io.netty.handler.timeout.WriteTimeoutException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import lombok.Generated;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.connection.CancelSendSignal;
import net.md_5.bungee.connection.InitialHandler;
import net.md_5.bungee.connection.PingHandler;
import net.md_5.bungee.connection.UpstreamBridge;
import net.md_5.bungee.protocol.BadPacketException;
import net.md_5.bungee.protocol.FastDecoderException;
import net.md_5.bungee.protocol.MinecraftDecoder;
import net.md_5.bungee.protocol.OverflowPacketException;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.packet.Kick;
import net.md_5.bungee.util.PacketLimiter;
import net.md_5.bungee.util.QuietException;

public class HandlerBoss extends ChannelInboundHandlerAdapter {
   private PacketLimiter limiter;
   private ChannelWrapper channel;
   private PacketHandler handler;
   private boolean healthCheck;
   private final OptimisticExceptionTracker optimisticExceptionTracker = new OptimisticExceptionTracker();

   private boolean isPlayerConnection(ChannelHandlerContext ctx) {
      return Boolean.FALSE.equals(ctx.channel().attr(PipelineUtils.TO_SERVER).get());
   }

   public void setHandler(PacketHandler handler) {
      Preconditions.checkArgument(handler != null, "handler");
      if (this.handler != null) {
         this.handler.handlerChanged();
      }

      this.handler = handler;
   }

   public void channelActive(ChannelHandlerContext ctx) throws Exception {
      if (this.handler != null) {
         this.channel = new ChannelWrapper(ctx);
         this.handler.connected(this.channel);
         if (!(this.handler instanceof InitialHandler) && !(this.handler instanceof PingHandler) && FlameCord.getInstance().getFlameCordConfiguration().isLoggerInitialhandler()) {
            ProxyServer.getInstance().getLogger().log(Level.INFO, "{0} has connected", this.handler);
         }
      }

   }

   public void channelInactive(ChannelHandlerContext ctx) throws Exception {
      if (this.handler != null) {
         this.channel.markClosed();
         this.handler.disconnected(this.channel);
         if (!(this.handler instanceof InitialHandler) && !(this.handler instanceof PingHandler) && FlameCord.getInstance().getFlameCordConfiguration().isLoggerInitialhandler()) {
            ProxyServer.getInstance().getLogger().log(Level.INFO, "{0} has disconnected", this.handler);
         }

         this.setHandler((PacketHandler)null);
      }

   }

   public void channelWritabilityChanged(ChannelHandlerContext ctx) throws Exception {
      if (this.handler != null) {
         this.handler.writabilityChanged(this.channel);
      }

   }

   public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
      if (!ctx.channel().isActive()) {
         if (msg instanceof PacketWrapper) {
            ((PacketWrapper)msg).trySingleRelease();
         }

      } else if (msg instanceof HAProxyMessage) {
         HAProxyMessage proxy = (HAProxyMessage)msg;

         try {
            if (proxy.sourceAddress() == null) {
               this.healthCheck = true;
               return;
            }

            InetSocketAddress newAddress = new InetSocketAddress(proxy.sourceAddress(), proxy.sourcePort());
            if (FlameCord.getInstance().getFlameCordConfiguration().isLoggerHaProxy()) {
               ProxyServer.getInstance().getLogger().log(Level.FINE, "Set remote address via PROXY {0} -> {1}", new Object[]{this.channel.getRemoteAddress(), newAddress});
            }

            this.channel.setRemoteAddress(newAddress);
            FlameCord flameCord = FlameCord.getInstance();
            String firewallReason = flameCord.getAddressDataManager().getAddressData((SocketAddress)newAddress).getFirewallReason();
            if (firewallReason == null) {
               return;
            }

            if (flameCord.getFlameCordConfiguration().isAntibotFirewallLog()) {
               flameCord.getLoggerWrapper().log(Level.INFO, "[{0}] is firewalled from the server. ({1})", newAddress, firewallReason);
            }

            this.channel.close();
         } finally {
            proxy.release();
         }

      } else {
         PacketWrapper packet = (PacketWrapper)msg;

         try {
            if (this.limiter == null || this.limiter.incrementAndCheck(packet.buf.readableBytes())) {
               if (packet.packet != null) {
                  Protocol nextProtocol = packet.packet.nextProtocol();
                  if (nextProtocol != null) {
                     this.channel.setDecodeProtocol(nextProtocol);
                  }
               }

               if (this.handler == null) {
                  return;
               }

               boolean sendPacket = this.handler.shouldHandle(packet);
               if (sendPacket && packet.packet != null) {
                  try {
                     packet.packet.handle(this.handler);
                  } catch (CancelSendSignal var15) {
                     sendPacket = false;
                  }
               }

               if (sendPacket) {
                  this.handler.handle(packet);
               }

               return;
            }

            this.channel.close(this.handler instanceof UpstreamBridge ? new Kick(TextComponent.fromLegacy(ProxyServer.getInstance().getTranslation("packet_limit_kick", this.limiter.getCounter(), this.limiter.getDataCounter()))) : null);
            ProxyServer.getInstance().getLogger().log(Level.WARNING, "{0} exceeded packet limit ({1} packets and {2} bytes per second)", new Object[]{this.handler, this.limiter.getCounter(), this.limiter.getDataCounter()});
         } finally {
            packet.trySingleRelease();
         }

      }
   }

   public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
      if (ctx.channel().isActive()) {
         boolean allowOptimisticException = this.shouldAllowOptimisticException(ctx, cause);
         if (!allowOptimisticException) {
            FlameCord flameCord = FlameCord.getInstance();
            String reason = cause.getClass().getSimpleName();
            if (this.isPlayerConnection(ctx) && flameCord.getFlameCordConfiguration().getAntibotFirewalledExceptions().contains(reason)) {
               flameCord.getAddressDataManager().getAddressData(this.channel == null ? ctx.channel().remoteAddress() : this.channel.getRemoteAddress()).firewall(reason);
            }
         }

         boolean logExceptions = !(this.handler instanceof PingHandler) && !this.healthCheck;
         logExceptions = FlameCord.getInstance().getFlameCordConfiguration().isLoggerExceptions() ? logExceptions : false;
         if (logExceptions) {
            if (cause instanceof ReadTimeoutException) {
               ProxyServer.getInstance().getLogger().log(Level.WARNING, "{0} - read timed out", this.handler);
            } else if (cause instanceof WriteTimeoutException) {
               ProxyServer.getInstance().getLogger().log(Level.WARNING, "{0} - write timed out", this.handler);
            } else if (cause instanceof DecoderException) {
               if (MinecraftDecoder.DEBUG) {
                  LogRecord logRecord = new LogRecord(Level.WARNING, "{0} - A decoder exception has been thrown:");
                  logRecord.setParameters(new Object[]{this.handler});
                  logRecord.setThrown(cause);
                  ProxyServer.getInstance().getLogger().log(logRecord);
               } else if (cause instanceof CorruptedFrameException) {
                  ProxyServer.getInstance().getLogger().log(Level.WARNING, "{0} - corrupted frame: {1}", new Object[]{this.handler, cause.getMessage()});
               } else if (cause.getCause() instanceof BadPacketException) {
                  ProxyServer.getInstance().getLogger().log(Level.WARNING, "{0} - bad packet, are mods in use!? {1}", new Object[]{this.handler, cause.getCause().getMessage()});
               } else if (cause.getCause() instanceof OverflowPacketException) {
                  ProxyServer.getInstance().getLogger().log(Level.WARNING, "{0} - overflow in packet detected! {1}", new Object[]{this.handler, cause.getCause().getMessage()});
               } else {
                  ProxyServer.getInstance().getLogger().log(Level.WARNING, String.valueOf(this.handler) + " - could not decode packet!", cause);
               }
            } else if (!(cause instanceof IOException) && (!(cause instanceof IllegalStateException) || !(this.handler instanceof InitialHandler))) {
               if (cause instanceof QuietException) {
                  ProxyServer.getInstance().getLogger().log(Level.SEVERE, "{0} - encountered exception: {1}", new Object[]{this.handler, cause});
               } else {
                  ProxyServer.getInstance().getLogger().log(Level.SEVERE, String.valueOf(this.handler) + " - encountered exception", cause);
               }
            } else {
               ProxyServer.getInstance().getLogger().log(Level.WARNING, "{0} - {1}: {2}", new Object[]{this.handler, cause.getClass().getSimpleName(), cause.getMessage()});
            }
         }

         if (allowOptimisticException) {
            return;
         }

         if (this.handler != null) {
            try {
               this.handler.exception(cause);
            } catch (Exception ex) {
               ProxyServer.getInstance().getLogger().log(Level.SEVERE, String.valueOf(this.handler) + " - exception processing exception", ex);
            }
         }

         ctx.close();
      }

   }

   private boolean shouldAllowOptimisticException(ChannelHandlerContext ctx, Throwable cause) {
      if (!(this.handler instanceof UpstreamBridge)) {
         return false;
      } else if (this.channel == null) {
         return false;
      } else if (this.channel.getDecodeProtocol() != Protocol.GAME) {
         return false;
      } else {
         FlameCord flameCord = FlameCord.getInstance();
         if (!flameCord.getFlameCordConfiguration().isOptimisticExceptionsEnabled()) {
            return false;
         } else if (!isOptimisticMinecraftDecodeCandidate(cause)) {
            return false;
         } else {
            String packetClassName = (String)ctx.channel().attr(MinecraftDecoder.LAST_DECODE_FAILED_PACKET).get();
            ctx.channel().attr(MinecraftDecoder.LAST_DECODE_FAILED_PACKET).set(null);
            if (cause instanceof FastDecoderException && ((FastDecoderException)cause).getPacketClassName() != null) {
               packetClassName = ((FastDecoderException)cause).getPacketClassName();
            }

            return "ClientChatAcknowledgement".equals(packetClassName) ? this.optimisticExceptionTracker.allow("client-chat-acknowledgement", flameCord.getFlameCordConfiguration().getOptimisticExceptionsClientChatAcknowledgementThreshold(), (long)flameCord.getFlameCordConfiguration().getOptimisticExceptionsClientChatAcknowledgementPeriod()) : this.optimisticExceptionTracker.allow("default", flameCord.getFlameCordConfiguration().getOptimisticExceptionsDefaultThreshold(), (long)flameCord.getFlameCordConfiguration().getOptimisticExceptionsDefaultPeriod());
         }
      }
   }

   static boolean isOptimisticMinecraftDecodeCandidate(Throwable cause) {
      if (cause instanceof FastDecoderException) {
         return true;
      } else if (!(cause instanceof DecoderException)) {
         return false;
      } else {
         Throwable inner = cause.getCause();
         return inner instanceof BadPacketException || inner instanceof OverflowPacketException || inner instanceof CorruptedFrameException;
      }
   }

   @Generated
   public void setLimiter(PacketLimiter limiter) {
      this.limiter = limiter;
   }
}
