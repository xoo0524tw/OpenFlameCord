package net.md_5.bungee.api.dialog.action;

import com.google.gson.JsonElement;
import lombok.Generated;
import lombok.NonNull;

public class CustomClickAction implements Action {
   private @NonNull String id;
   private JsonElement additions;

   @Generated
   public CustomClickAction(@NonNull String id) {
      if (id == null) {
         throw new NullPointerException("id is marked non-null but is null");
      } else {
         this.id = id;
      }
   }

   @Generated
   public @NonNull String id() {
      return this.id;
   }

   @Generated
   public JsonElement additions() {
      return this.additions;
   }

   @Generated
   public CustomClickAction id(@NonNull String id) {
      if (id == null) {
         throw new NullPointerException("id is marked non-null but is null");
      } else {
         this.id = id;
         return this;
      }
   }

   @Generated
   public CustomClickAction additions(JsonElement additions) {
      this.additions = additions;
      return this;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof CustomClickAction)) {
         return false;
      } else {
         CustomClickAction other = (CustomClickAction)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$id = this.id();
            Object other$id = other.id();
            if (this$id == null) {
               if (other$id != null) {
                  return false;
               }
            } else if (!this$id.equals(other$id)) {
               return false;
            }

            Object this$additions = this.additions();
            Object other$additions = other.additions();
            if (this$additions == null) {
               if (other$additions != null) {
                  return false;
               }
            } else if (!this$additions.equals(other$additions)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof CustomClickAction;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.id();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $additions = this.additions();
      result = result * 59 + ($additions == null ? 43 : $additions.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "CustomClickAction(super=" + var10000 + ", id=" + this.id() + ", additions=" + String.valueOf(this.additions()) + ")";
   }
}
