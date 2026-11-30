package net.md_5.bungee.api.dialog.chat;

import lombok.Generated;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.dialog.Dialog;

public class ShowDialogClickEvent extends ClickEvent {
   private String reference;
   private Dialog dialog;

   public ShowDialogClickEvent(String reference) {
      this(reference, (Dialog)null);
   }

   public ShowDialogClickEvent(Dialog dialog) {
      this((String)null, dialog);
   }

   private ShowDialogClickEvent(String reference, Dialog dialog) {
      super(ClickEvent.Action.SHOW_DIALOG, (String)null);
      this.reference = reference;
      this.dialog = dialog;
   }

   @Generated
   public String getReference() {
      return this.reference;
   }

   @Generated
   public Dialog getDialog() {
      return this.dialog;
   }

   @Generated
   public void setReference(String reference) {
      this.reference = reference;
   }

   @Generated
   public void setDialog(Dialog dialog) {
      this.dialog = dialog;
   }

   @Generated
   public String toString() {
      String var10000 = this.getReference();
      return "ShowDialogClickEvent(reference=" + var10000 + ", dialog=" + String.valueOf(this.getDialog()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ShowDialogClickEvent)) {
         return false;
      } else {
         ShowDialogClickEvent other = (ShowDialogClickEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$reference = this.getReference();
            Object other$reference = other.getReference();
            if (this$reference == null) {
               if (other$reference != null) {
                  return false;
               }
            } else if (!this$reference.equals(other$reference)) {
               return false;
            }

            Object this$dialog = this.getDialog();
            Object other$dialog = other.getDialog();
            if (this$dialog == null) {
               if (other$dialog != null) {
                  return false;
               }
            } else if (!this$dialog.equals(other$dialog)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ShowDialogClickEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $reference = this.getReference();
      result = result * 59 + ($reference == null ? 43 : $reference.hashCode());
      Object $dialog = this.getDialog();
      result = result * 59 + ($dialog == null ? 43 : $dialog.hashCode());
      return result;
   }
}
