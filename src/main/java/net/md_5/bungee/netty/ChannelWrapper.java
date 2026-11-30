package net.md_5.bungee.netty;

import com.google.common.base.Preconditions;
import dev._2lstudios.flamecord.FlameCord;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.SocketAddress;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import lombok.Generated;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.compress.PacketDecompressor;
import net.md_5.bungee.netty.cipher.CipherEncoder;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.MinecraftDecoder;
import net.md_5.bungee.protocol.MinecraftEncoder;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.packet.Kick;
import net.md_5.bungee.protocol.packet.LoginPayloadRequest;
import net.md_5.bungee.protocol.packet.LoginSuccess;

public class ChannelWrapper {
   private final Channel ch;
   private SocketAddress remoteAddress;
   private volatile boolean closed;
   private volatile boolean closing;
   private ChannelPipeline pipeline;
   private MinecraftDecoder decoder;
   private MinecraftEncoder encoder;
   private volatile boolean queueGamePacket = false;
   private final Queue<Object> packetQueue = new ConcurrentLinkedQueue();

   public void beginHandshake() {
      this.queueGamePacket = true;
   }

   public void endHandshake() {
      this.queueGamePacket = false;

      while(!this.packetQueue.isEmpty()) {
         this.write(this.packetQueue.poll());
      }

   }

   public ChannelWrapper(ChannelHandlerContext ctx) {
      this.ch = ctx.channel();
      this.remoteAddress = this.ch.remoteAddress() == null ? this.ch.parent().localAddress() : this.ch.remoteAddress();
      this.pipeline = this.ch.pipeline();
      this.decoder = (MinecraftDecoder)this.pipeline.get(MinecraftDecoder.class);
      this.encoder = (MinecraftEncoder)this.pipeline.get(MinecraftEncoder.class);
   }

   public Protocol getDecodeProtocol() {
      return this.decoder.getProtocol();
   }

   public void setDecodeProtocol(Protocol protocol) {
      this.decoder.setProtocol(protocol);
   }

   public Protocol getEncodeProtocol() {
      return this.encoder.getProtocol();
   }

   public void setEncodeProtocol(Protocol protocol) {
      this.encoder.setProtocol(protocol);
   }

   public void setProtocol(Protocol protocol) {
      this.setDecodeProtocol(protocol);
      this.setEncodeProtocol(protocol);
   }

   public void setVersion(int protocol) {
      this.decoder.setProtocolVersion(protocol);
      this.encoder.setProtocolVersion(protocol);
   }

   public MinecraftDecoder getMinecraftDecoder() {
      return (MinecraftDecoder)this.ch.pipeline().get(MinecraftDecoder.class);
   }

   public MinecraftEncoder getMinecraftEncoder() {
      return (MinecraftEncoder)this.ch.pipeline().get(MinecraftEncoder.class);
   }

   public int getEncodeVersion() {
      return this.encoder.getProtocolVersion();
   }

   public void write(Object packet) {
      if (!this.closed) {
         if (this.queueGamePacket) {
            Object actual = packet instanceof PacketWrapper ? ((PacketWrapper)packet).packet : packet;
            if (!(actual instanceof LoginPayloadRequest) && !(actual instanceof Kick) && !(actual instanceof LoginSuccess)) {
               this.packetQueue.add(packet);
            } else {
               this.ch.writeAndFlush(actual, this.ch.voidPromise());
            }

            return;
         }

         DefinedPacket defined = null;
         if (packet instanceof PacketWrapper) {
            PacketWrapper wrapper = (PacketWrapper)packet;
            wrapper.setReleased(true);
            this.ch.writeAndFlush(wrapper.buf, this.ch.voidPromise());
            defined = wrapper.packet;
         } else {
            this.ch.writeAndFlush(packet, this.ch.voidPromise());
            if (packet instanceof DefinedPacket) {
               defined = (DefinedPacket)packet;
            }
         }

         if (defined != null) {
            Protocol nextProtocol = defined.nextProtocol();
            if (nextProtocol != null) {
               this.setEncodeProtocol(nextProtocol);
            }
         }
      }

   }

   public void markClosed() {
      this.closed = this.closing = true;
   }

   public void close() {
      this.close((Object)null);
   }

   public void close(Object packet) {
      if (!this.closed) {
         if (!this.closing) {
            this.ch.config().setAutoRead(false);
         }

         this.closed = this.closing = true;
         if (this.ch.isActive()) {
            this.ch.config().setAutoRead(false);
            if (packet != null) {
               this.ch.writeAndFlush(packet).addListeners(new GenericFutureListener[]{ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE, ChannelFutureListener.CLOSE});
            } else {
               this.ch.close();
            }
         }
      }

   }

   public void delayedClose(final Kick kick) {
      if (!this.closing) {
         this.closing = true;
         this.ch.config().setAutoRead(false);
         this.ch.config().setAutoRead(false);
         this.ch.eventLoop().schedule(new Runnable() {
            public void run() {
               ChannelWrapper.this.close(kick);
            }
         }, 250L, TimeUnit.MILLISECONDS);
      }

   }

   public void addBefore(String baseName, String name, ChannelHandler handler) {
      Preconditions.checkState(this.ch.eventLoop().inEventLoop(), "cannot add handler outside of event loop");
      this.pipeline.addBefore(baseName, name, handler);
   }

   public Channel getHandle() {
      return this.ch;
   }

   public void setCompressionThreshold(int compressionThreshold) {
      LengthPrependerAndCompressor compressor = (LengthPrependerAndCompressor)this.pipeline.get(LengthPrependerAndCompressor.class);
      PacketDecompressor decompressor = (PacketDecompressor)this.pipeline.get(PacketDecompressor.class);
      if (compressionThreshold >= 0) {
         if (!compressor.isCompress()) {
            compressor.setCompress(true);
         }

         compressor.setThreshold(compressionThreshold);
         if (decompressor == null) {
            int compressionLevel = FlameCord.getInstance().getFlameCordConfiguration().getCompressionLevel();
            this.addBefore("packet-decoder", "decompress", new PacketDecompressor(compressionThreshold, compressionLevel));
         }
      } else {
         compressor.setCompress(false);
         if (decompressor != null) {
            this.pipeline.remove("decompress");
         }
      }

      this.updateComposite();
   }

   public void updateComposite() {
      CipherEncoder cipherEncoder = (CipherEncoder)this.ch.pipeline().get(CipherEncoder.class);
      LengthPrependerAndCompressor prependerAndCompressor = (LengthPrependerAndCompressor)this.ch.pipeline().get(LengthPrependerAndCompressor.class);
      boolean compressorCompose = cipherEncoder == null || cipherEncoder.getCipher().allowComposite();
      if (prependerAndCompressor != null) {
         ProxyServer.getInstance().getLogger().log(Level.FINE, "set prepender compose to {0} for {1}", new Object[]{compressorCompose, this.ch});
         prependerAndCompressor.setCompose(compressorCompose);
      }

   }

   public void scheduleIfNecessary(Runnable task) {
      if (this.ch.eventLoop().inEventLoop()) {
         task.run();
      } else {
         this.ch.eventLoop().submit(task).addListener((future) -> {
            if (!future.isSuccess()) {
               this.ch.pipeline().fireExceptionCaught(future.cause());
            }

         });
      }
   }

   public Channel getChannel() {
      return this.ch;
   }

   public void write(PacketWrapper packet) {
      if (!this.closed) {
         packet.setReleased(true);
         this.ch.writeAndFlush(packet.buf, this.ch.voidPromise());
         if (packet.packet != null) {
            Protocol nextProtocol = packet.packet.nextProtocol();
            if (nextProtocol != null) {
               this.setEncodeProtocol(nextProtocol);
            }
         }
      }

   }

   @Generated
   public SocketAddress getRemoteAddress() {
      return this.remoteAddress;
   }

   @Generated
   public void setRemoteAddress(SocketAddress remoteAddress) {
      this.remoteAddress = remoteAddress;
   }

   @Generated
   public boolean isClosed() {
      return this.closed;
   }

   @Generated
   public boolean isClosing() {
      return this.closing;
   }

   @Generated
   public ChannelPipeline getPipeline() {
      return this.pipeline;
   }

   @Generated
   public MinecraftDecoder getDecoder() {
      return this.decoder;
   }

   @Generated
   public MinecraftEncoder getEncoder() {
      return this.encoder;
   }
}
