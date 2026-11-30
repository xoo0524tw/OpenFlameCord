package net.md_5.bungee.api.event;

import lombok.Generated;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;

public class PostLoginEvent extends AsyncEvent<PostLoginEvent> {
   private final ProxiedPlayer player;
   private ServerInfo target;

   public PostLoginEvent(ProxiedPlayer player, ServerInfo target, Callback<PostLoginEvent> done) {
      super(done);
      this.player = player;
      this.target = target;
   }

   @Generated
   public ProxiedPlayer getPlayer() {
      return this.player;
   }

   @Generated
   public ServerInfo getTarget() {
      return this.target;
   }

   @Generated
   public void setTarget(ServerInfo target) {
      this.target = target;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getPlayer());
      return "PostLoginEvent(player=" + var10000 + ", target=" + String.valueOf(this.getTarget()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PostLoginEvent)) {
         return false;
      } else {
         PostLoginEvent other = (PostLoginEvent)o;
         if (!other.canEqual(this)) {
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

            Object this$target = this.getTarget();
            Object other$target = other.getTarget();
            if (this$target == null) {
               if (other$target != null) {
                  return false;
               }
            } else if (!this$target.equals(other$target)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PostLoginEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $player = this.getPlayer();
      result = result * 59 + ($player == null ? 43 : $player.hashCode());
      Object $target = this.getTarget();
      result = result * 59 + ($target == null ? 43 : $target.hashCode());
      return result;
   }
}
