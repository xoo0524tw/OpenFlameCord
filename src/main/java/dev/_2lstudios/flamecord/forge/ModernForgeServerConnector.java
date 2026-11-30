package dev._2lstudios.flamecord.forge;

import com.google.common.base.Preconditions;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import lombok.Generated;
import net.md_5.bungee.BungeeServerInfo;
import net.md_5.bungee.ServerConnector;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.connection.UpstreamBridge;
import net.md_5.bungee.forge.ForgeConstants;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.netty.HandlerBoss;
import net.md_5.bungee.protocol.PacketWrapper;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.packet.EncryptionResponse;
import net.md_5.bungee.protocol.packet.Kick;
import net.md_5.bungee.protocol.packet.Login;
import net.md_5.bungee.protocol.packet.LoginPayloadRequest;
import net.md_5.bungee.protocol.packet.LoginSuccess;
import net.md_5.bungee.protocol.packet.PluginMessage;
import net.md_5.bungee.protocol.packet.SetCompression;

public class ModernForgeServerConnector extends ServerConnector {
   private final Queue<LoginPayloadRequest> pendingHandshakes = new ConcurrentLinkedQueue();
   private volatile State thisState;

   public ModernForgeServerConnector(ProxyServer bungee, UserConnection user, BungeeServerInfo target) {
      super(bungee, user, target);
      this.thisState = ModernForgeServerConnector.State.PLAIN;
   }

   public boolean shouldHandle(PacketWrapper packet) throws Exception {
      boolean var10000;
      label41: {
         if (this.user.isConnected()) {
            if (this.thisState != ModernForgeServerConnector.State.PLAIN) {
               if (packet.packet instanceof LoginPayloadRequest || packet.packet instanceof SetCompression || packet.packet instanceof LoginSuccess || packet.packet instanceof EncryptionResponse || packet.packet instanceof PluginMessage || packet.packet instanceof Kick) {
                  break label41;
               }
            } else if (super.shouldHandle(packet)) {
               break label41;
            }
         }

         var10000 = false;
         return var10000;
      }

      var10000 = true;
      return var10000;
   }

   public void connected(ChannelWrapper channel) throws Exception {
      super.connected(channel);
   }

   public void handle(LoginSuccess loginSuccess) throws Exception {
      Preconditions.checkState(this.thisState != ModernForgeServerConnector.State.PENDING, "Not expecting PENDING");
      if (this.thisState == ModernForgeServerConnector.State.ACK) {
         this.user.unsafe().sendPacket(loginSuccess);
         this.user.getCh().setProtocol(Protocol.GAME);
         this.user.getCh().endHandshake();
         ((HandlerBoss)this.user.getCh().getHandle().pipeline().get(HandlerBoss.class)).setHandler(new UpstreamBridge(this.bungee, this.user));
         this.thisState = ModernForgeServerConnector.State.PLAIN;
      }

      super.handle(loginSuccess);
   }

   public void handle(Login login) throws Exception {
      super.handle(login);
   }

   public void handle(LoginPayloadRequest request) {
      switch (this.thisState.ordinal()) {
         case 0:
            this.user.setForgeServerHandler(this.getHandshakeHandler());
            this.user.getCh().getHandle().flush();
            this.user.getCh().write((Object)ForgeConstants.MODERN_FML_RESET);
            this.user.getCh().setProtocol(Protocol.LOGIN);
            this.user.getCh().beginHandshake();
            ((HandlerBoss)this.user.getCh().getHandle().pipeline().get(HandlerBoss.class)).setHandler(new ModernForgeUpstreamBridge(this.bungee, this.user, this));
            if (this.user.getServer() != null) {
               this.user.getServer().setObsolete(true);
               this.user.getServer().disconnect("Quiting");
            }

            this.thisState = ModernForgeServerConnector.State.PENDING;
         case 1:
            this.pendingHandshakes.add(request);
            break;
         case 2:
            this.writePacket(request);
      }

   }

   public void onResetAck() {
      Preconditions.checkState(this.thisState == ModernForgeServerConnector.State.PENDING, "Not expecting PENDING");

      while(!this.pendingHandshakes.isEmpty()) {
         this.writePacket((LoginPayloadRequest)this.pendingHandshakes.poll());
      }

      this.thisState = ModernForgeServerConnector.State.ACK;
   }

   private void writePacket(LoginPayloadRequest packet) {
      ModernFMLHandshakeEvent.Request event = new ModernFMLHandshakeEvent.Request(this.user, this.target, packet);
      if (event.callEvent()) {
         this.user.unsafe().sendPacket(packet);
      } else if (event.getResponse() != null) {
         this.user.getForgeServerHandler().getCh().write((Object)event.getResponse());
      }

   }

   public ChannelWrapper getChannel() {
      return this.ch;
   }

   public String toString() {
      if (this.thisState != ModernForgeServerConnector.State.PLAIN) {
         String var10000 = this.user.getName();
         return "[" + var10000 + "|" + String.valueOf(this.user.getAddress()) + "] <-> Modern FML " + String.valueOf(this.thisState) + " [" + this.target.getName() + "]";
      } else {
         return super.toString();
      }
   }

   public BungeeServerInfo getTarget() {
      return this.target;
   }

   @Generated
   public State getThisState() {
      return this.thisState;
   }

   static enum State {
      PLAIN,
      PENDING,
      ACK;
   }
}
