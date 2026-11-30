package net.md_5.bungee.api.dialog.input;

import lombok.Generated;
import lombok.NonNull;
import org.jetbrains.annotations.ApiStatus.Internal;

public class DialogInput {
   @Internal
   private final @NonNull String type;
   private final @NonNull String key;

   @Generated
   public DialogInput(@NonNull String type, @NonNull String key) {
      if (type == null) {
         throw new NullPointerException("type is marked non-null but is null");
      } else if (key == null) {
         throw new NullPointerException("key is marked non-null but is null");
      } else {
         this.type = type;
         this.key = key;
      }
   }

   @Generated
   public @NonNull String type() {
      return this.type;
   }

   @Generated
   public @NonNull String key() {
      return this.key;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof DialogInput)) {
         return false;
      } else {
         DialogInput other = (DialogInput)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$type = this.type();
            Object other$type = other.type();
            if (this$type == null) {
               if (other$type != null) {
                  return false;
               }
            } else if (!this$type.equals(other$type)) {
               return false;
            }

            Object this$key = this.key();
            Object other$key = other.key();
            if (this$key == null) {
               if (other$key != null) {
                  return false;
               }
            } else if (!this$key.equals(other$key)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof DialogInput;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $type = this.type();
      result = result * 59 + ($type == null ? 43 : $type.hashCode());
      Object $key = this.key();
      result = result * 59 + ($key == null ? 43 : $key.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.type();
      return "DialogInput(type=" + var10000 + ", key=" + this.key() + ")";
   }
}
