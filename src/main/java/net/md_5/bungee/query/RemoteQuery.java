package net.md_5.bungee.query;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFactory;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.socket.DatagramChannel;
import java.net.InetSocketAddress;
import lombok.Generated;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.config.ListenerInfo;

public class RemoteQuery {
   private final ProxyServer bungee;
   private final ListenerInfo listener;

   public void start(Class<? extends Channel> channel, InetSocketAddress address, EventLoopGroup eventLoop, ChannelFutureListener future) {
      this.bind((Bootstrap)(new Bootstrap()).channel(channel), address, eventLoop, future);
   }

   public void start(ChannelFactory<? extends DatagramChannel> channelFactory, InetSocketAddress address, EventLoopGroup eventLoop, ChannelFutureListener future) {
      this.bind((Bootstrap)(new Bootstrap()).channelFactory(channelFactory), address, eventLoop, future);
   }

   private void bind(Bootstrap bootstrap, InetSocketAddress address, EventLoopGroup eventLoop, ChannelFutureListener future) {
      ((Bootstrap)((Bootstrap)((Bootstrap)bootstrap.group(eventLoop)).handler(new QueryHandler(this.bungee, this.listener))).localAddress(address)).bind().addListener(future);
   }

   @Generated
   public RemoteQuery(ProxyServer bungee, ListenerInfo listener) {
      this.bungee = bungee;
      this.listener = listener;
   }
}
