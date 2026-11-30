package net.md_5.bungee.api.dialog;

import com.google.common.base.Preconditions;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.List;
import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.dialog.action.ActionButton;

public final class MultiActionDialog implements Dialog {
   private @NonNull DialogBase base;
   private @NonNull List<ActionButton> actions;
   private Integer columns;
   @SerializedName("exit_action")
   private ActionButton exitAction;

   public MultiActionDialog(@NonNull DialogBase base, ActionButton... actions) {
      this(base, Arrays.asList(actions), (Integer)null, (ActionButton)null);
      if (base == null) {
         throw new NullPointerException("base is marked non-null but is null");
      } else if (actions == null) {
         throw new NullPointerException("actions is marked non-null but is null");
      }
   }

   public MultiActionDialog(@NonNull DialogBase base, @NonNull List<ActionButton> actions, Integer columns, ActionButton exitAction) {
      if (base == null) {
         throw new NullPointerException("base is marked non-null but is null");
      } else if (actions == null) {
         throw new NullPointerException("actions is marked non-null but is null");
      } else {
         Preconditions.checkArgument(!actions.isEmpty(), "At least one action must be provided");
         this.base = base;
         this.actions = actions;
         this.columns(columns);
         this.exitAction = exitAction;
      }
   }

   public MultiActionDialog columns(Integer columns) {
      Preconditions.checkArgument(columns == null || columns > 0, "At least one column is required");
      this.columns = columns;
      return this;
   }

   @Generated
   public @NonNull DialogBase getBase() {
      return this.base;
   }

   @Generated
   public @NonNull List<ActionButton> actions() {
      return this.actions;
   }

   @Generated
   public Integer columns() {
      return this.columns;
   }

   @Generated
   public ActionButton exitAction() {
      return this.exitAction;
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
   public MultiActionDialog actions(@NonNull List<ActionButton> actions) {
      if (actions == null) {
         throw new NullPointerException("actions is marked non-null but is null");
      } else {
         this.actions = actions;
         return this;
      }
   }

   @Generated
   public MultiActionDialog exitAction(ActionButton exitAction) {
      this.exitAction = exitAction;
      return this;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getBase());
      return "MultiActionDialog(base=" + var10000 + ", actions=" + String.valueOf(this.actions()) + ", columns=" + this.columns() + ", exitAction=" + String.valueOf(this.exitAction()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof MultiActionDialog)) {
         return false;
      } else {
         MultiActionDialog other = (MultiActionDialog)o;
         Object this$columns = this.columns();
         Object other$columns = other.columns();
         if (this$columns == null) {
            if (other$columns != null) {
               return false;
            }
         } else if (!this$columns.equals(other$columns)) {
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

         Object this$actions = this.actions();
         Object other$actions = other.actions();
         if (this$actions == null) {
            if (other$actions != null) {
               return false;
            }
         } else if (!this$actions.equals(other$actions)) {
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
      Object $base = this.getBase();
      result = result * 59 + ($base == null ? 43 : $base.hashCode());
      Object $actions = this.actions();
      result = result * 59 + ($actions == null ? 43 : $actions.hashCode());
      Object $exitAction = this.exitAction();
      result = result * 59 + ($exitAction == null ? 43 : $exitAction.hashCode());
      return result;
   }
}
