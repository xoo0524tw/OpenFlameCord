package net.md_5.bungee.api.dialog;

import com.google.common.base.Preconditions;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.List;
import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.dialog.action.ActionButton;

public final class DialogListDialog implements Dialog {
   private @NonNull DialogBase base;
   private List<Dialog> dialogs;
   @SerializedName("exit_action")
   private ActionButton exitAction;
   private Integer columns;
   @SerializedName("button_width")
   private Integer buttonWidth;

   public DialogListDialog(@NonNull DialogBase base, Dialog... dialogs) {
      this(base, Arrays.asList(dialogs), (ActionButton)null, (Integer)null, (Integer)null);
      if (base == null) {
         throw new NullPointerException("base is marked non-null but is null");
      }
   }

   public DialogListDialog(@NonNull DialogBase base, List<Dialog> dialogs, ActionButton exitAction, Integer columns, Integer buttonWidth) {
      if (base == null) {
         throw new NullPointerException("base is marked non-null but is null");
      } else {
         this.base = base;
         this.dialogs = dialogs;
         this.exitAction = exitAction;
         this.columns(columns);
         this.buttonWidth(buttonWidth);
      }
   }

   public DialogListDialog columns(Integer columns) {
      Preconditions.checkArgument(columns == null || columns > 0, "At least one column is required");
      this.columns = columns;
      return this;
   }

   public DialogListDialog buttonWidth(Integer buttonWidth) {
      Preconditions.checkArgument(buttonWidth == null || buttonWidth >= 1 && buttonWidth <= 1024, "buttonWidth must be between 1 and 1024");
      this.buttonWidth = buttonWidth;
      return this;
   }

   @Generated
   public @NonNull DialogBase getBase() {
      return this.base;
   }

   @Generated
   public List<Dialog> dialogs() {
      return this.dialogs;
   }

   @Generated
   public ActionButton exitAction() {
      return this.exitAction;
   }

   @Generated
   public Integer columns() {
      return this.columns;
   }

   @Generated
   public Integer buttonWidth() {
      return this.buttonWidth;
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
   public DialogListDialog dialogs(List<Dialog> dialogs) {
      this.dialogs = dialogs;
      return this;
   }

   @Generated
   public DialogListDialog exitAction(ActionButton exitAction) {
      this.exitAction = exitAction;
      return this;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getBase());
      return "DialogListDialog(base=" + var10000 + ", dialogs=" + String.valueOf(this.dialogs()) + ", exitAction=" + String.valueOf(this.exitAction()) + ", columns=" + this.columns() + ", buttonWidth=" + this.buttonWidth() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof DialogListDialog)) {
         return false;
      } else {
         DialogListDialog other = (DialogListDialog)o;
         Object this$columns = this.columns();
         Object other$columns = other.columns();
         if (this$columns == null) {
            if (other$columns != null) {
               return false;
            }
         } else if (!this$columns.equals(other$columns)) {
            return false;
         }

         Object this$buttonWidth = this.buttonWidth();
         Object other$buttonWidth = other.buttonWidth();
         if (this$buttonWidth == null) {
            if (other$buttonWidth != null) {
               return false;
            }
         } else if (!this$buttonWidth.equals(other$buttonWidth)) {
            return false;
         }

         Object this$base = this.getBase();
         Object other$base = other.getBase();
         if (this$base == null) {
            if (other$base != null) {
               return false;
            }
         } else if (!this$base.equals(other$base)) {
            return false;
         }

         Object this$dialogs = this.dialogs();
         Object other$dialogs = other.dialogs();
         if (this$dialogs == null) {
            if (other$dialogs != null) {
               return false;
            }
         } else if (!this$dialogs.equals(other$dialogs)) {
            return false;
         }

         Object this$exitAction = this.exitAction();
         Object other$exitAction = other.exitAction();
         if (this$exitAction == null) {
            if (other$exitAction != null) {
               return false;
            }
         } else if (!this$exitAction.equals(other$exitAction)) {
            return false;
         }

         return true;
      }
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $columns = this.columns();
      result = result * 59 + ($columns == null ? 43 : $columns.hashCode());
      Object $buttonWidth = this.buttonWidth();
      result = result * 59 + ($buttonWidth == null ? 43 : $buttonWidth.hashCode());
      Object $base = this.getBase();
      result = result * 59 + ($base == null ? 43 : $base.hashCode());
      Object $dialogs = this.dialogs();
      result = result * 59 + ($dialogs == null ? 43 : $dialogs.hashCode());
      Object $exitAction = this.exitAction();
      result = result * 59 + ($exitAction == null ? 43 : $exitAction.hashCode());
      return result;
   }
}
