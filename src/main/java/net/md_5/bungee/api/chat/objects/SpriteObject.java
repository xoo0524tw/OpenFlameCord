package net.md_5.bungee.api.chat.objects;

import lombok.Generated;
import lombok.NonNull;

public final class SpriteObject implements ChatObject {
   private String atlas;
   private @NonNull String sprite;

   @Generated
   public String getAtlas() {
      return this.atlas;
   }

   @Generated
   public @NonNull String getSprite() {
      return this.sprite;
   }

   @Generated
   public void setAtlas(String atlas) {
      this.atlas = atlas;
   }

   @Generated
   public void setSprite(@NonNull String sprite) {
      if (sprite == null) {
         throw new NullPointerException("sprite is marked non-null but is null");
      } else {
         this.sprite = sprite;
      }
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof SpriteObject)) {
         return false;
      } else {
         SpriteObject other = (SpriteObject)o;
         Object this$atlas = this.getAtlas();
         Object other$atlas = other.getAtlas();
         if (this$atlas == null) {
            if (other$atlas != null) {
               return false;
            }
         } else if (!this$atlas.equals(other$atlas)) {
            return false;
         }

         Object this$sprite = this.getSprite();
         Object other$sprite = other.getSprite();
         if (this$sprite == null) {
            if (other$sprite != null) {
               return false;
            }
         } else if (!this$sprite.equals(other$sprite)) {
            return false;
         }

         return true;
      }
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $atlas = this.getAtlas();
      result = result * 59 + ($atlas == null ? 43 : $atlas.hashCode());
      Object $sprite = this.getSprite();
      result = result * 59 + ($sprite == null ? 43 : $sprite.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getAtlas();
      return "SpriteObject(atlas=" + var10000 + ", sprite=" + this.getSprite() + ")";
   }

   @Generated
   public SpriteObject(String atlas, @NonNull String sprite) {
      if (sprite == null) {
         throw new NullPointerException("sprite is marked non-null but is null");
      } else {
         this.atlas = atlas;
         this.sprite = sprite;
      }
   }
}
