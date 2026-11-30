package net.md_5.bungee.api.chat;

import java.awt.Color;
import net.md_5.bungee.api.ChatColor;

public final class ComponentStyleBuilder {
   private ChatColor color;
   private Color shadowColor;
   private String font;
   private Boolean bold;
   private Boolean italic;
   private Boolean underlined;
   private Boolean strikethrough;
   private Boolean obfuscated;

   public ComponentStyleBuilder color(ChatColor color) {
      this.color = color;
      return this;
   }

   public ComponentStyleBuilder shadowColor(Color shadowColor) {
      this.shadowColor = shadowColor;
      return this;
   }

   public ComponentStyleBuilder font(String font) {
      this.font = font;
      return this;
   }

   public ComponentStyleBuilder bold(Boolean bold) {
      this.bold = bold;
      return this;
   }

   public ComponentStyleBuilder italic(Boolean italic) {
      this.italic = italic;
      return this;
   }

   public ComponentStyleBuilder underlined(Boolean underlined) {
      this.underlined = underlined;
      return this;
   }

   public ComponentStyleBuilder strikethrough(Boolean strikethrough) {
      this.strikethrough = strikethrough;
      return this;
   }

   public ComponentStyleBuilder obfuscated(Boolean obfuscated) {
      this.obfuscated = obfuscated;
      return this;
   }

   public ComponentStyle build() {
      return new ComponentStyle(this.color, this.shadowColor, this.font, this.bold, this.italic, this.underlined, this.strikethrough, this.obfuscated);
   }
}
