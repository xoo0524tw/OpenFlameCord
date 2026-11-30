package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.EnumSet;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.data.PlayerPublicKey;

public class PlayerListItemUpdate extends DefinedPacket {
   private EnumSet<Action> actions;
   private PlayerListItem.Item[] items;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.actions = readEnumSet(Action.class, buf);
      this.items = new PlayerListItem.Item[DefinedPacket.readVarInt(buf)];

      for(int i = 0; i < this.items.length; ++i) {
         PlayerListItem.Item item = this.items[i] = new PlayerListItem.Item();
         item.setUuid(DefinedPacket.readUUID(buf));

         for(Action action : this.actions) {
            switch (action.ordinal()) {
               case 0:
                  item.username = DefinedPacket.readString(buf);
                  item.properties = DefinedPacket.readProperties(buf);
                  break;
               case 1:
                  if (buf.readBoolean()) {
                     item.chatSessionId = readUUID(buf);
                     item.publicKey = new PlayerPublicKey(buf.readLong(), readArray(buf, 512), readArray(buf, 4096));
                  }
                  break;
               case 2:
                  item.gamemode = DefinedPacket.readVarInt(buf);
                  break;
               case 3:
                  item.listed = buf.readBoolean();
                  break;
               case 4:
                  item.ping = DefinedPacket.readVarInt(buf);
                  break;
               case 5:
                  if (buf.readBoolean()) {
                     item.displayName = DefinedPacket.readBaseComponent(buf, protocolVersion);
                  }
                  break;
               case 6:
                  item.listOrder = DefinedPacket.readVarInt(buf);
                  break;
               case 7:
                  item.showHat = buf.readBoolean();
            }
         }
      }

   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      DefinedPacket.writeEnumSet(this.actions, Action.class, buf);
      DefinedPacket.writeVarInt(this.items.length, buf);

      for(PlayerListItem.Item item : this.items) {
         DefinedPacket.writeUUID(item.uuid, buf);

         for(Action action : this.actions) {
            switch (action.ordinal()) {
               case 0:
                  DefinedPacket.writeString(item.username, buf);
                  DefinedPacket.writeProperties(item.properties, buf);
                  break;
               case 1:
                  buf.writeBoolean(item.chatSessionId != null);
                  if (item.chatSessionId != null) {
                     writeUUID(item.chatSessionId, buf);
                     buf.writeLong(item.publicKey.getExpiry());
                     writeArray(item.publicKey.getKey(), buf);
                     writeArray(item.publicKey.getSignature(), buf);
                  }
                  break;
               case 2:
                  DefinedPacket.writeVarInt(item.gamemode, buf);
                  break;
               case 3:
                  buf.writeBoolean(item.listed);
                  break;
               case 4:
                  DefinedPacket.writeVarInt(item.ping, buf);
                  break;
               case 5:
                  buf.writeBoolean(item.displayName != null);
                  if (item.displayName != null) {
                     DefinedPacket.writeBaseComponent(item.displayName, buf, protocolVersion);
                  }
                  break;
               case 6:
                  DefinedPacket.writeVarInt(item.listOrder, buf);
                  break;
               case 7:
                  buf.writeBoolean(item.showHat);
            }
         }
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public EnumSet<Action> getActions() {
      return this.actions;
   }

   @Generated
   public PlayerListItem.Item[] getItems() {
      return this.items;
   }

   @Generated
   public void setActions(EnumSet<Action> actions) {
      this.actions = actions;
   }

   @Generated
   public void setItems(PlayerListItem.Item[] items) {
      this.items = items;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getActions());
      return "PlayerListItemUpdate(actions=" + var10000 + ", items=" + Arrays.deepToString(this.getItems()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PlayerListItemUpdate)) {
         return false;
      } else {
         PlayerListItemUpdate other = (PlayerListItemUpdate)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$actions = this.getActions();
            Object other$actions = other.getActions();
            if (this$actions == null) {
               if (other$actions != null) {
                  return false;
               }
            } else if (!this$actions.equals(other$actions)) {
               return false;
            }

            if (!Arrays.deepEquals(this.getItems(), other.getItems())) {
               return false;
            } else {
               return true;
            }
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PlayerListItemUpdate;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $actions = this.getActions();
      result = result * 59 + ($actions == null ? 43 : $actions.hashCode());
      result = result * 59 + Arrays.deepHashCode(this.getItems());
      return result;
   }

   public static enum Action {
      ADD_PLAYER,
      INITIALIZE_CHAT,
      UPDATE_GAMEMODE,
      UPDATE_LISTED,
      UPDATE_LATENCY,
      UPDATE_DISPLAY_NAME,
      UPDATE_LIST_ORDER,
      UPDATE_HAT;
   }
}
