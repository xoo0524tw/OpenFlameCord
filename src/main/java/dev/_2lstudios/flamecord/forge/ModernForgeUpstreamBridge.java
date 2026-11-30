package dev._2lstudios.flamecord.forge;

import io.netty.handler.timeout.ReadTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import lombok.Generated;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.netty.PacketHandler;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.packet.LoginPayloadResponse;

public class ModernForgeUpstreamBridge extends PacketHandler {
   private final ProxyServer bungee;
   private final UserConnection con;
   private final ModernForgeServerConnector server;
   private static final byte[] RESET_ACK;

   public boolean shouldHandle(PacketWrapper packet) throws Exception {
      return packet.packet instanceof LoginPayloadResponse;
   }

   public void handle(LoginPayloadResponse response) throws Exception {
      if (isAckPacket(response)) {
         this.server.onResetAck();
      } else if ((new ModernFMLHandshakeEvent.Response(this.con, this.server.getTarget(), response)).callEvent()) {
         this.con.getForgeServerHandler().getCh().write((Object)response);
      }

   }

   public void exception(Throwable t) throws Exception {
      if (this.server.getThisState() == ModernForgeServerConnector.State.PENDING) {
         this.con.getCh().setProtocol(Protocol.GAME);
      }

      if (t instanceof ReadTimeoutException) {
         this.con.disconnect("You need to install lightfall client mod to join this server!");
      } else {
         this.con.disconnect(Util.exception(t));
      }

   }

   public void disconnected(ChannelWrapper channel) throws Exception {
      PlayerDisconnectEvent event = new PlayerDisconnectEvent(this.con);
      this.bungee.getPluginManager().callEvent(event);
      this.con.getTabListHandler().onDisconnect();
      this.server.getChannel().close();
      BungeeCord.getInstance().removeConnection(this.con);
   }

   public String toString() {
      String var10000 = String.valueOf(this.con.getAddress());
      return "[" + var10000 + "|" + this.con.getName() + "] -> HS Upstream";
   }

   private static boolean isAckPacket(LoginPayloadResponse response) {
      return Arrays.equals(response.getData(), RESET_ACK);
   }

   @Generated
   public ModernForgeUpstreamBridge(ProxyServer bungee, UserConnection con, ModernForgeServerConnector server) {
      this.bungee = bungee;
      this.con = con;
      this.server = server;
   }

   static {
      RESET_ACK = "lightfall:ack".getBytes(StandardCharsets.UTF_8);
   }
}
