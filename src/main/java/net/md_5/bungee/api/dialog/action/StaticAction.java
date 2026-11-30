package net.md_5.bungee.api.dialog.action;

import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.chat.ClickEvent;

public class StaticAction implements Action {
   private @NonNull ClickEvent clickEvent;

   @Generated
   public StaticAction(@NonNull ClickEvent clickEvent) {
      if (clickEvent == null) {
         throw new NullPointerException("clickEvent is marked non-null but is null");
      } else {
         this.clickEvent = clickEvent;
      }
   }

   @Generated
   public @NonNull ClickEvent clickEvent() {
      return this.clickEvent;
   }

   @Generated
   public StaticAction clickEvent(@NonNull ClickEvent clickEvent) {
      if (clickEvent == null) {
         throw new NullPointerException("clickEvent is marked non-null but is null");
      } else {
         this.clickEvent = clickEvent;
         return this;
      }
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof StaticAction)) {
         return false;
      } else {
         StaticAction other = (StaticAction)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$clickEvent = this.clickEvent();
            Object other$clickEvent = other.clickEvent();
            if (this$clickEvent == null) {
               if (other$clickEvent != null) {
                  return false;
               }
            } else if (!this$clickEvent.equals(other$clickEvent)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof StaticAction;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $clickEvent = this.clickEvent();
      result = result * 59 + ($clickEvent == null ? 43 : $clickEvent.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "StaticAction(super=" + var10000 + ", clickEvent=" + String.valueOf(this.clickEvent()) + ")";
   }
}
