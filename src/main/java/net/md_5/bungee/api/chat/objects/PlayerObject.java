package net.md_5.bungee.api.chat.objects;

import java.util.UUID;
import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.chat.player.Profile;
import net.md_5.bungee.api.chat.player.Property;

public final class PlayerObject implements ChatObject {
   private @NonNull Profile profile;
   private Boolean hat;

   public PlayerObject(@NonNull String name) {
      if (name == null) {
         throw new NullPointerException("name is marked non-null but is null");
      } else {
         this.profile = new Profile(name);
      }
   }

   public PlayerObject(@NonNull UUID uuid) {
      if (uuid == null) {
         throw new NullPointerException("uuid is marked non-null but is null");
      } else {
         this.profile = new Profile(uuid);
      }
   }

   public PlayerObject(@NonNull Property[] properties) {
      if (properties == null) {
         throw new NullPointerException("properties is marked non-null but is null");
      } else {
         this.profile = new Profile(properties);
      }
   }

   @Generated
   public @NonNull Profile getProfile() {
      return this.profile;
   }

   @Generated
   public Boolean getHat() {
      return this.hat;
   }

   @Generated
   public void setProfile(@NonNull Profile profile) {
      if (profile == null) {
         throw new NullPointerException("profile is marked non-null but is null");
      } else {
         this.profile = profile;
      }
   }

   @Generated
   public void setHat(Boolean hat) {
      this.hat = hat;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PlayerObject)) {
         return false;
      } else {
         PlayerObject other = (PlayerObject)o;
         Object this$hat = this.getHat();
         Object other$hat = other.getHat();
         if (this$hat == null) {
            if (other$hat != null) {
               return false;
            }
         } else if (!this$hat.equals(other$hat)) {
            return false;
         }

         Object this$profile = this.getProfile();
         Object other$profile = other.getProfile();
         if (this$profile == null) {
            if (other$profile != null) {
               return false;
            }
         } else if (!this$profile.equals(other$profile)) {
            return false;
         }

         return true;
      }
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $hat = this.getHat();
      result = result * 59 + ($hat == null ? 43 : $hat.hashCode());
      Object $profile = this.getProfile();
      result = result * 59 + ($profile == null ? 43 : $profile.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getProfile());
      return "PlayerObject(profile=" + var10000 + ", hat=" + this.getHat() + ")";
   }

   @Generated
   public PlayerObject(@NonNull Profile profile, Boolean hat) {
      if (profile == null) {
         throw new NullPointerException("profile is marked non-null but is null");
      } else {
         this.profile = profile;
         this.hat = hat;
      }
   }
}
