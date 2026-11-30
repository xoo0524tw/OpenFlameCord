package net.md_5.bungee.api.chat;

import com.google.common.base.Preconditions;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.md_5.bungee.api.ChatColor;

public final class ComponentBuilder {
   private int cursor;
   private final List<BaseComponent> parts;
   private BaseComponent dummy;

   private ComponentBuilder(BaseComponent[] parts) {
      this.cursor = -1;
      this.parts = new ArrayList();

      for(BaseComponent baseComponent : parts) {
         this.parts.add(baseComponent.duplicate());
      }

      this.resetCursor();
   }

   public ComponentBuilder(ComponentBuilder original) {
      this((BaseComponent[])original.parts.toArray(new BaseComponent[0]));
   }

   public ComponentBuilder(String text) {
      this((BaseComponent)(new TextComponent(text)));
   }

   public ComponentBuilder(BaseComponent component) {
      this(new BaseComponent[]{component});
   }

   private BaseComponent getDummy() {
      if (this.dummy == null) {
         this.dummy = new BaseComponent() {
            public BaseComponent duplicate() {
               return this;
            }
         };
      }

      return this.dummy;
   }

   public ComponentBuilder resetCursor() {
      this.cursor = this.parts.size() - 1;
      return this;
   }

   public ComponentBuilder setCursor(int pos) throws IndexOutOfBoundsException {
      if (this.cursor == pos || pos >= 0 && pos < this.parts.size()) {
         this.cursor = pos;
         return this;
      } else {
         int var10002 = this.parts.size();
         throw new IndexOutOfBoundsException("Cursor out of bounds (expected between 0 + " + (var10002 - 1) + ")");
      }
   }

   public ComponentBuilder append(BaseComponent component) {
      return this.append(component, ComponentBuilder.FormatRetention.ALL);
   }

   public ComponentBuilder append(BaseComponent component, FormatRetention retention) {
      BaseComponent previous = this.parts.isEmpty() ? null : (BaseComponent)this.parts.get(this.parts.size() - 1);
      if (previous == null) {
         previous = this.dummy;
         this.dummy = null;
      }

      if (previous != null && !component.isReset()) {
         component.copyFormatting(previous, retention, false);
      }

      this.parts.add(component);
      this.resetCursor();
      return this;
   }

   public ComponentBuilder append(BaseComponent[] components) {
      return this.append(components, ComponentBuilder.FormatRetention.ALL);
   }

   public ComponentBuilder append(BaseComponent[] components, FormatRetention retention) {
      Preconditions.checkArgument(components.length != 0, "No components to append");

      for(BaseComponent component : components) {
         this.append(component, retention);
      }

      return this;
   }

   public ComponentBuilder append(TranslationProvider translatable) {
      return this.append(translatable, ComponentBuilder.FormatRetention.ALL);
   }

   public ComponentBuilder append(TranslationProvider translatable, FormatRetention retention) {
      return this.append((BaseComponent)translatable.asTranslatableComponent(), retention);
   }

   public ComponentBuilder append(String text) {
      return this.append(text, ComponentBuilder.FormatRetention.ALL);
   }

   public ComponentBuilder appendLegacy(String text) {
      return this.append(TextComponent.fromLegacyText(text));
   }

   public ComponentBuilder append(String text, FormatRetention retention) {
      return this.append((BaseComponent)(new TextComponent(text)), retention);
   }

   public ComponentBuilder append(Joiner joiner) {
      return joiner.join(this, ComponentBuilder.FormatRetention.ALL);
   }

   public ComponentBuilder append(Joiner joiner, FormatRetention retention) {
      return joiner.join(this, retention);
   }

   public void removeComponent(int pos) throws IndexOutOfBoundsException {
      if (this.parts.remove(pos) != null) {
         this.resetCursor();
      }

   }

   public BaseComponent getComponent(int pos) throws IndexOutOfBoundsException {
      return (BaseComponent)this.parts.get(pos);
   }

   public BaseComponent getCurrentComponent() {
      return this.cursor == -1 ? this.getDummy() : (BaseComponent)this.parts.get(this.cursor);
   }

   public ComponentBuilder color(ChatColor color) {
      this.getCurrentComponent().setColor(color);
      return this;
   }

   public ComponentBuilder shadowColor(Color color) {
      this.getCurrentComponent().setShadowColor(color);
      return this;
   }

   public ComponentBuilder font(String font) {
      this.getCurrentComponent().setFont(font);
      return this;
   }

   public ComponentBuilder bold(boolean bold) {
      this.getCurrentComponent().setBold(bold);
      return this;
   }

   public ComponentBuilder italic(boolean italic) {
      this.getCurrentComponent().setItalic(italic);
      return this;
   }

   public ComponentBuilder underlined(boolean underlined) {
      this.getCurrentComponent().setUnderlined(underlined);
      return this;
   }

   public ComponentBuilder strikethrough(boolean strikethrough) {
      this.getCurrentComponent().setStrikethrough(strikethrough);
      return this;
   }

   public ComponentBuilder obfuscated(boolean obfuscated) {
      this.getCurrentComponent().setObfuscated(obfuscated);
      return this;
   }

   public ComponentBuilder style(ComponentStyle style) {
      this.getCurrentComponent().applyStyle(style);
      return this;
   }

   public ComponentBuilder insertion(String insertion) {
      this.getCurrentComponent().setInsertion(insertion);
      return this;
   }

   public ComponentBuilder event(ClickEvent clickEvent) {
      this.getCurrentComponent().setClickEvent(clickEvent);
      return this;
   }

   public ComponentBuilder event(HoverEvent hoverEvent) {
      this.getCurrentComponent().setHoverEvent(hoverEvent);
      return this;
   }

   public ComponentBuilder reset() {
      return this.retain(ComponentBuilder.FormatRetention.NONE);
   }

   public ComponentBuilder retain(FormatRetention retention) {
      this.getCurrentComponent().retain(retention);
      return this;
   }

   public BaseComponent build() {
      TextComponent base = new TextComponent();
      if (!this.parts.isEmpty()) {
         List<BaseComponent> cloned = new ArrayList(this.parts);
         cloned.replaceAll(BaseComponent::duplicate);
         base.setExtra(cloned);
      }

      return base;
   }

   public BaseComponent[] create() {
      BaseComponent[] cloned = new BaseComponent[this.parts.size()];
      int i = 0;

      for(BaseComponent part : this.parts) {
         cloned[i++] = part.duplicate();
      }

      return cloned;
   }

   @Generated
   public ComponentBuilder() {
      this.cursor = -1;
      this.parts = new ArrayList();
   }

   @Generated
   public int getCursor() {
      return this.cursor;
   }

   @Generated
   public List<BaseComponent> getParts() {
      return this.parts;
   }

   public static enum FormatRetention {
      NONE,
      FORMATTING,
      EVENTS,
      ALL;
   }

   public interface Joiner {
      ComponentBuilder join(ComponentBuilder var1, FormatRetention var2);
   }
}
