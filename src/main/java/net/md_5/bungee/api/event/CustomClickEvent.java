package net.md_5.bungee.api.event;

import com.google.gson.JsonElement;
import lombok.Generated;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Cancellable;
import net.md_5.bungee.api.plugin.Event;
import org.jetbrains.annotations.ApiStatus.Experimental;

@Experimental
public class CustomClickEvent extends Event implements Cancellable {
   private final ProxiedPlayer player;
   private final String id;
   private final JsonElement data;
   private boolean cancelled;

   @Generated
   public CustomClickEvent(ProxiedPlayer player, String id, JsonElement data) {
      this.player = player;
      this.id = id;
      this.data = data;
   }

   @Generated
   public ProxiedPlayer getPlayer() {
      return this.player;
   }

   @Generated
   public String getId() {
      return this.id;
   }

   @Generated
   public JsonElement getData() {
      return this.data;
   }

   @Generated
   public boolean isCancelled() {
      return this.cancelled;
   }

   @Generated
   public void setCancelled(boolean cancelled) {
      this.cancelled = cancelled;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getPlayer());
      return "CustomClickEvent(player=" + var10000 + ", id=" + this.getId() + ", data=" + String.valueOf(this.getData()) + ", cancelled=" + this.isCancelled() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof CustomClickEvent)) {
         return false;
      } else {
         CustomClickEvent other = (CustomClickEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.isCancelled() != other.isCancelled()) {
            return false;
         } else {
            Object this$player = this.getPlayer();
            Object other$player = other.getPlayer();
            if (this$player == null) {
               if (other$player != null) {
                  return false;
               }
            } else if (!this$player.equals(other$player)) {
               return false;
            }

            Object this$id = this.getId();
            Object other$id = other.getId();
            if (this$id == null) {
               if (other$id != null) {
                  return false;
               }
            } else if (!this$id.equals(other$id)) {
               return false;
            }

            Object this$data = this.getData();
            Object other$data = other.getData();
            if (this$data == null) {
               if (other$data != null) {
                  return false;
               }
            } else if (!this$data.equals(other$data)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof CustomClickEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.isCancelled() ? 79 : 97);
      Object $player = this.getPlayer();
      result = result * 59 + ($player == null ? 43 : $player.hashCode());
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $data = this.getData();
      result = result * 59 + ($data == null ? 43 : $data.hashCode());
      return result;
   }
}
