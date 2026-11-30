package net.md_5.bungee.tab;

import java.util.Collection;
import java.util.HashSet;
import java.util.UUID;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.protocol.packet.PlayerListItem;
import net.md_5.bungee.protocol.packet.PlayerListItemRemove;
import net.md_5.bungee.protocol.packet.PlayerListItemUpdate;

public class ServerUnique extends TabList {
   private final Collection<UUID> uuids = new HashSet();
   private final Collection<String> usernames = new HashSet();

   public ServerUnique(ProxiedPlayer player) {
      super(player);
   }

   public void onUpdate(PlayerListItem playerListItem) {
      PlayerListItem.Action action = playerListItem.getAction();
      if (action == PlayerListItem.Action.ADD_PLAYER) {
         for(PlayerListItem.Item item : playerListItem.getItems()) {
            if (item.getUuid() != null) {
               this.uuids.add(item.getUuid());
            } else {
               this.usernames.add(item.getUsername());
            }
         }
      } else if (action == PlayerListItem.Action.REMOVE_PLAYER) {
         for(PlayerListItem.Item item : playerListItem.getItems()) {
            if (item.getUuid() != null) {
               this.uuids.remove(item.getUuid());
            } else {
               this.usernames.remove(item.getUsername());
            }
         }
      }

      this.player.unsafe().sendPacket(playerListItem);
   }

   public void onUpdate(PlayerListItemRemove playerListItem) {
      for(UUID uuid : playerListItem.getUuids()) {
         this.uuids.remove(uuid);
      }

      this.player.unsafe().sendPacket(playerListItem);
   }

   public void onUpdate(PlayerListItemUpdate playerListItem) {
      if (playerListItem.getActions().contains(PlayerListItemUpdate.Action.ADD_PLAYER)) {
         for(PlayerListItem.Item item : playerListItem.getItems()) {
            this.uuids.add(item.getUuid());
         }
      }

      this.player.unsafe().sendPacket(playerListItem);
   }

   public void onPingChange(int ping) {
   }

   public void onServerChange() {
      if (this.player.getPendingConnection().getVersion() >= 761) {
         PlayerListItemRemove packet = new PlayerListItemRemove();
         packet.setUuids((UUID[])this.uuids.toArray(new UUID[0]));
         this.player.unsafe().sendPacket(packet);
      } else {
         PlayerListItem packet = new PlayerListItem();
         packet.setAction(PlayerListItem.Action.REMOVE_PLAYER);
         int i = 0;
         PlayerListItem.Item[] items;
         if (this.player.getPendingConnection().getVersion() <= 5) {
            items = new PlayerListItem.Item[this.usernames.size()];

            for(String username : this.usernames) {
               if (i >= items.length) {
                  break;
               }

               PlayerListItem.Item item = items[i++] = new PlayerListItem.Item();
               item.setUsername(username);
               item.setDisplayName(TextComponent.fromLegacy(username));
               item.setPing(0);
            }
         } else {
            items = new PlayerListItem.Item[this.uuids.size()];

            for(UUID uuid : this.uuids) {
               if (i >= items.length) {
                  break;
               }

               PlayerListItem.Item item = items[i++] = new PlayerListItem.Item();
               item.setUuid(uuid);
            }
         }

         packet.setItems(items);
         this.player.unsafe().sendPacket(packet);
      }

      this.uuids.clear();
      this.usernames.clear();
   }

   public void onConnect() {
   }

   public void onDisconnect() {
   }
}
