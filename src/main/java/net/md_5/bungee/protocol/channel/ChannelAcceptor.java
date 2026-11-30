package net.md_5.bungee.protocol.channel;

import io.netty.channel.Channel;

@FunctionalInterface
public interface ChannelAcceptor {
   boolean accept(Channel var1);
}
