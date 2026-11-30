package net.md_5.bungee.api.chat.player;

import lombok.Generated;
import lombok.NonNull;

public class Property {
   private @NonNull String name;
   private @NonNull String value;
   private String signature;

   public Property(@NonNull String name, @NonNull String value) {
      this(name, value, (String)null);
      if (name == null) {
         throw new NullPointerException("name is marked non-null but is null");
      } else if (value == null) {
         throw new NullPointerException("value is marked non-null but is null");
      }
   }

   @Generated
   public @NonNull String getName() {
      return this.name;
   }

   @Generated
   public @NonNull String getValue() {
      return this.value;
   }

   @Generated
   public String getSignature() {
      return this.signature;
   }

   @Generated
   public void setName(@NonNull String name) {
      if (name == null) {
         throw new NullPointerException("name is marked non-null but is null");
      } else {
         this.name = name;
      }
   }

   @Generated
   public void setValue(@NonNull String value) {
      if (value == null) {
         throw new NullPointerException("value is marked non-null but is null");
      } else {
         this.value = value;
      }
   }

   @Generated
   public void setSignature(String signature) {
      this.signature = signature;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Property)) {
         return false;
      } else {
         Property other = (Property)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$name = this.getName();
            Object other$name = other.getName();
            if (this$name == null) {
               if (other$name != null) {
                  return false;
               }
            } else if (!this$name.equals(other$name)) {
               return false;
            }

            Object this$value = this.getValue();
            Object other$value = other.getValue();
            if (this$value == null) {
               if (other$value != null) {
                  return false;
               }
            } else if (!this$value.equals(other$value)) {
               return false;
            }

            Object this$signature = this.getSignature();
            Object other$signature = other.getSignature();
            if (this$signature == null) {
               if (other$signature != null) {
                  return false;
               }
            } else if (!this$signature.equals(other$signature)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Property;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      Object $value = this.getValue();
      result = result * 59 + ($value == null ? 43 : $value.hashCode());
      Object $signature = this.getSignature();
      result = result * 59 + ($signature == null ? 43 : $signature.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getName();
      return "Property(name=" + var10000 + ", value=" + this.getValue() + ", signature=" + this.getSignature() + ")";
   }

   @Generated
   public Property(@NonNull String name, @NonNull String value, String signature) {
      if (name == null) {
         throw new NullPointerException("name is marked non-null but is null");
      } else if (value == null) {
         throw new NullPointerException("value is marked non-null but is null");
      } else {
         this.name = name;
         this.value = value;
         this.signature = signature;
      }
   }
}
