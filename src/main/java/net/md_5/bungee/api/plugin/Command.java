package net.md_5.bungee.api.plugin;

import com.google.common.base.Preconditions;
import java.util.Arrays;
import lombok.Generated;
import net.md_5.bungee.api.CommandSender;

public abstract class Command {
   private final String name;
   private final String permission;
   private final String[] aliases;
   private String permissionMessage;

   public Command(String name) {
      this(name, (String)null);
   }

   public Command(String name, String permission, String... aliases) {
      Preconditions.checkArgument(name != null, "name");
      this.name = name;
      this.permission = permission;
      this.aliases = aliases;
      this.permissionMessage = null;
   }

   public abstract void execute(CommandSender var1, String[] var2);

   public boolean hasPermission(CommandSender sender) {
      return this.permission == null || this.permission.isEmpty() || sender.hasPermission(this.permission);
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public String getPermission() {
      return this.permission;
   }

   @Generated
   public String[] getAliases() {
      return this.aliases;
   }

   @Generated
   public String getPermissionMessage() {
      return this.permissionMessage;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Command)) {
         return false;
      } else {
         Command other = (Command)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$name = this.getName();
            Object other$name = other.getName();
            if (this$name == null) {
               if (other$name != null) {
                  return false;
               }
            } else if (!this$name.equals(other$name)) {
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

            if (!Arrays.deepEquals(this.getAliases(), other.getAliases())) {
               return false;
            } else {
               Object this$permissionMessage = this.getPermissionMessage();
               Object other$permissionMessage = other.getPermissionMessage();
               if (this$permissionMessage == null) {
                  if (other$permissionMessage != null) {
                     return false;
                  }
               } else if (!this$permissionMessage.equals(other$permissionMessage)) {
                  return false;
               }

               return true;
            }
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Command;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      Object $permission = this.getPermission();
      result = result * 59 + ($permission == null ? 43 : $permission.hashCode());
      result = result * 59 + Arrays.deepHashCode(this.getAliases());
      Object $permissionMessage = this.getPermissionMessage();
      result = result * 59 + ($permissionMessage == null ? 43 : $permissionMessage.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getName();
      return "Command(name=" + var10000 + ", permission=" + this.getPermission() + ", aliases=" + Arrays.deepToString(this.getAliases()) + ", permissionMessage=" + this.getPermissionMessage() + ")";
   }

   @Generated
   protected void setPermissionMessage(String permissionMessage) {
      this.permissionMessage = permissionMessage;
   }
}
