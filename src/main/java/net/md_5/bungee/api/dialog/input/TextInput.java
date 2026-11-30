package net.md_5.bungee.api.dialog.input;

import com.google.common.base.Preconditions;
import com.google.gson.annotations.SerializedName;
import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.chat.BaseComponent;

public class TextInput extends DialogInput {
   private Integer width;
   private @NonNull BaseComponent label;
   @SerializedName("label_visible")
   private Boolean labelVisible;
   private String initial;
   @SerializedName("max_length")
   private Integer maxLength;
   private Multiline multiline;

   public TextInput(@NonNull String key, @NonNull BaseComponent label) {
      this(key, (Integer)null, label, (Boolean)null, (String)null, (Integer)null, (Multiline)null);
      if (key == null) {
         throw new NullPointerException("key is marked non-null but is null");
      } else if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      }
   }

   public TextInput(@NonNull String key, Integer width, @NonNull BaseComponent label, Boolean labelVisible, String initial, Integer maxLength) {
      this(key, width, label, labelVisible, initial, maxLength, (Multiline)null);
      if (key == null) {
         throw new NullPointerException("key is marked non-null but is null");
      } else if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      }
   }

   public TextInput(@NonNull String key, Integer width, @NonNull BaseComponent label, Boolean labelVisible, String initial, Integer maxLength, Multiline multiline) {
      super("minecraft:text", key);
      if (key == null) {
         throw new NullPointerException("key is marked non-null but is null");
      } else if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      } else {
         this.width(width);
         this.label = label;
         this.labelVisible = labelVisible;
         this.initial = initial;
         this.maxLength = maxLength;
         this.multiline = multiline;
      }
   }

   public TextInput width(Integer width) {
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
   public String initial() {
      return this.initial;
   }

   @Generated
   public Integer maxLength() {
      return this.maxLength;
   }

   @Generated
   public Multiline multiline() {
      return this.multiline;
   }

   @Generated
   public TextInput label(@NonNull BaseComponent label) {
      if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      } else {
         this.label = label;
         return this;
      }
   }

   @Generated
   public TextInput labelVisible(Boolean labelVisible) {
      this.labelVisible = labelVisible;
      return this;
   }

   @Generated
   public TextInput initial(String initial) {
      this.initial = initial;
      return this;
   }

   @Generated
   public TextInput maxLength(Integer maxLength) {
      this.maxLength = maxLength;
      return this;
   }

   @Generated
   public TextInput multiline(Multiline multiline) {
      this.multiline = multiline;
      return this;
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "TextInput(super=" + var10000 + ", width=" + this.width() + ", label=" + String.valueOf(this.label()) + ", labelVisible=" + this.labelVisible() + ", initial=" + this.initial() + ", maxLength=" + this.maxLength() + ", multiline=" + String.valueOf(this.multiline()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof TextInput)) {
         return false;
      } else {
         TextInput other = (TextInput)o;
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

            Object this$maxLength = this.maxLength();
            Object other$maxLength = other.maxLength();
            if (this$maxLength == null) {
               if (other$maxLength != null) {
                  return false;
               }
            } else if (!this$maxLength.equals(other$maxLength)) {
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

            Object this$initial = this.initial();
            Object other$initial = other.initial();
            if (this$initial == null) {
               if (other$initial != null) {
                  return false;
               }
            } else if (!this$initial.equals(other$initial)) {
               return false;
            }

            Object this$multiline = this.multiline();
            Object other$multiline = other.multiline();
            if (this$multiline == null) {
               if (other$multiline != null) {
                  return false;
               }
            } else if (!this$multiline.equals(other$multiline)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof TextInput;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      Object $width = this.width();
      result = result * 59 + ($width == null ? 43 : $width.hashCode());
      Object $labelVisible = this.labelVisible();
      result = result * 59 + ($labelVisible == null ? 43 : $labelVisible.hashCode());
      Object $maxLength = this.maxLength();
      result = result * 59 + ($maxLength == null ? 43 : $maxLength.hashCode());
      Object $label = this.label();
      result = result * 59 + ($label == null ? 43 : $label.hashCode());
      Object $initial = this.initial();
      result = result * 59 + ($initial == null ? 43 : $initial.hashCode());
      Object $multiline = this.multiline();
      result = result * 59 + ($multiline == null ? 43 : $multiline.hashCode());
      return result;
   }

   public static class Multiline {
      @SerializedName("max_lines")
      private Integer maxLines;
      private Integer height;

      public Multiline(Integer maxLines, Integer height) {
         this.height(height).maxLines(maxLines);
      }

      public Multiline height(Integer height) {
         Preconditions.checkArgument(height == null || height >= 1 && height <= 512, "height must null or be between 1 and 512");
         this.height = height;
         return this;
      }

      @Generated
      public Integer maxLines() {
         return this.maxLines;
      }

      @Generated
      public Integer height() {
         return this.height;
      }

      @Generated
      public Multiline maxLines(Integer maxLines) {
         this.maxLines = maxLines;
         return this;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof Multiline)) {
            return false;
         } else {
            Multiline other = (Multiline)o;
            if (!other.canEqual(this)) {
               return false;
            } else {
               Object this$maxLines = this.maxLines();
               Object other$maxLines = other.maxLines();
               if (this$maxLines == null) {
                  if (other$maxLines != null) {
                     return false;
                  }
               } else if (!this$maxLines.equals(other$maxLines)) {
                  return false;
               }

               Object this$height = this.height();
               Object other$height = other.height();
               if (this$height == null) {
                  if (other$height != null) {
                     return false;
                  }
               } else if (!this$height.equals(other$height)) {
                  return false;
               }

               return true;
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof Multiline;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         Object $maxLines = this.maxLines();
         result = result * 59 + ($maxLines == null ? 43 : $maxLines.hashCode());
         Object $height = this.height();
         result = result * 59 + ($height == null ? 43 : $height.hashCode());
         return result;
      }

      @Generated
      public String toString() {
         Integer var10000 = this.maxLines();
         return "TextInput.Multiline(maxLines=" + var10000 + ", height=" + this.height() + ")";
      }

      @Generated
      public Multiline() {
      }
   }
}
