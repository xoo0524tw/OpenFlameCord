package net.md_5.bungee.api.chat;

import java.awt.Color;
import lombok.Generated;
import net.md_5.bungee.api.ChatColor;

public final class ComponentStyle implements Cloneable {
   private ChatColor color;
   private Color shadowColor;
   private String font;
   private Boolean bold;
   private Boolean italic;
   private Boolean underlined;
   private Boolean strikethrough;
   private Boolean obfuscated;

   public ChatColor getColor() {
      return this.color;
   }

   public boolean hasColor() {
      return this.color != null;
   }

   public Color getShadowColor() {
      return this.shadowColor;
   }

   public boolean hasShadowColor() {
      return this.shadowColor != null;
   }

   public String getFont() {
      return this.font;
   }

   public boolean hasFont() {
      return this.font != null;
   }

   public boolean isBold() {
      return this.bold != null && this.bold;
   }

   public Boolean isBoldRaw() {
      return this.bold;
   }

   public boolean isItalic() {
      return this.italic != null && this.italic;
   }

   public Boolean isItalicRaw() {
      return this.italic;
   }

   public boolean isUnderlined() {
      return this.underlined != null && this.underlined;
   }

   public Boolean isUnderlinedRaw() {
      return this.underlined;
   }

   public boolean isStrikethrough() {
      return this.strikethrough != null && this.strikethrough;
   }

   public Boolean isStrikethroughRaw() {
      return this.strikethrough;
   }

   public boolean isObfuscated() {
      return this.obfuscated != null && this.obfuscated;
   }

   public Boolean isObfuscatedRaw() {
      return this.obfuscated;
   }

   public boolean isEmpty() {
      return this.color == null && this.shadowColor == null && this.font == null && this.bold == null && this.italic == null && this.underlined == null && this.strikethrough == null && this.obfuscated == null;
   }

   public ComponentStyle clone() {
      return new ComponentStyle(this.color, this.shadowColor, this.font, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated);
   }

   public static ComponentStyleBuilder builder() {
      return new ComponentStyleBuilder();
   }

   public static ComponentStyleBuilder builder(ComponentStyle other) {
      return (new ComponentStyleBuilder()).color(other.color).shadowColor(other.shadowColor).font(other.font).bold(other.bold).italic(other.italic).underlined(other.underlined).strikethrough(other.strikethrough).obfuscated(other.obfuscated);
   }

   @Generated
   public void setColor(ChatColor color) {
      this.color = color;
   }

   @Generated
   public void setShadowColor(Color shadowColor) {
      this.shadowColor = shadowColor;
   }

   @Generated
   public void setFont(String font) {
      this.font = font;
   }

   @Generated
   public void setBold(Boolean bold) {
      this.bold = bold;
   }

   @Generated
   public void setItalic(Boolean italic) {
      this.italic = italic;
   }

   @Generated
   public void setUnderlined(Boolean underlined) {
      this.underlined = underlined;
   }

   @Generated
   public void setStrikethrough(Boolean strikethrough) {
      this.strikethrough = strikethrough;
   }

   @Generated
   public void setObfuscated(Boolean obfuscated) {
      this.obfuscated = obfuscated;
   }

   @Generated
   public ComponentStyle(ChatColor color, Color shadowColor, String font, Boolean bold, Boolean italic, Boolean underlined, Boolean strikethrough, Boolean obfuscated) {
      this.color = color;
      this.shadowColor = shadowColor;
      this.font = font;
      this.bold = bold;
      this.italic = italic;
      this.underlined = underlined;
      this.strikethrough = strikethrough;
      this.obfuscated = obfuscated;
   }

   @Generated
   public ComponentStyle() {
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ComponentStyle)) {
         return false;
      } else {
         ComponentStyle other = (ComponentStyle)o;
         Object this$bold = this.bold;
         Object other$bold = other.bold;
         if (this$bold == null) {
            if (other$bold != null) {
               return false;
            }
         } else if (!this$bold.equals(other$bold)) {
            return false;
         }

         Object this$italic = this.italic;
         Object other$italic = other.italic;
         if (this$italic == null) {
            if (other$italic != null) {
               return false;
            }
         } else if (!this$italic.equals(other$italic)) {
            return false;
         }

         Object this$underlined = this.underlined;
         Object other$underlined = other.underlined;
         if (this$underlined == null) {
            if (other$underlined != null) {
               return false;
            }
         } else if (!this$underlined.equals(other$underlined)) {
            return false;
         }

         Object this$strikethrough = this.strikethrough;
         Object other$strikethrough = other.strikethrough;
         if (this$strikethrough == null) {
            if (other$strikethrough != null) {
               return false;
            }
         } else if (!this$strikethrough.equals(other$strikethrough)) {
            return false;
         }

         Object this$obfuscated = this.obfuscated;
         Object other$obfuscated = other.obfuscated;
         if (this$obfuscated == null) {
            if (other$obfuscated != null) {
               return false;
            }
         } else if (!this$obfuscated.equals(other$obfuscated)) {
            return false;
         }

         Object this$color = this.getColor();
         Object other$color = other.getColor();
         if (this$color == null) {
            if (other$color != null) {
               return false;
            }
         } else if (!this$color.equals(other$color)) {
            return false;
         }

         Object this$shadowColor = this.getShadowColor();
         Object other$shadowColor = other.getShadowColor();
         if (this$shadowColor == null) {
            if (other$shadowColor != null) {
               return false;
            }
         } else if (!this$shadowColor.equals(other$shadowColor)) {
            return false;
         }

         Object this$font = this.getFont();
         Object other$font = other.getFont();
         if (this$font == null) {
            if (other$font != null) {
               return false;
            }
         } else if (!this$font.equals(other$font)) {
            return false;
         }

         return true;
      }
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $bold = this.bold;
      result = result * 59 + ($bold == null ? 43 : $bold.hashCode());
      Object $italic = this.italic;
      result = result * 59 + ($italic == null ? 43 : $italic.hashCode());
      Object $underlined = this.underlined;
      result = result * 59 + ($underlined == null ? 43 : $underlined.hashCode());
      Object $strikethrough = this.strikethrough;
      result = result * 59 + ($strikethrough == null ? 43 : $strikethrough.hashCode());
      Object $obfuscated = this.obfuscated;
      result = result * 59 + ($obfuscated == null ? 43 : $obfuscated.hashCode());
      Object $color = this.getColor();
      result = result * 59 + ($color == null ? 43 : $color.hashCode());
      Object $shadowColor = this.getShadowColor();
      result = result * 59 + ($shadowColor == null ? 43 : $shadowColor.hashCode());
      Object $font = this.getFont();
      result = result * 59 + ($font == null ? 43 : $font.hashCode());
      return result;
   }
}
