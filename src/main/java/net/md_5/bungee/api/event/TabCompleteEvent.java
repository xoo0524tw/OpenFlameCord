package net.md_5.bungee.api.event;

import java.util.List;
import lombok.Generated;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.plugin.Cancellable;

public class TabCompleteEvent extends TargetedEvent implements Cancellable {
   private boolean cancelled;
   private final String cursor;
   private final List<String> suggestions;

   public TabCompleteEvent(Connection sender, Connection receiver, String cursor, List<String> suggestions) {
      super(sender, receiver);
      this.cursor = cursor;
      this.suggestions = suggestions;
   }

   @Generated
   public boolean isCancelled() {
      return this.cancelled;
   }

   @Generated
   public String getCursor() {
      return this.cursor;
   }

   @Generated
   public List<String> getSuggestions() {
      return this.suggestions;
   }

   @Generated
   public void setCancelled(boolean cancelled) {
      this.cancelled = cancelled;
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "TabCompleteEvent(super=" + var10000 + ", cancelled=" + this.isCancelled() + ", cursor=" + this.getCursor() + ", suggestions=" + String.valueOf(this.getSuggestions()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof TabCompleteEvent)) {
         return false;
      } else {
         TabCompleteEvent other = (TabCompleteEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else if (this.isCancelled() != other.isCancelled()) {
            return false;
         } else {
            Object this$cursor = this.getCursor();
            Object other$cursor = other.getCursor();
            if (this$cursor == null) {
               if (other$cursor != null) {
                  return false;
               }
            } else if (!this$cursor.equals(other$cursor)) {
               return false;
            }

            Object this$suggestions = this.getSuggestions();
            Object other$suggestions = other.getSuggestions();
            if (this$suggestions == null) {
               if (other$suggestions != null) {
                  return false;
               }
            } else if (!this$suggestions.equals(other$suggestions)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof TabCompleteEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      result = result * 59 + (this.isCancelled() ? 79 : 97);
      Object $cursor = this.getCursor();
      result = result * 59 + ($cursor == null ? 43 : $cursor.hashCode());
      Object $suggestions = this.getSuggestions();
      result = result * 59 + ($suggestions == null ? 43 : $suggestions.hashCode());
      return result;
   }
}
