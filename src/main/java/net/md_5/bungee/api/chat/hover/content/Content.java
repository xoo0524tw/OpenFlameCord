package net.md_5.bungee.api.chat.hover.content;

import lombok.Generated;
import net.md_5.bungee.api.chat.HoverEvent;

public abstract class Content {
   public abstract HoverEvent.Action requiredAction();

   public void assertAction(HoverEvent.Action input) throws UnsupportedOperationException {
      if (input != this.requiredAction()) {
         String var10002 = String.valueOf(input);
         throw new UnsupportedOperationException("Action " + var10002 + " not compatible! Expected " + String.valueOf(this.requiredAction()));
      }
   }

   @Generated
   public String toString() {
      return "Content()";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Content)) {
         return false;
      } else {
         Content other = (Content)o;
         return other.canEqual(this);
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Content;
   }

   @Generated
   public int hashCode() {
      int result = 1;
      return 1;
   }
}
