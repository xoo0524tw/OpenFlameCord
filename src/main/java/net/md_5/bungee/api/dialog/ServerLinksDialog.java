package net.md_5.bungee.api.dialog;

import com.google.common.base.Preconditions;
import com.google.gson.annotations.SerializedName;
import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.dialog.action.ActionButton;

public final class ServerLinksDialog implements Dialog {
   private @NonNull DialogBase base;
   @SerializedName("action")
   private ActionButton action;
   @SerializedName("exit_action")
   private ActionButton exitAction;
   private Integer columns;
   @SerializedName("button_width")
   private Integer buttonWidth;

   public ServerLinksDialog(@NonNull DialogBase base) {
      this(base, (ActionButton)null, (Integer)null, (Integer)null);
      if (base == null) {
         throw new NullPointerException("base is marked non-null but is null");
      }
   }

   public ServerLinksDialog(@NonNull DialogBase base, ActionButton action, Integer columns, Integer buttonWidth) {
      if (base == null) {
         throw new NullPointerException("base is marked non-null but is null");
      } else {
         this.base = base;
         this.action = action;
         this.columns(columns);
         this.buttonWidth(buttonWidth);
      }
   }

   public ServerLinksDialog columns(Integer columns) {
      Preconditions.checkArgument(columns == null || columns > 0, "At least one column is required");
      this.columns = columns;
      return this;
   }

   public ServerLinksDialog buttonWidth(Integer buttonWidth) {
      Preconditions.checkArgument(buttonWidth == null || buttonWidth >= 1 && buttonWidth <= 1024, "buttonWidth must be between 1 and 1024");
      this.buttonWidth = buttonWidth;
      return this;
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
   public ServerLinksDialog action(ActionButton action) {
      this.action = action;
      return this;
   }

   @Generated
   public ServerLinksDialog exitAction(ActionButton exitAction) {
      this.exitAction = exitAction;
      return this;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getBase());
      return "ServerLinksDialog(base=" + var10000 + ", action=" + String.valueOf(this.action()) + ", exitAction=" + String.valueOf(this.exitAction()) + ", columns=" + this.columns() + ", buttonWidth=" + this.buttonWidth() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ServerLinksDialog)) {
         return false;
      } else {
         ServerLinksDialog other = (ServerLinksDialog)o;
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

         Object this$action = this.action();
         Object other$action = other.action();
         if (this$action == null) {
            if (other$action != null) {
               return false;
            }
         } else if (!this$action.equals(other$action)) {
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
      Object $action = this.action();
      result = result * 59 + ($action == null ? 43 : $action.hashCode());
      Object $exitAction = this.exitAction();
      result = result * 59 + ($exitAction == null ? 43 : $exitAction.hashCode());
      return result;
   }
}
