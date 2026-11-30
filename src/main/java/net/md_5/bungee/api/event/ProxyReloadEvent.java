package net.md_5.bungee.api.event;

import lombok.Generated;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.plugin.Event;

public class ProxyReloadEvent extends Event {
   private final CommandSender sender;

   @Generated
   public CommandSender getSender() {
      return this.sender;
   }

   @Generated
   public String toString() {
      return "ProxyReloadEvent(sender=" + String.valueOf(this.getSender()) + ")";
   }

   @Generated
   public ProxyReloadEvent(CommandSender sender) {
      this.sender = sender;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ProxyReloadEvent)) {
         return false;
      } else {
         ProxyReloadEvent other = (ProxyReloadEvent)o;
         if (!other.canEqual(this)) {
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

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ProxyReloadEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $sender = this.getSender();
      result = result * 59 + ($sender == null ? 43 : $sender.hashCode());
      return result;
   }
}
