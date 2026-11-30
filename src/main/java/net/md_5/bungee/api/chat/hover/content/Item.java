package net.md_5.bungee.api.chat.hover.content;

import lombok.Generated;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.ItemTag;

public class Item extends Content {
   private String id;
   private int count = -1;
   private ItemTag tag;

   public HoverEvent.Action requiredAction() {
      return HoverEvent.Action.SHOW_ITEM;
   }

   @Generated
   public String getId() {
      return this.id;
   }

   @Generated
   public int getCount() {
      return this.count;
   }

   @Generated
   public ItemTag getTag() {
      return this.tag;
   }

   @Generated
   public void setId(String id) {
      this.id = id;
   }

   @Generated
   public void setCount(int count) {
      this.count = count;
   }

   @Generated
   public void setTag(ItemTag tag) {
      this.tag = tag;
   }

   @Generated
   public Item(String id, int count, ItemTag tag) {
      this.id = id;
      this.count = count;
      this.tag = tag;
   }

   @Generated
   public String toString() {
      String var10000 = this.getId();
      return "Item(id=" + var10000 + ", count=" + this.getCount() + ", tag=" + String.valueOf(this.getTag()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Item)) {
         return false;
      } else {
         Item other = (Item)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getCount() != other.getCount()) {
            return false;
         } else {
            Object this$id = this.getId();
            Object other$id = other.getId();
            if (this$id == null) {
               if (other$id != null) {
                  return false;
               }
            } else if (!this$id.equals(other$id)) {
               return false;
            }

            Object this$tag = this.getTag();
            Object other$tag = other.getTag();
            if (this$tag == null) {
               if (other$tag != null) {
                  return false;
               }
            } else if (!this$tag.equals(other$tag)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Item;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getCount();
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $tag = this.getTag();
      result = result * 59 + ($tag == null ? 43 : $tag.hashCode());
      return result;
   }
}
