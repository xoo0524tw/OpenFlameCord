package net.md_5.bungee.protocol.data;

import lombok.Generated;

public class Property {
   private String name;
   private String value;
   private String signature;

   public Property(String name, String value) {
      this(name, value, (String)null);
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public String getValue() {
      return this.value;
   }

   @Generated
   public String getSignature() {
      return this.signature;
   }

   @Generated
   public void setName(String name) {
      this.name = name;
   }

   @Generated
   public void setValue(String value) {
      this.value = value;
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
   public Property(String name, String value, String signature) {
      this.name = name;
      this.value = value;
      this.signature = signature;
   }
}
