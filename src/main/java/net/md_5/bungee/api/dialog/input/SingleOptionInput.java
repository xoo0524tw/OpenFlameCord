package net.md_5.bungee.api.dialog.input;

import com.google.common.base.Preconditions;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.List;
import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.chat.BaseComponent;

public class SingleOptionInput extends DialogInput {
   private Integer width;
   private @NonNull BaseComponent label;
   @SerializedName("label_visible")
   private Boolean labelVisible;
   private @NonNull List<InputOption> options;

   public SingleOptionInput(@NonNull String key, @NonNull BaseComponent label, InputOption... options) {
      this(key, (Integer)null, label, (Boolean)null, Arrays.asList(options));
      if (key == null) {
         throw new NullPointerException("key is marked non-null but is null");
      } else if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      } else if (options == null) {
         throw new NullPointerException("options is marked non-null but is null");
      }
   }

   public SingleOptionInput(@NonNull String key, Integer width, @NonNull BaseComponent label, Boolean labelVisible, @NonNull List<InputOption> options) {
      super("minecraft:single_option", key);
      if (key == null) {
         throw new NullPointerException("key is marked non-null but is null");
      } else if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      } else if (options == null) {
         throw new NullPointerException("options is marked non-null but is null");
      } else {
         Preconditions.checkArgument(!options.isEmpty(), "At least one option must be provided");
         this.width(width);
         this.label = label;
         this.labelVisible = labelVisible;
         this.options = options;
      }
   }

   public SingleOptionInput width(Integer width) {
      Preconditions.checkArgument(width == null || width >= 1 && width <= 1024, "width must be between 1 and 1024");
      this.width = width;
      return this;
   }

   @Generated
   public Integer width() {
      return this.width;
   }

   @Generated
   public @NonNull BaseComponent label() {
      return this.label;
   }

   @Generated
   public Boolean labelVisible() {
      return this.labelVisible;
   }

   @Generated
   public @NonNull List<InputOption> options() {
      return this.options;
   }

   @Generated
   public SingleOptionInput label(@NonNull BaseComponent label) {
      if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      } else {
         this.label = label;
         return this;
      }
   }

   @Generated
   public SingleOptionInput labelVisible(Boolean labelVisible) {
      this.labelVisible = labelVisible;
      return this;
   }

   @Generated
   public SingleOptionInput options(@NonNull List<InputOption> options) {
      if (options == null) {
         throw new NullPointerException("options is marked non-null but is null");
      } else {
         this.options = options;
         return this;
      }
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "SingleOptionInput(super=" + var10000 + ", width=" + this.width() + ", label=" + String.valueOf(this.label()) + ", labelVisible=" + this.labelVisible() + ", options=" + String.valueOf(this.options()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof SingleOptionInput)) {
         return false;
      } else {
         SingleOptionInput other = (SingleOptionInput)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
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

            Object this$labelVisible = this.labelVisible();
            Object other$labelVisible = other.labelVisible();
            if (this$labelVisible == null) {
               if (other$labelVisible != null) {
                  return false;
               }
            } else if (!this$labelVisible.equals(other$labelVisible)) {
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

            Object this$options = this.options();
            Object other$options = other.options();
            if (this$options == null) {
               if (other$options != null) {
                  return false;
               }
            } else if (!this$options.equals(other$options)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof SingleOptionInput;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      Object $width = this.width();
      result = result * 59 + ($width == null ? 43 : $width.hashCode());
      Object $labelVisible = this.labelVisible();
      result = result * 59 + ($labelVisible == null ? 43 : $labelVisible.hashCode());
      Object $label = this.label();
      result = result * 59 + ($label == null ? 43 : $label.hashCode());
      Object $options = this.options();
      result = result * 59 + ($options == null ? 43 : $options.hashCode());
      return result;
   }
}
