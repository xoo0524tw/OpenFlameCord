package net.md_5.bungee.api.event;

import lombok.Generated;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.plugin.Cancellable;

public class ChatEvent extends TargetedEvent implements Cancellable {
   private boolean cancelled;
   private String message;

   public ChatEvent(Connection sender, Connection receiver, String message) {
      super(sender, receiver);
      this.message = message;
   }

   public boolean isCommand() {
      return this.message.length() > 0 && this.message.charAt(0) == '/';
   }

   public boolean isProxyCommand() {
      if (!this.isCommand()) {
         return false;
      } else {
         int index = this.message.indexOf(" ");
         String commandName = index == -1 ? this.message.substring(1) : this.message.substring(1, index);
         CommandSender sender = this.getSender() instanceof CommandSender ? (CommandSender)this.getSender() : null;
         return ProxyServer.getInstance().getPluginManager().isExecutableCommand(commandName, sender);
      }
   }

   @Generated
   public boolean isCancelled() {
      return this.cancelled;
   }

   @Generated
   public String getMessage() {
      return this.message;
   }

   @Generated
   public void setCancelled(boolean cancelled) {
      this.cancelled = cancelled;
   }

   @Generated
   public void setMessage(String message) {
      this.message = message;
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "ChatEvent(super=" + var10000 + ", cancelled=" + this.isCancelled() + ", message=" + this.getMessage() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ChatEvent)) {
         return false;
      } else {
         ChatEvent other = (ChatEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else if (this.isCancelled() != other.isCancelled()) {
            return false;
         } else {
            Object this$message = this.getMessage();
            Object other$message = other.getMessage();
            if (this$message == null) {
               if (other$message != null) {
                  return false;
               }
            } else if (!this$message.equals(other$message)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ChatEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      result = result * 59 + (this.isCancelled() ? 79 : 97);
      Object $message = this.getMessage();
      result = result * 59 + ($message == null ? 43 : $message.hashCode());
      return result;
   }
}
