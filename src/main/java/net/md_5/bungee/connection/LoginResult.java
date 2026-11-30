package net.md_5.bungee.connection;

import com.google.gson.Gson;
import java.util.Arrays;
import lombok.Generated;
import net.md_5.bungee.protocol.data.Property;

public class LoginResult {
   public static final Gson GSON = new Gson();
   private String id;
   private String name;
   private Property[] properties;

   @Generated
   public String getId() {
      return this.id;
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public Property[] getProperties() {
      return this.properties;
   }

   @Generated
   public void setId(String id) {
      this.id = id;
   }

   @Generated
   public void setName(String name) {
      this.name = name;
   }

   @Generated
   public void setProperties(Property[] properties) {
      this.properties = properties;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof LoginResult)) {
         return false;
      } else {
         LoginResult other = (LoginResult)o;
         if (!other.canEqual(this)) {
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

            Object this$name = this.getName();
            Object other$name = other.getName();
            if (this$name == null) {
               if (other$name != null) {
                  return false;
               }
            } else if (!this$name.equals(other$name)) {
               return false;
            }

            if (!Arrays.deepEquals(this.getProperties(), other.getProperties())) {
               return false;
            } else {
               return true;
            }
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof LoginResult;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      result = result * 59 + Arrays.deepHashCode(this.getProperties());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getId();
      return "LoginResult(id=" + var10000 + ", name=" + this.getName() + ", properties=" + Arrays.deepToString(this.getProperties()) + ")";
   }

   @Generated
   public LoginResult(String id, String name, Property[] properties) {
      this.id = id;
      this.name = name;
      this.properties = properties;
   }
}
