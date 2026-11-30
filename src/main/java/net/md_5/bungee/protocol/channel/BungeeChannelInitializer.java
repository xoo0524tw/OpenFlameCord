package net.md_5.bungee.protocol.channel;

import io.netty.channel.Channel;
import io.netty.channel.ChannelInitializer;
import lombok.Generated;

public abstract class BungeeChannelInitializer {
   public abstract ChannelAcceptor getChannelAcceptor();

   public abstract ChannelInitializer<Channel> getChannelInitializer();

   public static BungeeChannelInitializer create(final ChannelAcceptor acceptor) {
      return new BungeeChannelInitializer() {
         private final ChannelAcceptor channelAcceptor = acceptor;
         private final ChannelInitializer<Channel> channelInitializer = new ChannelInitializer<Channel>() {
            protected void initChannel(Channel channel) throws Exception {
               if (!getChannelAcceptor().accept(channel)) {
                  channel.close();
               }

            }
         };

         @Generated
         public ChannelAcceptor getChannelAcceptor() {
            return this.channelAcceptor;
         }

         @Generated
         public ChannelInitializer<Channel> getChannelInitializer() {
            return this.channelInitializer;
         }
      };
   }

   @Generated
   private BungeeChannelInitializer() {
   }
}
