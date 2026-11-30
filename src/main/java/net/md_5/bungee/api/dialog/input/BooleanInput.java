package net.md_5.bungee.api.dialog.input;

import com.google.gson.annotations.SerializedName;
import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.chat.BaseComponent;

public class BooleanInput extends DialogInput {
   private @NonNull BaseComponent label;
   private Boolean initial;
   @SerializedName("on_true")
   private String onTrue;
   @SerializedName("on_false")
   private String onFalse;

   public BooleanInput(@NonNull String key, @NonNull BaseComponent label) {
      this(key, label, (Boolean)null, "true", "false");
      if (key == null) {
         throw new NullPointerException("key is marked non-null but is null");
      } else if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      }
   }

   public BooleanInput(@NonNull String key, @NonNull BaseComponent label, Boolean initial, String onTrue, String onFalse) {
      super("minecraft:boolean", key);
      if (key == null) {
         throw new NullPointerException("key is marked non-null but is null");
      } else if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      } else {
         this.label = label;
         this.initial = initial;
         this.onTrue = onTrue;
         this.onFalse = onFalse;
      }
   }

   @Generated
   public @NonNull BaseComponent label() {
      return this.label;
   }

   @Generated
   public Boolean initial() {
      return this.initial;
   }

   @Generated
   public String onTrue() {
      return this.onTrue;
   }

   @Generated
   public String onFalse() {
      return this.onFalse;
   }

   @Generated
   public BooleanInput label(@NonNull BaseComponent label) {
      if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      } else {
         this.label = label;
         return this;
      }
   }

   @Generated
   public BooleanInput initial(Boolean initial) {
      this.initial = initial;
      return this;
   }

   @Generated
   public BooleanInput onTrue(String onTrue) {
      this.onTrue = onTrue;
      return this;
   }

   @Generated
   public BooleanInput onFalse(String onFalse) {
      this.onFalse = onFalse;
      return this;
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "BooleanInput(super=" + var10000 + ", label=" + String.valueOf(this.label()) + ", initial=" + this.initial() + ", onTrue=" + this.onTrue() + ", onFalse=" + this.onFalse() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof BooleanInput)) {
         return false;
      } else {
         BooleanInput other = (BooleanInput)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else {
            Object this$initial = this.initial();
            Object other$initial = other.initial();
            if (this$initial == null) {
               if (other$initial != null) {
                  return false;
               }
            } else if (!this$initial.equals(other$initial)) {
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

            Object this$onTrue = this.onTrue();
            Object other$onTrue = other.onTrue();
            if (this$onTrue == null) {
               if (other$onTrue != null) {
                  return false;
               }
            } else if (!this$onTrue.equals(other$onTrue)) {
               return false;
            }

            Object this$onFalse = this.onFalse();
            Object other$onFalse = other.onFalse();
            if (this$onFalse == null) {
               if (other$onFalse != null) {
                  return false;
               }
            } else if (!this$onFalse.equals(other$onFalse)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof BooleanInput;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      Object $initial = this.initial();
      result = result * 59 + ($initial == null ? 43 : $initial.hashCode());
      Object $label = this.label();
      result = result * 59 + ($label == null ? 43 : $label.hashCode());
      Object $onTrue = this.onTrue();
      result = result * 59 + ($onTrue == null ? 43 : $onTrue.hashCode());
      Object $onFalse = this.onFalse();
      result = result * 59 + ($onFalse == null ? 43 : $onFalse.hashCode());
      return result;
   }
}
