package net.md_5.bungee.protocol.data;

import lombok.Generated;

public class NumberFormat {
   private final Type type;
   private final Object value;

   @Generated
   public NumberFormat(Type type, Object value) {
      this.type = type;
      this.value = value;
   }

   @Generated
   public Type getType() {
      return this.type;
   }

   @Generated
   public Object getValue() {
      return this.value;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof NumberFormat)) {
         return false;
      } else {
         NumberFormat other = (NumberFormat)o;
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

            Object this$value = this.getValue();
            Object other$value = other.getValue();
            if (this$value == null) {
               if (other$value != null) {
                  return false;
               }
            } else if (!this$value.equals(other$value)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof NumberFormat;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $type = this.getType();
      result = result * 59 + ($type == null ? 43 : $type.hashCode());
      Object $value = this.getValue();
      result = result * 59 + ($value == null ? 43 : $value.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getType());
      return "NumberFormat(type=" + var10000 + ", value=" + String.valueOf(this.getValue()) + ")";
   }

   public static enum Type {
      BLANK,
      STYLED,
      FIXED;
   }
}
