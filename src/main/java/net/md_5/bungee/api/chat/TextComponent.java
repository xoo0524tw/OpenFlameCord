package net.md_5.bungee.api.chat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import net.md_5.bungee.api.ChatColor;

public final class TextComponent extends BaseComponent {
   private static final Pattern url = Pattern.compile("^(?:(https?)://)?([-\\w_\\.]{2,}\\.[a-z]{2,4})(/\\S*)?$");
   private String text;

   public static BaseComponent fromLegacy(String message) {
      return fromLegacy(message, ChatColor.WHITE);
   }

   public static BaseComponent fromLegacy(String message, ChatColor defaultColor) {
      ComponentBuilder componentBuilder = new ComponentBuilder();
      Objects.requireNonNull(componentBuilder);
      populateComponentStructure(message, defaultColor, componentBuilder::append);
      return componentBuilder.build();
   }

   /** @deprecated */
   @Deprecated
   public static BaseComponent[] fromLegacyText(String message) {
      return fromLegacyText(message, ChatColor.WHITE);
   }

   /** @deprecated */
   @Deprecated
   public static BaseComponent[] fromLegacyText(String message, ChatColor defaultColor) {
      ArrayList<BaseComponent> components = new ArrayList();
      Objects.requireNonNull(components);
      populateComponentStructure(message, defaultColor, components::add);
      return (BaseComponent[])components.toArray(new BaseComponent[0]);
   }

   private static void populateComponentStructure(String message, ChatColor defaultColor, Consumer<BaseComponent> appender) {
      StringBuilder builder = new StringBuilder();
      TextComponent component = new TextComponent();
      Matcher matcher = url.matcher(message);

      for(int i = 0; i < message.length(); ++i) {
         char c = message.charAt(i);
         if (c == 167) {
            ++i;
            if (i >= message.length()) {
               break;
            }

            c = message.charAt(i);
            if (c >= 'A' && c <= 'Z') {
               c = (char)(c + 32);
            }

            ChatColor format;
            if (c == 'x' && i + 12 < message.length()) {
               StringBuilder hex = new StringBuilder("#");

               for(int j = 0; j < 6; ++j) {
                  hex.append(message.charAt(i + 2 + j * 2));
               }

               try {
                  format = ChatColor.of(hex.toString());
               } catch (IllegalArgumentException var11) {
                  format = null;
               }

               i += 12;
            } else {
               format = ChatColor.getByChar(c);
            }

            if (format != null) {
               if (builder.length() > 0) {
                  TextComponent old = component;
                  component = new TextComponent(component);
                  old.setText(builder.toString());
                  builder = new StringBuilder();
                  appender.accept(old);
               }

               if (format == ChatColor.BOLD) {
                  component.setBold(true);
               } else if (format == ChatColor.ITALIC) {
                  component.setItalic(true);
               } else if (format == ChatColor.UNDERLINE) {
                  component.setUnderlined(true);
               } else if (format == ChatColor.STRIKETHROUGH) {
                  component.setStrikethrough(true);
               } else if (format == ChatColor.MAGIC) {
                  component.setObfuscated(true);
               } else {
                  if (format == ChatColor.RESET) {
                     format = defaultColor;
                  }

                  component = new TextComponent();
                  component.setColor(format);
                  component.setReset(true);
               }
            }
         } else {
            int pos = indexOfSpecial(message, i);
            if (pos == -1) {
               pos = message.length();
            }

            if (matcher.region(i, pos).find()) {
               if (builder.length() > 0) {
                  TextComponent old = component;
                  component = new TextComponent(component);
                  old.setText(builder.toString());
                  builder = new StringBuilder();
                  appender.accept(old);
               }

               TextComponent var12 = new TextComponent(component);
               String urlString = message.substring(i, pos);
               var12.setText(urlString);
               var12.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, urlString.startsWith("http") ? urlString : "http://" + urlString));
               appender.accept(var12);
               i += pos - i - 1;
               component = component;
            } else {
               builder.append(c);
            }
         }
      }

      component.setText(builder.toString());
      appender.accept(component);
   }

   private static int indexOfSpecial(String message, int pos) {
      for(int i = pos; i < message.length(); ++i) {
         char c = message.charAt(i);
         if (c == ' ' || Character.isISOControl(c)) {
            return i;
         }
      }

      return -1;
   }

   public static BaseComponent fromArray(BaseComponent... components) {
      if (components == null) {
         return null;
      } else {
         return (BaseComponent)(components.length == 1 ? components[0] : new TextComponent(components));
      }
   }

   public static BaseComponent[] fromLegacyTextFast(String message) {
      return fromLegacyTextFast(message, ChatColor.WHITE);
   }

   public static BaseComponent[] fromLegacyTextFast(String message, ChatColor defaultColor) {
      ArrayList<BaseComponent> components = new ArrayList();
      StringBuilder builder = new StringBuilder();
      TextComponent component = new TextComponent();

      for(int i = 0; i < message.length(); ++i) {
         char c = message.charAt(i);
         if (c == 167) {
            ++i;
            if (i >= message.length()) {
               break;
            }

            c = message.charAt(i);
            if (c >= 'A' && c <= 'Z') {
               c = (char)(c + 32);
            }

            ChatColor format;
            if (c == 'x' && i + 12 < message.length()) {
               StringBuilder hex = new StringBuilder("#");

               for(int j = 0; j < 6; ++j) {
                  hex.append(message.charAt(i + 2 + j * 2));
               }

               try {
                  format = ChatColor.of(hex.toString());
               } catch (IllegalArgumentException var10) {
                  format = null;
               }

               i += 12;
            } else {
               format = ChatColor.getByChar(c);
            }

            if (format != null) {
               if (builder.length() > 0) {
                  TextComponent old = component;
                  component = new TextComponent(component);
                  old.setText(builder.toString());
                  builder = new StringBuilder();
                  components.add(old);
               }

               if (format == ChatColor.BOLD) {
                  component.setBold(true);
               } else if (format == ChatColor.ITALIC) {
                  component.setItalic(true);
               } else if (format == ChatColor.UNDERLINE) {
                  component.setUnderlined(true);
               } else if (format == ChatColor.STRIKETHROUGH) {
                  component.setStrikethrough(true);
               } else if (format == ChatColor.MAGIC) {
                  component.setObfuscated(true);
               } else {
                  if (format == ChatColor.RESET) {
                     format = defaultColor;
                  }

                  component = new TextComponent();
                  component.setColor(format);
                  component.setReset(true);
               }
            }
         } else {
            int pos = message.indexOf(32, i);
            if (pos == -1) {
               pos = message.length();
            }

            builder.append(c);
         }
      }

      component.setText(builder.toString());
      components.add(component);
      return (BaseComponent[])components.toArray(new BaseComponent[0]);
   }

   public TextComponent() {
      this.text = "";
   }

   public TextComponent(TextComponent textComponent) {
      super(textComponent);
      this.setText(textComponent.getText());
   }

   public TextComponent(BaseComponent... extras) {
      this();
      if (extras.length != 0) {
         this.setExtra(new ArrayList(Arrays.asList(extras)));
      }
   }

   public TextComponent duplicate() {
      return new TextComponent(this);
   }

   protected void toPlainText(BaseComponent.StringVisitor builder) {
      builder.append(this.text);
      super.toPlainText(builder);
   }

   protected void toLegacyText(BaseComponent.StringVisitor builder) {
      this.addFormat(builder);
      builder.append(this.text);
      super.toLegacyText(builder);
   }

   public String toString() {
      String var10000 = this.text;
      return "TextComponent{text=" + var10000 + ", " + super.toString() + "}";
   }

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public void setText(String text) {
      this.text = text;
   }

   @Generated
   public TextComponent(String text) {
      this.text = text;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof TextComponent)) {
         return false;
      } else {
         TextComponent other = (TextComponent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else {
            Object this$text = this.getText();
            Object other$text = other.getText();
            if (this$text == null) {
               if (other$text != null) {
                  return false;
               }
            } else if (!this$text.equals(other$text)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof TextComponent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      Object $text = this.getText();
      result = result * 59 + ($text == null ? 43 : $text.hashCode());
      return result;
   }
}
