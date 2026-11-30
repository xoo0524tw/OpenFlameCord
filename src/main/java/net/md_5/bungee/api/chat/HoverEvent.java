package net.md_5.bungee.api.chat;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lombok.Generated;
import net.md_5.bungee.api.chat.hover.content.Content;
import net.md_5.bungee.api.chat.hover.content.Entity;
import net.md_5.bungee.api.chat.hover.content.Item;
import net.md_5.bungee.api.chat.hover.content.Text;
import org.jetbrains.annotations.ApiStatus.Internal;

public final class HoverEvent {
   private final Action action;
   private final List<Content> contents;
   @Internal
   private boolean legacy = false;

   public HoverEvent(Action action, Content... contents) {
      Preconditions.checkArgument(contents.length != 0, "Must contain at least one content");
      this.action = action;
      this.contents = new ArrayList();

      for(Content it : contents) {
         this.addContent(it);
      }

   }

   /** @deprecated */
   @Deprecated
   public HoverEvent(Action action, BaseComponent[] value) {
      this.action = action;
      this.contents = new ArrayList(Collections.singletonList(new Text(value)));
      this.legacy = true;
   }

   public void addContent(Content content) throws UnsupportedOperationException {
      Preconditions.checkArgument(!this.legacy || this.contents.size() == 0, "Legacy HoverEvent may not have more than one content");
      content.assertAction(this.action);
      this.contents.add(content);
   }

   public static Class<?> getClass(Action action, boolean array) {
      Preconditions.checkArgument(action != null, "action");
      switch (action.ordinal()) {
         case 0 -> {
            return array ? Text[].class : Text.class;
         }
         case 1 -> {
            return array ? Item[].class : Item.class;
         }
         case 2 -> {
            return array ? Entity[].class : Entity.class;
         }
         default -> throw new UnsupportedOperationException("Action '" + action.name() + " not supported");
      }
   }

   @Generated
   public Action getAction() {
      return this.action;
   }

   @Generated
   public List<Content> getContents() {
      return this.contents;
   }

   @Generated
   public boolean isLegacy() {
      return this.legacy;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getAction());
      return "HoverEvent(action=" + var10000 + ", contents=" + String.valueOf(this.getContents()) + ", legacy=" + this.isLegacy() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof HoverEvent)) {
         return false;
      } else {
         HoverEvent other = (HoverEvent)o;
         if (this.isLegacy() != other.isLegacy()) {
            return false;
         } else {
            Object this$action = this.getAction();
            Object other$action = other.getAction();
            if (this$action == null) {
               if (other$action != null) {
                  return false;
               }
            } else if (!this$action.equals(other$action)) {
               return false;
            }

            Object this$contents = this.getContents();
            Object other$contents = other.getContents();
            if (this$contents == null) {
               if (other$contents != null) {
                  return false;
               }
            } else if (!this$contents.equals(other$contents)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.isLegacy() ? 79 : 97);
      Object $action = this.getAction();
      result = result * 59 + ($action == null ? 43 : $action.hashCode());
      Object $contents = this.getContents();
      result = result * 59 + ($contents == null ? 43 : $contents.hashCode());
      return result;
   }

   @Generated
   public HoverEvent(Action action, List<Content> contents) {
      this.action = action;
      this.contents = contents;
   }

   @Generated
   public void setLegacy(boolean legacy) {
      this.legacy = legacy;
   }

   public static enum Action {
      SHOW_TEXT,
      SHOW_ITEM,
      SHOW_ENTITY,
      /** @deprecated */
      @Deprecated
      SHOW_ACHIEVEMENT;
   }
}
