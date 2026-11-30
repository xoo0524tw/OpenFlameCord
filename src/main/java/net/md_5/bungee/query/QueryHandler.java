package net.md_5.bungee.query;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import io.github.waterfallmc.waterfall.QueryResult;
import io.github.waterfallmc.waterfall.event.ProxyQueryEvent;
import io.github.waterfallmc.waterfall.utils.FastException;
import io.netty.buffer.ByteBuf;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.socket.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.stream.Collectors;
import lombok.Generated;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.config.ListenerInfo;

public class QueryHandler extends SimpleChannelInboundHandler<DatagramPacket> {
   private final ProxyServer bungee;
   private final ListenerInfo listener;
   private final Random random = new Random();
   private final Cache<InetAddress, QuerySession> sessions;
   private static FastException cachedNoSessionException = new FastException("No Session!");

   private void writeShort(ByteBuf buf, int s) {
      buf.writeShortLE(s);
   }

   private void writeNumber(ByteBuf buf, int i) {
      this.writeString(buf, Integer.toString(i));
   }

   private void writeString(ByteBuf buf, String s) {
      for(char c : s.toCharArray()) {
         buf.writeByte(c);
      }

      buf.writeByte(0);
   }

   protected void channelRead0(ChannelHandlerContext ctx, DatagramPacket msg) throws Exception {
      try {
         this.handleMessage(ctx, msg);
      } catch (Throwable t) {
         this.bungee.getLogger().log(Level.WARNING, "Error whilst handling query packet from " + String.valueOf(msg.sender()), t);
      }

   }

   private void handleMessage(ChannelHandlerContext ctx, DatagramPacket msg) {
      ByteBuf in = (ByteBuf)msg.content();
      if (in.readUnsignedByte() == 254 && in.readUnsignedByte() == 253) {
         ByteBuf out = ctx.alloc().buffer();
         AddressedEnvelope response = new DatagramPacket(out, (InetSocketAddress)msg.sender());
         byte type = in.readByte();
         int sessionId = in.readInt();
         if (type == 9) {
            out.writeByte(9);
            out.writeInt(sessionId);
            int challengeToken = this.random.nextInt();
            this.sessions.put(((InetSocketAddress)msg.sender()).getAddress(), new QuerySession(challengeToken, System.currentTimeMillis()));
            this.writeNumber(out, challengeToken);
         }

         if (type == 0) {
            int challengeToken = in.readInt();
            QuerySession session = (QuerySession)this.sessions.getIfPresent(((InetSocketAddress)msg.sender()).getAddress());
            if (session == null || session.getToken() != challengeToken) {
               throw cachedNoSessionException;
            }

            List<String> players = (List)this.bungee.getPlayers().stream().map(CommandSender::getName).collect(Collectors.toList());
            ProxyQueryEvent event = new ProxyQueryEvent(this.listener, new QueryResult(this.listener.getMotd(), "SMP", "FlameCord_Proxy", this.bungee.getOnlineCount(), this.listener.getMaxPlayers(), this.listener.getHost().getPort(), this.listener.getHost().getHostString(), "MINECRAFT", players, this.bungee.getGameVersion()));
            QueryResult result = ((ProxyQueryEvent)this.bungee.getPluginManager().callEvent(event)).getResult();
            out.writeByte(0);
            out.writeInt(sessionId);
            if (in.readableBytes() == 0) {
               this.writeString(out, result.getMotd());
               this.writeString(out, result.getGameType());
               this.writeString(out, result.getWorldName());
               this.writeNumber(out, result.getOnlinePlayers());
               this.writeNumber(out, result.getMaxPlayers());
               this.writeShort(out, result.getPort());
               this.writeString(out, result.getAddress());
            } else {
               if (in.readableBytes() != 4) {
                  throw new IllegalStateException("Invalid data request packet");
               }

               out.writeBytes(new byte[]{115, 112, 108, 105, 116, 110, 117, 109, 0, -128, 0});
               Map<String, String> data = new LinkedHashMap();
               data.put("hostname", result.getMotd());
               data.put("gametype", result.getGameType());
               data.put("game_id", result.getGameId());
               data.put("version", result.getVersion());
               data.put("plugins", "");
               data.put("map", result.getWorldName());
               data.put("numplayers", Integer.toString(result.getOnlinePlayers()));
               data.put("maxplayers", Integer.toString(result.getMaxPlayers()));
               data.put("hostport", Integer.toString(result.getPort()));
               data.put("hostip", result.getAddress());

               for(Map.Entry<String, String> entry : data.entrySet()) {
                  this.writeString(out, (String)entry.getKey());
                  this.writeString(out, (String)entry.getValue());
               }

               out.writeByte(0);
               this.writeString(out, "\u0001player_\u0000");
               result.getPlayers().stream().forEach((p) -> this.writeString(out, p));
               out.writeByte(0);
            }
         }

         ctx.writeAndFlush(response);
      } else {
         this.bungee.getLogger().log(Level.WARNING, "Query - Incorrect magic!: {0}", msg.sender());
      }
   }

   public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
      this.bungee.getLogger().log(Level.WARNING, "Error whilst handling query packet from " + String.valueOf(ctx.channel().remoteAddress()), cause);
   }

   @Generated
   public QueryHandler(ProxyServer bungee, ListenerInfo listener) {
      this.sessions = CacheBuilder.newBuilder().expireAfterWrite(30L, TimeUnit.SECONDS).build();
      this.bungee = bungee;
      this.listener = listener;
   }

   private static class QuerySession {
      private final int token;
      private final long time;

      @Generated
      public QuerySession(int token, long time) {
         this.token = token;
         this.time = time;
      }

      @Generated
      public int getToken() {
         return this.token;
      }

      @Generated
      public long getTime() {
         return this.time;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof QuerySession)) {
            return false;
         } else {
            QuerySession other = (QuerySession)o;
            if (!other.canEqual(this)) {
               return false;
            } else if (this.getToken() != other.getToken()) {
               return false;
            } else {
               return this.getTime() == other.getTime();
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof QuerySession;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         result = result * 59 + this.getToken();
         long $time = this.getTime();
         result = result * 59 + (int)($time >>> 32 ^ $time);
         return result;
      }

      @Generated
      public String toString() {
         int var10000 = this.getToken();
         return "QueryHandler.QuerySession(token=" + var10000 + ", time=" + this.getTime() + ")";
      }
   }
}
