package net.md_5.bungee.api.dialog;

import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.dialog.action.ActionButton;

public final class NoticeDialog implements Dialog {
   private @NonNull DialogBase base;
   private ActionButton action;

   public NoticeDialog(DialogBase base) {
      this(base, (ActionButton)null);
   }

   @Generated
   public @NonNull DialogBase getBase() {
      return this.base;
   }

   @Generated
   public ActionButton action() {
      return this.action;
   }

   @Generated
   public void setBase(@NonNull DialogBase base) {
      if (base == null) {
         throw new NullPointerException("base is marked non-null but is null");
      } else {
         this.base = base;
      }
   }

   @Generated
   public NoticeDialog action(ActionButton action) {
      this.action = action;
      return this;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getBase());
      return "NoticeDialog(base=" + var10000 + ", action=" + String.valueOf(this.action()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof NoticeDialog)) {
         return false;
      } else {
         NoticeDialog other = (NoticeDialog)o;
         Object this$base = this.getBase();
         Object other$base = other.getBase();
         if (this$base == null) {
            if (other$base != null) {
               return false;
            }
         } else if (!this$base.equals(other$base)) {
            return false;
         }

         Object this$action = this.action();
         Object other$action = other.action();
         if (this$action == null) {
            if (other$action != null) {
               return false;
            }
         } else if (!this$action.equals(other$action)) {
            return false;
         }

         return true;
      }
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $base = this.getBase();
      result = result * 59 + ($base == null ? 43 : $base.hashCode());
      Object $action = this.action();
      result = result * 59 + ($action == null ? 43 : $action.hashCode());
      return result;
   }

   @Generated
   public NoticeDialog(@NonNull DialogBase base, ActionButton action) {
      if (base == null) {
         throw new NullPointerException("base is marked non-null but is null");
      } else {
         this.base = base;
         this.action = action;
      }
   }
}
