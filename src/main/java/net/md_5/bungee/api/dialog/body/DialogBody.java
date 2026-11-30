package net.md_5.bungee.api.dialog.body;

import lombok.Generated;
import lombok.NonNull;
import org.jetbrains.annotations.ApiStatus.Internal;

public abstract class DialogBody {
   @Internal
   private final @NonNull String type;

   @Generated
   public DialogBody(@NonNull String type) {
      if (type == null) {
         throw new NullPointerException("type is marked non-null but is null");
      } else {
         this.type = type;
      }
   }

   @Generated
   public @NonNull String getType() {
      return this.type;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof DialogBody)) {
         return false;
      } else {
         DialogBody other = (DialogBody)o;
         if (!other.canEqual(this)) {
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

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof DialogBody;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $type = this.getType();
      result = result * 59 + ($type == null ? 43 : $type.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      return "DialogBody(type=" + this.getType() + ")";
   }
}
