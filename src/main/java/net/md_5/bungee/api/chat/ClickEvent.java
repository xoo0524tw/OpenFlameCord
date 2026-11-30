package net.md_5.bungee.api.chat;

import lombok.Generated;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public class ClickEvent {
   private final Action action;
   private final String value;

   @Generated
   public Action getAction() {
      return this.action;
   }

   @Generated
   public String getValue() {
      return this.value;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getAction());
      return "ClickEvent(action=" + var10000 + ", value=" + this.getValue() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ClickEvent)) {
         return false;
      } else {
         ClickEvent other = (ClickEvent)o;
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

            Object this$value = this.getValue();
            Object other$value = other.getValue();
            if (this$value == null) {
               if (other$value != null) {
                  return false;
               }
            } else if (!this$value.equals(other$value)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ClickEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $action = this.getAction();
      result = result * 59 + ($action == null ? 43 : $action.hashCode());
      Object $value = this.getValue();
      result = result * 59 + ($value == null ? 43 : $value.hashCode());
      return result;
   }

   @Generated
   public ClickEvent(Action action, String value) {
      this.action = action;
      this.value = value;
   }

   public static enum Action {
      OPEN_URL,
      OPEN_FILE,
      RUN_COMMAND,
      SUGGEST_COMMAND,
      CHANGE_PAGE,
      SHOW_DIALOG,
      COPY_TO_CLIPBOARD,
      CUSTOM;
   }
}
