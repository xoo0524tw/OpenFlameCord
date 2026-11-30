package net.md_5.bungee.api.event;

import lombok.Generated;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Event;

public class PermissionCheckEvent extends Event {
   private final CommandSender sender;
   private final String permission;
   private boolean hasPermission;

   public boolean hasPermission() {
      return this.hasPermission;
   }

   @Generated
   public CommandSender getSender() {
      return this.sender;
   }

   @Generated
   public String getPermission() {
      return this.permission;
   }

   @Generated
   public void setHasPermission(boolean hasPermission) {
      this.hasPermission = hasPermission;
   }

   @Generated
   public PermissionCheckEvent(CommandSender sender, String permission, boolean hasPermission) {
      this.sender = sender;
      this.permission = permission;
      this.hasPermission = hasPermission;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getSender());
      return "PermissionCheckEvent(sender=" + var10000 + ", permission=" + this.getPermission() + ", hasPermission=" + this.hasPermission + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PermissionCheckEvent)) {
         return false;
      } else {
         PermissionCheckEvent other = (PermissionCheckEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.hasPermission != other.hasPermission) {
            return false;
         } else {
            Object this$sender = this.getSender();
            Object other$sender = other.getSender();
            if (this$sender == null) {
               if (other$sender != null) {
                  return false;
               }
            } else if (!this$sender.equals(other$sender)) {
               return false;
            }

            Object this$permission = this.getPermission();
            Object other$permission = other.getPermission();
            if (this$permission == null) {
               if (other$permission != null) {
                  return false;
               }
            } else if (!this$permission.equals(other$permission)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PermissionCheckEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.hasPermission ? 79 : 97);
      Object $sender = this.getSender();
      result = result * 59 + ($sender == null ? 43 : $sender.hashCode());
      Object $permission = this.getPermission();
      result = result * 59 + ($permission == null ? 43 : $permission.hashCode());
      return result;
   }
}
