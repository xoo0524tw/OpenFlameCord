package net.md_5.bungee.api.dialog.input;

import com.google.common.base.Preconditions;
import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.chat.BaseComponent;

public class NumberRangeInput extends DialogInput {
   private Integer width;
   private @NonNull BaseComponent label;
   private String labelFormat;
   private float start;
   private float end;
   private Float step;
   private Float initial;

   public NumberRangeInput(@NonNull String key, @NonNull BaseComponent label, float start, float end) {
      this(key, (Integer)null, label, "options.generic_value", start, end, (Float)null, (Float)null);
      if (key == null) {
         throw new NullPointerException("key is marked non-null but is null");
      } else if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      }
   }

   public NumberRangeInput(@NonNull String key, @NonNull BaseComponent label, float start, float end, Float step) {
      this(key, (Integer)null, label, "options.generic_value", start, end, step, (Float)null);
      if (key == null) {
         throw new NullPointerException("key is marked non-null but is null");
      } else if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      }
   }

   public NumberRangeInput(@NonNull String key, @NonNull BaseComponent label, float start, float end, Float step, Float initial) {
      this(key, (Integer)null, label, "options.generic_value", start, end, step, initial);
      if (key == null) {
         throw new NullPointerException("key is marked non-null but is null");
      } else if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      }
   }

   public NumberRangeInput(@NonNull String key, Integer width, @NonNull BaseComponent label, String labelFormat, float start, float end, Float step, Float initial) {
      super("minecraft:number_range", key);
      if (key == null) {
         throw new NullPointerException("key is marked non-null but is null");
      } else if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      } else {
         this.width(width);
         this.label = label;
         this.labelFormat = labelFormat;
         this.start = start;
         this.end = end;
         this.step(step);
         this.initial(initial);
      }
   }

   public NumberRangeInput width(Integer width) {
      Preconditions.checkArgument(width == null || width >= 1 && width <= 1024, "with must be between 1 and 1024");
      this.width = width;
      return this;
   }

   public NumberRangeInput step(Float step) {
      Preconditions.checkArgument(step == null || step > 0.0F, "step must be null or greater than zero");
      this.step = step;
      return this;
   }

   public NumberRangeInput initial(Float initial) {
      float min = Math.min(this.start, this.end);
      float max = Math.max(this.start, this.end);
      Preconditions.checkArgument(initial == null || initial >= min && initial <= max, "initial must be null or between start and end");
      this.initial = initial;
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
   public String labelFormat() {
      return this.labelFormat;
   }

   @Generated
   public float start() {
      return this.start;
   }

   @Generated
   public float end() {
      return this.end;
   }

   @Generated
   public Float step() {
      return this.step;
   }

   @Generated
   public Float initial() {
      return this.initial;
   }

   @Generated
   public NumberRangeInput label(@NonNull BaseComponent label) {
      if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      } else {
         this.label = label;
         return this;
      }
   }

   @Generated
   public NumberRangeInput labelFormat(String labelFormat) {
      this.labelFormat = labelFormat;
      return this;
   }

   @Generated
   public NumberRangeInput start(float start) {
      this.start = start;
      return this;
   }

   @Generated
   public NumberRangeInput end(float end) {
      this.end = end;
      return this;
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "NumberRangeInput(super=" + var10000 + ", width=" + this.width() + ", label=" + String.valueOf(this.label()) + ", labelFormat=" + this.labelFormat() + ", start=" + this.start() + ", end=" + this.end() + ", step=" + this.step() + ", initial=" + this.initial() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof NumberRangeInput)) {
         return false;
      } else {
         NumberRangeInput other = (NumberRangeInput)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else if (Float.compare(this.start(), other.start()) != 0) {
            return false;
         } else if (Float.compare(this.end(), other.end()) != 0) {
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

            Object this$step = this.step();
            Object other$step = other.step();
            if (this$step == null) {
               if (other$step != null) {
                  return false;
               }
            } else if (!this$step.equals(other$step)) {
               return false;
            }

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

            Object this$labelFormat = this.labelFormat();
            Object other$labelFormat = other.labelFormat();
            if (this$labelFormat == null) {
               if (other$labelFormat != null) {
                  return false;
               }
            } else if (!this$labelFormat.equals(other$labelFormat)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof NumberRangeInput;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      result = result * 59 + Float.floatToIntBits(this.start());
      result = result * 59 + Float.floatToIntBits(this.end());
      Object $width = this.width();
      result = result * 59 + ($width == null ? 43 : $width.hashCode());
      Object $step = this.step();
      result = result * 59 + ($step == null ? 43 : $step.hashCode());
      Object $initial = this.initial();
      result = result * 59 + ($initial == null ? 43 : $initial.hashCode());
      Object $label = this.label();
      result = result * 59 + ($label == null ? 43 : $label.hashCode());
      Object $labelFormat = this.labelFormat();
      result = result * 59 + ($labelFormat == null ? 43 : $labelFormat.hashCode());
      return result;
   }
}
