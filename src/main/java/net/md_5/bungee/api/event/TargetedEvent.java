package net.md_5.bungee.api.event;

import lombok.Generated;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.plugin.Event;

public abstract class TargetedEvent extends Event {
   private final Connection sender;
   private final Connection receiver;

   @Generated
   public Connection getSender() {
      return this.sender;
   }

   @Generated
   public Connection getReceiver() {
      return this.receiver;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getSender());
      return "TargetedEvent(sender=" + var10000 + ", receiver=" + String.valueOf(this.getReceiver()) + ")";
   }

   @Generated
   public TargetedEvent(Connection sender, Connection receiver) {
      this.sender = sender;
      this.receiver = receiver;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof TargetedEvent)) {
         return false;
      } else {
         TargetedEvent other = (TargetedEvent)o;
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

            Object this$receiver = this.getReceiver();
            Object other$receiver = other.getReceiver();
            if (this$receiver == null) {
               if (other$receiver != null) {
                  return false;
               }
            } else if (!this$receiver.equals(other$receiver)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof TargetedEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $sender = this.getSender();
      result = result * 59 + ($sender == null ? 43 : $sender.hashCode());
      Object $receiver = this.getReceiver();
      result = result * 59 + ($receiver == null ? 43 : $receiver.hashCode());
      return result;
   }
}
