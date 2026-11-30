package net.md_5.bungee.api.score;

import lombok.Generated;

public class Objective {
   private final String name;
   private String value;
   private String type;

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public String getValue() {
      return this.value;
   }

   @Generated
   public String getType() {
      return this.type;
   }

   @Generated
   public void setValue(String value) {
      this.value = value;
   }

   @Generated
   public void setType(String type) {
      this.type = type;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Objective)) {
         return false;
      } else {
         Objective other = (Objective)o;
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
      return other instanceof Objective;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      Object $value = this.getValue();
      result = result * 59 + ($value == null ? 43 : $value.hashCode());
      Object $type = this.getType();
      result = result * 59 + ($type == null ? 43 : $type.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getName();
      return "Objective(name=" + var10000 + ", value=" + this.getValue() + ", type=" + this.getType() + ")";
   }

   @Generated
   public Objective(String name, String value, String type) {
      this.name = name;
      this.value = value;
      this.type = type;
   }
}
