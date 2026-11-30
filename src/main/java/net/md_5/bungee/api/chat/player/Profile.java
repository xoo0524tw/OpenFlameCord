package net.md_5.bungee.api.chat.player;

import java.util.Arrays;
import java.util.UUID;
import lombok.Generated;
import lombok.NonNull;

public class Profile {
   private String name;
   private UUID uuid;
   private Property[] properties;

   public Profile(@NonNull String name) {
      this(name, (UUID)null, (Property[])null);
      if (name == null) {
         throw new NullPointerException("name is marked non-null but is null");
      }
   }

   public Profile(@NonNull UUID uuid) {
      this((String)null, uuid, (Property[])null);
      if (uuid == null) {
         throw new NullPointerException("uuid is marked non-null but is null");
      }
   }

   public Profile(@NonNull Property[] properties) {
      this((String)null, (UUID)null, properties);
      if (properties == null) {
         throw new NullPointerException("properties is marked non-null but is null");
      }
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public UUID getUuid() {
      return this.uuid;
   }

   @Generated
   public Property[] getProperties() {
      return this.properties;
   }

   @Generated
   public void setName(String name) {
      this.name = name;
   }

   @Generated
   public void setUuid(UUID uuid) {
      this.uuid = uuid;
   }

   @Generated
   public void setProperties(Property[] properties) {
      this.properties = properties;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Profile)) {
         return false;
      } else {
         Profile other = (Profile)o;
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

            Object this$uuid = this.getUuid();
            Object other$uuid = other.getUuid();
            if (this$uuid == null) {
               if (other$uuid != null) {
                  return false;
               }
            } else if (!this$uuid.equals(other$uuid)) {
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
      return other instanceof Profile;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      Object $uuid = this.getUuid();
      result = result * 59 + ($uuid == null ? 43 : $uuid.hashCode());
      result = result * 59 + Arrays.deepHashCode(this.getProperties());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getName();
      return "Profile(name=" + var10000 + ", uuid=" + String.valueOf(this.getUuid()) + ", properties=" + Arrays.deepToString(this.getProperties()) + ")";
   }

   @Generated
   public Profile(String name, UUID uuid, Property[] properties) {
      this.name = name;
      this.uuid = uuid;
      this.properties = properties;
   }
}
