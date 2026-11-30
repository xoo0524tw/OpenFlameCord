package net.md_5.bungee.api.chat.hover.content;

import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.HoverEvent;

public class Entity extends Content {
   private String type;
   private @NonNull String id;
   private BaseComponent name;

   public HoverEvent.Action requiredAction() {
      return HoverEvent.Action.SHOW_ENTITY;
   }

   @Generated
   public String getType() {
      return this.type;
   }

   @Generated
   public @NonNull String getId() {
      return this.id;
   }

   @Generated
   public BaseComponent getName() {
      return this.name;
   }

   @Generated
   public void setType(String type) {
      this.type = type;
   }

   @Generated
   public void setId(@NonNull String id) {
      if (id == null) {
         throw new NullPointerException("id is marked non-null but is null");
      } else {
         this.id = id;
      }
   }

   @Generated
   public void setName(BaseComponent name) {
      this.name = name;
   }

   @Generated
   public Entity(String type, @NonNull String id, BaseComponent name) {
      if (id == null) {
         throw new NullPointerException("id is marked non-null but is null");
      } else {
         this.type = type;
         this.id = id;
         this.name = name;
      }
   }

   @Generated
   public String toString() {
      String var10000 = this.getType();
      return "Entity(type=" + var10000 + ", id=" + this.getId() + ", name=" + String.valueOf(this.getName()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Entity)) {
         return false;
      } else {
         Entity other = (Entity)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else {
            Object this$type = this.getType();
            Object other$type = other.getType();
            if (this$type == null) {
               if (other$type != null) {
                  return false;
               }
            } else if (!this$type.equals(other$type)) {
               return false;
            }

            Object this$id = this.getId();
            Object other$id = other.getId();
            if (this$id == null) {
               if (other$id != null) {
                  return false;
               }
            } else if (!this$id.equals(other$id)) {
               return false;
            }

            Object this$name = this.getName();
            Object other$name = other.getName();
            if (this$name == null) {
               if (other$name != null) {
                  return false;
               }
            } else if (!this$name.equals(other$name)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Entity;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      Object $type = this.getType();
      result = result * 59 + ($type == null ? 43 : $type.hashCode());
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      return result;
   }
}
