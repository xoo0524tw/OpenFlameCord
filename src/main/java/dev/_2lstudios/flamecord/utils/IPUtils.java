package dev._2lstudios.flamecord.utils;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.logging.Level;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.netty.ChannelWrapper;

public class IPUtils {
   public static InetAddress getAddress(UserConnection userCon) {
      return userCon.getAddress().getAddress();
   }

   public static InetAddress getAddress(ChannelWrapper wrapper) {
      return ((InetSocketAddress)wrapper.getRemoteAddress()).getAddress();
   }

   public static InetAddress getAddress(String ip) {
      try {
         return InetAddress.getByName(ip);
      } catch (UnknownHostException ex) {
         BungeeCord.getInstance().getLogger().log(Level.WARNING, "[FlameCord] Could not get InetAddress for " + ip, ex);
         return null;
      }
   }
}
