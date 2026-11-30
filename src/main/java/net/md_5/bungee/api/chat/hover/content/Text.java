package net.md_5.bungee.api.chat.hover.content;

import java.util.Arrays;
import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.HoverEvent;

public class Text extends Content {
   private final Object value;

   public Text(BaseComponent[] value) {
      this.value = value;
   }

   public Text(BaseComponent value) {
      this(new BaseComponent[]{value});
   }

   public Text(String value) {
      this.value = value;
   }

   public HoverEvent.Action requiredAction() {
      return HoverEvent.Action.SHOW_TEXT;
   }

   public boolean equals(Object o) {
      if (!(this.value instanceof BaseComponent[])) {
         return this.value.equals(o);
      } else {
         return o instanceof Text && ((Text)o).value instanceof BaseComponent[] && Arrays.equals((BaseComponent[])this.value, (BaseComponent[])((Text)o).value);
      }
   }

   public int hashCode() {
      return this.value instanceof BaseComponent[] ? Arrays.hashCode((BaseComponent[])this.value) : this.value.hashCode();
   }

   @Generated
   public Object getValue() {
      return this.value;
   }

   @Generated
   public String toString() {
      return "Text(value=" + String.valueOf(this.getValue()) + ")";
   }
}
