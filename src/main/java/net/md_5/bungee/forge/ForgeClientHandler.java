package net.md_5.bungee.forge;

import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Map;
import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.UserConnection;
import net.md_5.bungee.protocol.packet.PluginMessage;

public class ForgeClientHandler {
   protected final @NonNull UserConnection con;
   private boolean forgeOutdated = false;
   private Map<String, String> clientModList = null;
   private final ArrayDeque<PluginMessage> packetQueue = new ArrayDeque();
   private @NonNull ForgeClientHandshakeState state;
   private PluginMessage serverModList;
   private PluginMessage serverIdList;
   private boolean fmlTokenInHandshake;

   public void handle(PluginMessage message) throws IllegalArgumentException {
      if (!message.getTag().equalsIgnoreCase("FML|HS")) {
         throw new IllegalArgumentException("Expecting a Forge Handshake packet.");
      } else {
         message.setAllowExtendedPacket(true);
         ForgeClientHandshakeState prevState = this.state;
         Preconditions.checkState(this.packetQueue.size() < 128, "Forge packet queue too big!");
         this.packetQueue.add(message);
         this.state = (ForgeClientHandshakeState)this.state.send(message, this.con);
         if (this.state != prevState) {
            synchronized(this.packetQueue) {
               while(!this.packetQueue.isEmpty()) {
                  ForgeLogger.logClient(ForgeLogger.LogDirection.SENDING, prevState.name(), (PluginMessage)this.packetQueue.getFirst());
                  this.con.getForgeServerHandler().receive((PluginMessage)this.packetQueue.removeFirst());
               }
            }
         }

      }
   }

   public void receive(PluginMessage message) throws IllegalArgumentException {
      this.state = (ForgeClientHandshakeState)this.state.handle(message, this.con);
   }

   public void resetHandshake() {
      this.state = ForgeClientHandshakeState.HELLO;
      if (this.con.getPendingConnection().getVersion() == 47) {
         this.resetAllThePotions(this.con);
      }

      this.con.unsafe().sendPacket(ForgeConstants.FML_RESET_HANDSHAKE);
   }

   private void resetAllThePotions(UserConnection con) {
      con.getPotions().clear();
   }

   public void setServerModList(PluginMessage modList) throws IllegalArgumentException {
      if (modList.getTag().equalsIgnoreCase("FML|HS") && modList.getData()[0] == 2) {
         this.serverModList = modList;
      } else {
         throw new IllegalArgumentException("modList");
      }
   }

   public void setServerIdList(PluginMessage idList) throws IllegalArgumentException {
      if (idList.getTag().equalsIgnoreCase("FML|HS") && idList.getData()[0] == 3) {
         this.serverIdList = idList;
      } else {
         throw new IllegalArgumentException("idList");
      }
   }

   public boolean isHandshakeComplete() {
      return this.state == ForgeClientHandshakeState.DONE;
   }

   public void setHandshakeComplete() {
      this.state = ForgeClientHandshakeState.DONE;
   }

   public boolean isForgeUser() {
      return this.fmlTokenInHandshake || this.clientModList != null;
   }

   public boolean checkUserOutdated() {
      if (this.forgeOutdated) {
         this.con.disconnect(BungeeCord.getInstance().getTranslation("connect_kick_outdated_forge"));
      }

      return this.forgeOutdated;
   }

   @Generated
   public ForgeClientHandler(@NonNull UserConnection con) {
      this.state = ForgeClientHandshakeState.HELLO;
      this.serverModList = null;
      this.serverIdList = null;
      this.fmlTokenInHandshake = false;
      if (con == null) {
         throw new NullPointerException("con is marked non-null but is null");
      } else {
         this.con = con;
      }
   }

   @Generated
   public boolean isForgeOutdated() {
      return this.forgeOutdated;
   }

   @Generated
   void setForgeOutdated(boolean forgeOutdated) {
      this.forgeOutdated = forgeOutdated;
   }

   @Generated
   public Map<String, String> getClientModList() {
      return this.clientModList;
   }

   @Generated
   void setClientModList(Map<String, String> clientModList) {
      this.clientModList = clientModList;
   }

   @Generated
   void setState(@NonNull ForgeClientHandshakeState state) {
      if (state == null) {
         throw new NullPointerException("state is marked non-null but is null");
      } else {
         this.state = state;
      }
   }

   @Generated
   public boolean isFmlTokenInHandshake() {
      return this.fmlTokenInHandshake;
   }

   @Generated
   public void setFmlTokenInHandshake(boolean fmlTokenInHandshake) {
      this.fmlTokenInHandshake = fmlTokenInHandshake;
   }
}
