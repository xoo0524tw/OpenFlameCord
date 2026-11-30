package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.UUID;
import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.data.PlayerPublicKey;
import net.md_5.bungee.protocol.data.Property;

public class PlayerListItem extends DefinedPacket {
   private Action action;
   private Item[] items;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (ProtocolConstants.isBeforeOrEq(protocolVersion, 5)) {
         this.items = new Item[1];
         Item item = this.items[0] = new Item();
         item.username = readString(buf);
         item.displayName = new TextComponent(item.username);
         this.action = !buf.readBoolean() ? PlayerListItem.Action.REMOVE_PLAYER : PlayerListItem.Action.ADD_PLAYER;
         item.ping = (int)buf.readShort();
      } else {
         this.action = PlayerListItem.Action.values()[DefinedPacket.readVarInt(buf)];
         this.items = new Item[DefinedPacket.readVarInt(buf)];

         for(int i = 0; i < this.items.length; ++i) {
            Item item = this.items[i] = new Item();
            item.setUuid(DefinedPacket.readUUID(buf));
            switch (this.action.ordinal()) {
               case 0:
                  item.username = DefinedPacket.readString(buf);
                  item.properties = DefinedPacket.readProperties(buf);
                  item.gamemode = DefinedPacket.readVarInt(buf);
                  item.ping = DefinedPacket.readVarInt(buf);
                  if (buf.readBoolean()) {
                     item.displayName = DefinedPacket.readBaseComponent(buf, protocolVersion);
                  }

                  if (protocolVersion >= 759) {
                     item.publicKey = readPublicKey(buf);
                  }
                  break;
               case 1:
                  item.gamemode = DefinedPacket.readVarInt(buf);
                  break;
               case 2:
                  item.ping = DefinedPacket.readVarInt(buf);
                  break;
               case 3:
                  if (buf.readBoolean()) {
                     item.displayName = DefinedPacket.readBaseComponent(buf, protocolVersion);
                  }
            }
         }

      }
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (ProtocolConstants.isBeforeOrEq(protocolVersion, 5)) {
         Item item = this.items[0];
         writeString(item.displayName == null ? (item.username == null ? "" : item.username) : TextComponent.toPlainText(new BaseComponent[]{item.displayName}), buf);
         buf.writeBoolean(this.action != PlayerListItem.Action.REMOVE_PLAYER);
         buf.writeShort(item.ping);
      } else {
         DefinedPacket.writeVarInt(this.action.ordinal(), buf);
         DefinedPacket.writeVarInt(this.items.length, buf);

         for(Item item : this.items) {
            DefinedPacket.writeUUID(item.uuid, buf);
            switch (this.action.ordinal()) {
               case 0:
                  DefinedPacket.writeString(item.username, buf);
                  DefinedPacket.writeProperties(item.properties, buf);
                  DefinedPacket.writeVarInt(item.gamemode, buf);
                  DefinedPacket.writeVarInt(item.ping, buf);
                  buf.writeBoolean(item.displayName != null);
                  if (item.displayName != null) {
                     DefinedPacket.writeBaseComponent(item.displayName, buf, protocolVersion);
                  }

                  if (protocolVersion >= 759) {
                     writePublicKey(item.publicKey, buf);
                  }
                  break;
               case 1:
                  DefinedPacket.writeVarInt(item.gamemode, buf);
                  break;
               case 2:
                  DefinedPacket.writeVarInt(item.ping, buf);
                  break;
               case 3:
                  buf.writeBoolean(item.displayName != null);
                  if (item.displayName != null) {
                     DefinedPacket.writeBaseComponent(item.displayName, buf, protocolVersion);
                  }
            }
         }

      }
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public Action getAction() {
      return this.action;
   }

   @Generated
   public Item[] getItems() {
      return this.items;
   }

   @Generated
   public void setAction(Action action) {
      this.action = action;
   }

   @Generated
   public void setItems(Item[] items) {
      this.items = items;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getAction());
      return "PlayerListItem(action=" + var10000 + ", items=" + Arrays.deepToString(this.getItems()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PlayerListItem)) {
         return false;
      } else {
         PlayerListItem other = (PlayerListItem)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$action = this.getAction();
            Object other$action = other.getAction();
            if (this$action == null) {
               if (other$action != null) {
                  return false;
               }
            } else if (!this$action.equals(other$action)) {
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
      return other instanceof PlayerListItem;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $action = this.getAction();
      result = result * 59 + ($action == null ? 43 : $action.hashCode());
      result = result * 59 + Arrays.deepHashCode(this.getItems());
      return result;
   }

   public static enum Action {
      ADD_PLAYER,
      UPDATE_GAMEMODE,
      UPDATE_LATENCY,
      UPDATE_DISPLAY_NAME,
      REMOVE_PLAYER;
   }

   public static class Item {
      UUID uuid;
      String username;
      Property[] properties;
      UUID chatSessionId;
      PlayerPublicKey publicKey;
      Boolean listed;
      Integer gamemode;
      Integer ping;
      BaseComponent displayName;
      Integer listOrder;
      Boolean showHat;

      @Generated
      public UUID getUuid() {
         return this.uuid;
      }

      @Generated
      public String getUsername() {
         return this.username;
      }

      @Generated
      public Property[] getProperties() {
         return this.properties;
      }

      @Generated
      public UUID getChatSessionId() {
         return this.chatSessionId;
      }

      @Generated
      public PlayerPublicKey getPublicKey() {
         return this.publicKey;
      }

      @Generated
      public Boolean getListed() {
         return this.listed;
      }

      @Generated
      public Integer getGamemode() {
         return this.gamemode;
      }

      @Generated
      public Integer getPing() {
         return this.ping;
      }

      @Generated
      public BaseComponent getDisplayName() {
         return this.displayName;
      }

      @Generated
      public Integer getListOrder() {
         return this.listOrder;
      }

      @Generated
      public Boolean getShowHat() {
         return this.showHat;
      }

      @Generated
      public void setUuid(UUID uuid) {
         this.uuid = uuid;
      }

      @Generated
      public void setUsername(String username) {
         this.username = username;
      }

      @Generated
      public void setProperties(Property[] properties) {
         this.properties = properties;
      }

      @Generated
      public void setChatSessionId(UUID chatSessionId) {
         this.chatSessionId = chatSessionId;
      }

      @Generated
      public void setPublicKey(PlayerPublicKey publicKey) {
         this.publicKey = publicKey;
      }

      @Generated
      public void setListed(Boolean listed) {
         this.listed = listed;
      }

      @Generated
      public void setGamemode(Integer gamemode) {
         this.gamemode = gamemode;
      }

      @Generated
      public void setPing(Integer ping) {
         this.ping = ping;
      }

      @Generated
      public void setDisplayName(BaseComponent displayName) {
         this.displayName = displayName;
      }

      @Generated
      public void setListOrder(Integer listOrder) {
         this.listOrder = listOrder;
      }

      @Generated
      public void setShowHat(Boolean showHat) {
         this.showHat = showHat;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof Item)) {
            return false;
         } else {
            Item other = (Item)o;
            if (!other.canEqual(this)) {
               return false;
            } else {
               Object this$listed = this.getListed();
               Object other$listed = other.getListed();
               if (this$listed == null) {
                  if (other$listed != null) {
                     return false;
                  }
               } else if (!this$listed.equals(other$listed)) {
                  return false;
               }

               Object this$gamemode = this.getGamemode();
               Object other$gamemode = other.getGamemode();
               if (this$gamemode == null) {
                  if (other$gamemode != null) {
                     return false;
                  }
               } else if (!this$gamemode.equals(other$gamemode)) {
                  return false;
               }

               Object this$ping = this.getPing();
               Object other$ping = other.getPing();
               if (this$ping == null) {
                  if (other$ping != null) {
                     return false;
                  }
               } else if (!this$ping.equals(other$ping)) {
                  return false;
               }

               Object this$listOrder = this.getListOrder();
               Object other$listOrder = other.getListOrder();
               if (this$listOrder == null) {
                  if (other$listOrder != null) {
                     return false;
                  }
               } else if (!this$listOrder.equals(other$listOrder)) {
                  return false;
               }

               Object this$showHat = this.getShowHat();
               Object other$showHat = other.getShowHat();
               if (this$showHat == null) {
                  if (other$showHat != null) {
                     return false;
                  }
               } else if (!this$showHat.equals(other$showHat)) {
                  return false;
               }

               Object this$uuid = this.getUuid();
               Object other$uuid = other.getUuid();
               if (this$uuid == null) {
                  if (other$uuid != null) {
                     return false;
                  }
               } else if (!this$uuid.equals(other$uuid)) {
                  return false;
               }

               Object this$username = this.getUsername();
               Object other$username = other.getUsername();
               if (this$username == null) {
                  if (other$username != null) {
                     return false;
                  }
               } else if (!this$username.equals(other$username)) {
                  return false;
               }

               if (!Arrays.deepEquals(this.getProperties(), other.getProperties())) {
                  return false;
               } else {
                  Object this$chatSessionId = this.getChatSessionId();
                  Object other$chatSessionId = other.getChatSessionId();
                  if (this$chatSessionId == null) {
                     if (other$chatSessionId != null) {
                        return false;
                     }
                  } else if (!this$chatSessionId.equals(other$chatSessionId)) {
                     return false;
                  }

                  Object this$publicKey = this.getPublicKey();
                  Object other$publicKey = other.getPublicKey();
                  if (this$publicKey == null) {
                     if (other$publicKey != null) {
                        return false;
                     }
                  } else if (!this$publicKey.equals(other$publicKey)) {
                     return false;
                  }

                  Object this$displayName = this.getDisplayName();
                  Object other$displayName = other.getDisplayName();
                  if (this$displayName == null) {
                     if (other$displayName != null) {
                        return false;
                     }
                  } else if (!this$displayName.equals(other$displayName)) {
                     return false;
                  }

                  return true;
               }
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof Item;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         Object $listed = this.getListed();
         result = result * 59 + ($listed == null ? 43 : $listed.hashCode());
         Object $gamemode = this.getGamemode();
         result = result * 59 + ($gamemode == null ? 43 : $gamemode.hashCode());
         Object $ping = this.getPing();
         result = result * 59 + ($ping == null ? 43 : $ping.hashCode());
         Object $listOrder = this.getListOrder();
         result = result * 59 + ($listOrder == null ? 43 : $listOrder.hashCode());
         Object $showHat = this.getShowHat();
         result = result * 59 + ($showHat == null ? 43 : $showHat.hashCode());
         Object $uuid = this.getUuid();
         result = result * 59 + ($uuid == null ? 43 : $uuid.hashCode());
         Object $username = this.getUsername();
         result = result * 59 + ($username == null ? 43 : $username.hashCode());
         result = result * 59 + Arrays.deepHashCode(this.getProperties());
         Object $chatSessionId = this.getChatSessionId();
         result = result * 59 + ($chatSessionId == null ? 43 : $chatSessionId.hashCode());
         Object $publicKey = this.getPublicKey();
         result = result * 59 + ($publicKey == null ? 43 : $publicKey.hashCode());
         Object $displayName = this.getDisplayName();
         result = result * 59 + ($displayName == null ? 43 : $displayName.hashCode());
         return result;
      }

      @Generated
      public String toString() {
         String var10000 = String.valueOf(this.getUuid());
         return "PlayerListItem.Item(uuid=" + var10000 + ", username=" + this.getUsername() + ", properties=" + Arrays.deepToString(this.getProperties()) + ", chatSessionId=" + String.valueOf(this.getChatSessionId()) + ", publicKey=" + String.valueOf(this.getPublicKey()) + ", listed=" + this.getListed() + ", gamemode=" + this.getGamemode() + ", ping=" + this.getPing() + ", displayName=" + String.valueOf(this.getDisplayName()) + ", listOrder=" + this.getListOrder() + ", showHat=" + this.getShowHat() + ")";
      }
   }
}
