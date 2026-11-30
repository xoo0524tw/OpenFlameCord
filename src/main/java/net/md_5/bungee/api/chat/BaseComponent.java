package net.md_5.bungee.api.chat;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.md_5.bungee.api.ChatColor;

public abstract class BaseComponent {
   BaseComponent parent;
   private ComponentStyle style = new ComponentStyle();
   private String insertion;
   private List<BaseComponent> extra;
   private ClickEvent clickEvent;
   private HoverEvent hoverEvent;
   private transient boolean reset;

   /** @deprecated */
   @Deprecated
   public BaseComponent() {
   }

   BaseComponent(BaseComponent old) {
      this.copyFormatting(old, ComponentBuilder.FormatRetention.ALL, true);
      if (old.getExtra() != null) {
         for(BaseComponent extra : old.getExtra()) {
            this.addExtra(extra.duplicate());
         }
      }

   }

   public void copyFormatting(BaseComponent component) {
      this.copyFormatting(component, ComponentBuilder.FormatRetention.ALL, true);
   }

   public void copyFormatting(BaseComponent component, boolean replace) {
      this.copyFormatting(component, ComponentBuilder.FormatRetention.ALL, replace);
   }

   public void copyFormatting(BaseComponent component, ComponentBuilder.FormatRetention retention, boolean replace) {
      if (retention == ComponentBuilder.FormatRetention.EVENTS || retention == ComponentBuilder.FormatRetention.ALL) {
         if (replace || this.clickEvent == null) {
            this.setClickEvent(component.getClickEvent());
         }

         if (replace || this.hoverEvent == null) {
            this.setHoverEvent(component.getHoverEvent());
         }
      }

      if (retention == ComponentBuilder.FormatRetention.FORMATTING || retention == ComponentBuilder.FormatRetention.ALL) {
         if (replace || !this.style.hasColor()) {
            this.setColor(component.getColorRaw());
         }

         if (replace || !this.style.hasShadowColor()) {
            this.setShadowColor(component.getShadowColorRaw());
         }

         if (replace || !this.style.hasFont()) {
            this.setFont(component.getFontRaw());
         }

         if (replace || this.style.isBoldRaw() == null) {
            this.setBold(component.isBoldRaw());
         }

         if (replace || this.style.isItalicRaw() == null) {
            this.setItalic(component.isItalicRaw());
         }

         if (replace || this.style.isUnderlinedRaw() == null) {
            this.setUnderlined(component.isUnderlinedRaw());
         }

         if (replace || this.style.isStrikethroughRaw() == null) {
            this.setStrikethrough(component.isStrikethroughRaw());
         }

         if (replace || this.style.isObfuscatedRaw() == null) {
            this.setObfuscated(component.isObfuscatedRaw());
         }

         if (replace || this.insertion == null) {
            this.setInsertion(component.getInsertion());
         }
      }

   }

   public void retain(ComponentBuilder.FormatRetention retention) {
      if (retention == ComponentBuilder.FormatRetention.FORMATTING || retention == ComponentBuilder.FormatRetention.NONE) {
         this.setClickEvent((ClickEvent)null);
         this.setHoverEvent((HoverEvent)null);
      }

      if (retention == ComponentBuilder.FormatRetention.EVENTS || retention == ComponentBuilder.FormatRetention.NONE) {
         this.setColor((ChatColor)null);
         this.setShadowColor((Color)null);
         this.setBold((Boolean)null);
         this.setItalic((Boolean)null);
         this.setUnderlined((Boolean)null);
         this.setStrikethrough((Boolean)null);
         this.setObfuscated((Boolean)null);
         this.setInsertion((String)null);
      }

   }

   public abstract BaseComponent duplicate();

   /** @deprecated */
   @Deprecated
   public BaseComponent duplicateWithoutFormatting() {
      BaseComponent component = this.duplicate();
      component.retain(ComponentBuilder.FormatRetention.NONE);
      return component;
   }

   public static String toLegacyText(BaseComponent... components) {
      StringBuilder builder = new StringBuilder();

      for(BaseComponent msg : components) {
         builder.append(msg.toLegacyText());
      }

      return builder.toString();
   }

   public static String toPlainText(BaseComponent... components) {
      StringBuilder builder = new StringBuilder();

      for(BaseComponent msg : components) {
         builder.append(msg.toPlainText());
      }

      return builder.toString();
   }

   public void setStyle(ComponentStyle style) {
      this.style = style != null ? style.clone() : new ComponentStyle();
   }

   public void setColor(ChatColor color) {
      this.style.setColor(color);
   }

   public ChatColor getColor() {
      if (!this.style.hasColor()) {
         return this.parent == null ? ChatColor.WHITE : this.parent.getColor();
      } else {
         return this.style.getColor();
      }
   }

   public ChatColor getColorRaw() {
      return this.style.getColor();
   }

   public void setShadowColor(Color color) {
      this.style.setShadowColor(color);
   }

   public Color getShadowColor() {
      if (!this.style.hasShadowColor()) {
         return this.parent == null ? null : this.parent.getShadowColor();
      } else {
         return this.style.getShadowColor();
      }
   }

   public Color getShadowColorRaw() {
      return this.style.getShadowColor();
   }

   public void setFont(String font) {
      this.style.setFont(font);
   }

   public String getFont() {
      if (!this.style.hasFont()) {
         return this.parent == null ? null : this.parent.getFont();
      } else {
         return this.style.getFont();
      }
   }

   public String getFontRaw() {
      return this.style.getFont();
   }

   public void setBold(Boolean bold) {
      this.style.setBold(bold);
   }

   public boolean isBold() {
      if (this.style.isBoldRaw() != null) {
         return this.style.isBold();
      } else {
         return this.parent != null && this.parent.isBold();
      }
   }

   public Boolean isBoldRaw() {
      return this.style.isBoldRaw();
   }

   public void setItalic(Boolean italic) {
      this.style.setItalic(italic);
   }

   public boolean isItalic() {
      if (this.style.isItalicRaw() != null) {
         return this.style.isItalic();
      } else {
         return this.parent != null && this.parent.isItalic();
      }
   }

   public Boolean isItalicRaw() {
      return this.style.isItalicRaw();
   }

   public void setUnderlined(Boolean underlined) {
      this.style.setUnderlined(underlined);
   }

   public boolean isUnderlined() {
      if (this.style.isUnderlinedRaw() != null) {
         return this.style.isUnderlined();
      } else {
         return this.parent != null && this.parent.isUnderlined();
      }
   }

   public Boolean isUnderlinedRaw() {
      return this.style.isUnderlinedRaw();
   }

   public void setStrikethrough(Boolean strikethrough) {
      this.style.setStrikethrough(strikethrough);
   }

   public boolean isStrikethrough() {
      if (this.style.isStrikethroughRaw() != null) {
         return this.style.isStrikethrough();
      } else {
         return this.parent != null && this.parent.isStrikethrough();
      }
   }

   public Boolean isStrikethroughRaw() {
      return this.style.isStrikethroughRaw();
   }

   public void setObfuscated(Boolean obfuscated) {
      this.style.setObfuscated(obfuscated);
   }

   public boolean isObfuscated() {
      if (this.style.isObfuscatedRaw() != null) {
         return this.style.isObfuscated();
      } else {
         return this.parent != null && this.parent.isObfuscated();
      }
   }

   public Boolean isObfuscatedRaw() {
      return this.style.isObfuscatedRaw();
   }

   public void applyStyle(ComponentStyle style) {
      if (style.hasColor()) {
         this.setColor(style.getColor());
      }

      if (style.hasShadowColor()) {
         this.setShadowColor(style.getShadowColor());
      }

      if (style.hasFont()) {
         this.setFont(style.getFont());
      }

      if (style.isBoldRaw() != null) {
         this.setBold(style.isBoldRaw());
      }

      if (style.isItalicRaw() != null) {
         this.setItalic(style.isItalicRaw());
      }

      if (style.isUnderlinedRaw() != null) {
         this.setUnderlined(style.isUnderlinedRaw());
      }

      if (style.isStrikethroughRaw() != null) {
         this.setStrikethrough(style.isStrikethroughRaw());
      }

      if (style.isObfuscatedRaw() != null) {
         this.setObfuscated(style.isObfuscatedRaw());
      }

   }

   public void setExtra(List<BaseComponent> components) {
      for(BaseComponent component : components) {
         component.parent = this;
      }

      this.extra = components;
   }

   public void addExtra(String text) {
      this.addExtra((BaseComponent)(new TextComponent(text)));
   }

   public void addExtra(BaseComponent component) {
      if (this.extra == null) {
         this.extra = new ArrayList();
      }

      component.parent = this;
      this.extra.add(component);
   }

   public boolean hasStyle() {
      return !this.style.isEmpty();
   }

   public boolean hasFormatting() {
      return this.hasStyle() || this.insertion != null || this.hoverEvent != null || this.clickEvent != null;
   }

   public String toPlainText() {
      StringBuilder builder = new StringBuilder();
      this.toPlainText((StringVisitor)(new LimitedStringVisitor(builder, 32767)));
      return builder.toString();
   }

   void toPlainText(StringVisitor builder) {
      if (this.extra != null) {
         for(BaseComponent e : this.extra) {
            e.toPlainText(builder);
         }
      }

   }

   public String toLegacyText() {
      StringBuilder builder = new StringBuilder();
      this.toLegacyText((StringVisitor)(new LimitedStringVisitor(builder, 32767)));
      return builder.toString();
   }

   void toLegacyText(StringVisitor builder) {
      if (this.extra != null) {
         for(BaseComponent e : this.extra) {
            e.toLegacyText(builder);
         }
      }

   }

   void addFormat(StringVisitor builder) {
      builder.append((Object)this.getColor());
      if (this.isBold()) {
         builder.append((Object)ChatColor.BOLD);
      }

      if (this.isItalic()) {
         builder.append((Object)ChatColor.ITALIC);
      }

      if (this.isUnderlined()) {
         builder.append((Object)ChatColor.UNDERLINE);
      }

      if (this.isStrikethrough()) {
         builder.append((Object)ChatColor.STRIKETHROUGH);
      }

      if (this.isObfuscated()) {
         builder.append((Object)ChatColor.MAGIC);
      }

   }

   @Generated
   public void setInsertion(String insertion) {
      this.insertion = insertion;
   }

   @Generated
   public void setClickEvent(ClickEvent clickEvent) {
      this.clickEvent = clickEvent;
   }

   @Generated
   public void setHoverEvent(HoverEvent hoverEvent) {
      this.hoverEvent = hoverEvent;
   }

   @Generated
   public void setReset(boolean reset) {
      this.reset = reset;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getStyle());
      return "BaseComponent(style=" + var10000 + ", insertion=" + this.getInsertion() + ", extra=" + String.valueOf(this.getExtra()) + ", clickEvent=" + String.valueOf(this.getClickEvent()) + ", hoverEvent=" + String.valueOf(this.getHoverEvent()) + ", reset=" + this.isReset() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof BaseComponent)) {
         return false;
      } else {
         BaseComponent other = (BaseComponent)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$style = this.getStyle();
            Object other$style = other.getStyle();
            if (this$style == null) {
               if (other$style != null) {
                  return false;
               }
            } else if (!this$style.equals(other$style)) {
               return false;
            }

            Object this$insertion = this.getInsertion();
            Object other$insertion = other.getInsertion();
            if (this$insertion == null) {
               if (other$insertion != null) {
                  return false;
               }
            } else if (!this$insertion.equals(other$insertion)) {
               return false;
            }

            Object this$extra = this.getExtra();
            Object other$extra = other.getExtra();
            if (this$extra == null) {
               if (other$extra != null) {
                  return false;
               }
            } else if (!this$extra.equals(other$extra)) {
               return false;
            }

            Object this$clickEvent = this.getClickEvent();
            Object other$clickEvent = other.getClickEvent();
            if (this$clickEvent == null) {
               if (other$clickEvent != null) {
                  return false;
               }
            } else if (!this$clickEvent.equals(other$clickEvent)) {
               return false;
            }

            Object this$hoverEvent = this.getHoverEvent();
            Object other$hoverEvent = other.getHoverEvent();
            if (this$hoverEvent == null) {
               if (other$hoverEvent != null) {
                  return false;
               }
            } else if (!this$hoverEvent.equals(other$hoverEvent)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof BaseComponent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $style = this.getStyle();
      result = result * 59 + ($style == null ? 43 : $style.hashCode());
      Object $insertion = this.getInsertion();
      result = result * 59 + ($insertion == null ? 43 : $insertion.hashCode());
      Object $extra = this.getExtra();
      result = result * 59 + ($extra == null ? 43 : $extra.hashCode());
      Object $clickEvent = this.getClickEvent();
      result = result * 59 + ($clickEvent == null ? 43 : $clickEvent.hashCode());
      Object $hoverEvent = this.getHoverEvent();
      result = result * 59 + ($hoverEvent == null ? 43 : $hoverEvent.hashCode());
      return result;
   }

   @Generated
   public ComponentStyle getStyle() {
      return this.style;
   }

   @Generated
   public String getInsertion() {
      return this.insertion;
   }

   @Generated
   public List<BaseComponent> getExtra() {
      return this.extra;
   }

   @Generated
   public ClickEvent getClickEvent() {
      return this.clickEvent;
   }

   @Generated
   public HoverEvent getHoverEvent() {
      return this.hoverEvent;
   }

   @Generated
   public boolean isReset() {
      return this.reset;
   }

   @FunctionalInterface
   protected interface StringVisitor {
      void append(String var1);

      default void append(Object obj) {
         this.append(String.valueOf(obj));
      }
   }

   protected static class LimitedStringVisitor implements StringVisitor {
      private final StringBuilder builder;
      private final int maxLength;

      public void append(String s) {
         if (this.builder.length() >= this.maxLength) {
            throw new IllegalArgumentException("String exceeded maximum length " + this.maxLength);
         } else {
            this.builder.append(s);
         }
      }

      @Generated
      public LimitedStringVisitor(StringBuilder builder, int maxLength) {
         this.builder = builder;
         this.maxLength = maxLength;
      }

      @Generated
      public StringBuilder getBuilder() {
         return this.builder;
      }

      @Generated
      public int getMaxLength() {
         return this.maxLength;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof LimitedStringVisitor)) {
            return false;
         } else {
            LimitedStringVisitor other = (LimitedStringVisitor)o;
            if (!other.canEqual(this)) {
               return false;
            } else if (this.getMaxLength() != other.getMaxLength()) {
               return false;
            } else {
               Object this$builder = this.getBuilder();
               Object other$builder = other.getBuilder();
               if (this$builder == null) {
                  if (other$builder != null) {
                     return false;
                  }
               } else if (!this$builder.equals(other$builder)) {
                  return false;
               }

               return true;
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof LimitedStringVisitor;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         result = result * 59 + this.getMaxLength();
         Object $builder = this.getBuilder();
         result = result * 59 + ($builder == null ? 43 : $builder.hashCode());
         return result;
      }

      @Generated
      public String toString() {
         String var10000 = String.valueOf(this.getBuilder());
         return "BaseComponent.LimitedStringVisitor(builder=" + var10000 + ", maxLength=" + this.getMaxLength() + ")";
      }
   }
}
