package net.md_5.bungee.api.dialog;

import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.dialog.action.ActionButton;

public final class ConfirmationDialog implements Dialog {
   private @NonNull DialogBase base;
   private ActionButton yes;
   private ActionButton no;

   public ConfirmationDialog(@NonNull DialogBase base) {
      this(base, (ActionButton)null, (ActionButton)null);
      if (base == null) {
         throw new NullPointerException("base is marked non-null but is null");
      }
   }

   @Generated
   public @NonNull DialogBase getBase() {
      return this.base;
   }

   @Generated
   public ActionButton yes() {
      return this.yes;
   }

   @Generated
   public ActionButton no() {
      return this.no;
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
   public ConfirmationDialog yes(ActionButton yes) {
      this.yes = yes;
      return this;
   }

   @Generated
   public ConfirmationDialog no(ActionButton no) {
      this.no = no;
      return this;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getBase());
      return "ConfirmationDialog(base=" + var10000 + ", yes=" + String.valueOf(this.yes()) + ", no=" + String.valueOf(this.no()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ConfirmationDialog)) {
         return false;
      } else {
         ConfirmationDialog other = (ConfirmationDialog)o;
         Object this$base = this.getBase();
         Object other$base = other.getBase();
         if (this$base == null) {
            if (other$base != null) {
               return false;
            }
         } else if (!this$base.equals(other$base)) {
            return false;
         }

         Object this$yes = this.yes();
         Object other$yes = other.yes();
         if (this$yes == null) {
            if (other$yes != null) {
               return false;
            }
         } else if (!this$yes.equals(other$yes)) {
            return false;
         }

         Object this$no = this.no();
         Object other$no = other.no();
         if (this$no == null) {
            if (other$no != null) {
               return false;
            }
         } else if (!this$no.equals(other$no)) {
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
      Object $yes = this.yes();
      result = result * 59 + ($yes == null ? 43 : $yes.hashCode());
      Object $no = this.no();
      result = result * 59 + ($no == null ? 43 : $no.hashCode());
      return result;
   }

   @Generated
   public ConfirmationDialog(@NonNull DialogBase base, ActionButton yes, ActionButton no) {
      if (base == null) {
         throw new NullPointerException("base is marked non-null but is null");
      } else {
         this.base = base;
         this.yes = yes;
         this.no = no;
      }
   }
}
