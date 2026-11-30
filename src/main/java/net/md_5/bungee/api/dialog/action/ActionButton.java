package net.md_5.bungee.api.dialog.action;

import com.google.common.base.Preconditions;
import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.chat.BaseComponent;

public class ActionButton {
   private @NonNull BaseComponent label;
   private BaseComponent tooltip;
   private Integer width;
   private @NonNull Action action;

   public ActionButton(@NonNull BaseComponent label, BaseComponent tooltip, Integer width, @NonNull Action action) {
      if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      } else if (action == null) {
         throw new NullPointerException("action is marked non-null but is null");
      } else {
         this.label = label;
         this.tooltip = tooltip;
         this.setWidth(width);
         this.action = action;
      }
   }

   public ActionButton(@NonNull BaseComponent label, @NonNull Action action) {
      this(label, (BaseComponent)null, (Integer)null, action);
      if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      } else if (action == null) {
         throw new NullPointerException("action is marked non-null but is null");
      }
   }

   public void setWidth(Integer width) {
      Preconditions.checkArgument(width == null || width >= 1 && width <= 1024, "width must be between 1 and 1024");
      this.width = width;
   }

   @Generated
   public @NonNull BaseComponent label() {
      return this.label;
   }

   @Generated
   public BaseComponent tooltip() {
      return this.tooltip;
   }

   @Generated
   public Integer width() {
      return this.width;
   }

   @Generated
   public @NonNull Action action() {
      return this.action;
   }

   @Generated
   public ActionButton label(@NonNull BaseComponent label) {
      if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      } else {
         this.label = label;
         return this;
      }
   }

   @Generated
   public ActionButton tooltip(BaseComponent tooltip) {
      this.tooltip = tooltip;
      return this;
   }

   @Generated
   public ActionButton width(Integer width) {
      this.width = width;
      return this;
   }

   @Generated
   public ActionButton action(@NonNull Action action) {
      if (action == null) {
         throw new NullPointerException("action is marked non-null but is null");
      } else {
         this.action = action;
         return this;
      }
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ActionButton)) {
         return false;
      } else {
         ActionButton other = (ActionButton)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$width = this.width();
            Object other$width = other.width();
            if (this$width == null) {
               if (other$width != null) {
                  return false;
               }
            } else if (!this$width.equals(other$width)) {
               return false;
            }

            Object this$label = this.label();
            Object other$label = other.label();
            if (this$label == null) {
               if (other$label != null) {
                  return false;
               }
            } else if (!this$label.equals(other$label)) {
               return false;
            }

            Object this$tooltip = this.tooltip();
            Object other$tooltip = other.tooltip();
            if (this$tooltip == null) {
               if (other$tooltip != null) {
                  return false;
               }
            } else if (!this$tooltip.equals(other$tooltip)) {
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
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ActionButton;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $width = this.width();
      result = result * 59 + ($width == null ? 43 : $width.hashCode());
      Object $label = this.label();
      result = result * 59 + ($label == null ? 43 : $label.hashCode());
      Object $tooltip = this.tooltip();
      result = result * 59 + ($tooltip == null ? 43 : $tooltip.hashCode());
      Object $action = this.action();
      result = result * 59 + ($action == null ? 43 : $action.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.label());
      return "ActionButton(label=" + var10000 + ", tooltip=" + String.valueOf(this.tooltip()) + ", width=" + this.width() + ", action=" + String.valueOf(this.action()) + ")";
   }
}
