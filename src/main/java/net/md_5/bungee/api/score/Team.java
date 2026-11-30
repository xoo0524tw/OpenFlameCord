package net.md_5.bungee.api.score;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import lombok.Generated;
import lombok.NonNull;

public class Team {
   private final @NonNull String name;
   private String displayName;
   private String prefix;
   private String suffix;
   private byte friendlyFire;
   private String nameTagVisibility;
   private String collisionRule;
   private int color;
   private Set<String> players = new HashSet();

   public Collection<String> getPlayers() {
      return Collections.unmodifiableSet(this.players);
   }

   public void addPlayer(String name) {
      this.players.add(name);
   }

   public void removePlayer(String name) {
      this.players.remove(name);
   }

   @Generated
   public Team(@NonNull String name) {
      if (name == null) {
         throw new NullPointerException("name is marked non-null but is null");
      } else {
         this.name = name;
      }
   }

   @Generated
   public @NonNull String getName() {
      return this.name;
   }

   @Generated
   public String getDisplayName() {
      return this.displayName;
   }

   @Generated
   public String getPrefix() {
      return this.prefix;
   }

   @Generated
   public String getSuffix() {
      return this.suffix;
   }

   @Generated
   public byte getFriendlyFire() {
      return this.friendlyFire;
   }

   @Generated
   public String getNameTagVisibility() {
      return this.nameTagVisibility;
   }

   @Generated
   public String getCollisionRule() {
      return this.collisionRule;
   }

   @Generated
   public int getColor() {
      return this.color;
   }

   @Generated
   public void setDisplayName(String displayName) {
      this.displayName = displayName;
   }

   @Generated
   public void setPrefix(String prefix) {
      this.prefix = prefix;
   }

   @Generated
   public void setSuffix(String suffix) {
      this.suffix = suffix;
   }

   @Generated
   public void setFriendlyFire(byte friendlyFire) {
      this.friendlyFire = friendlyFire;
   }

   @Generated
   public void setNameTagVisibility(String nameTagVisibility) {
      this.nameTagVisibility = nameTagVisibility;
   }

   @Generated
   public void setCollisionRule(String collisionRule) {
      this.collisionRule = collisionRule;
   }

   @Generated
   public void setColor(int color) {
      this.color = color;
   }

   @Generated
   public void setPlayers(Set<String> players) {
      this.players = players;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Team)) {
         return false;
      } else {
         Team other = (Team)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getFriendlyFire() != other.getFriendlyFire()) {
            return false;
         } else if (this.getColor() != other.getColor()) {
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

            Object this$displayName = this.getDisplayName();
            Object other$displayName = other.getDisplayName();
            if (this$displayName == null) {
               if (other$displayName != null) {
                  return false;
               }
            } else if (!this$displayName.equals(other$displayName)) {
               return false;
            }

            Object this$prefix = this.getPrefix();
            Object other$prefix = other.getPrefix();
            if (this$prefix == null) {
               if (other$prefix != null) {
                  return false;
               }
            } else if (!this$prefix.equals(other$prefix)) {
               return false;
            }

            Object this$suffix = this.getSuffix();
            Object other$suffix = other.getSuffix();
            if (this$suffix == null) {
               if (other$suffix != null) {
                  return false;
               }
            } else if (!this$suffix.equals(other$suffix)) {
               return false;
            }

            Object this$nameTagVisibility = this.getNameTagVisibility();
            Object other$nameTagVisibility = other.getNameTagVisibility();
            if (this$nameTagVisibility == null) {
               if (other$nameTagVisibility != null) {
                  return false;
               }
            } else if (!this$nameTagVisibility.equals(other$nameTagVisibility)) {
               return false;
            }

            Object this$collisionRule = this.getCollisionRule();
            Object other$collisionRule = other.getCollisionRule();
            if (this$collisionRule == null) {
               if (other$collisionRule != null) {
                  return false;
               }
            } else if (!this$collisionRule.equals(other$collisionRule)) {
               return false;
            }

            Object this$players = this.getPlayers();
            Object other$players = other.getPlayers();
            if (this$players == null) {
               if (other$players != null) {
                  return false;
               }
            } else if (!this$players.equals(other$players)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Team;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getFriendlyFire();
      result = result * 59 + this.getColor();
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      Object $displayName = this.getDisplayName();
      result = result * 59 + ($displayName == null ? 43 : $displayName.hashCode());
      Object $prefix = this.getPrefix();
      result = result * 59 + ($prefix == null ? 43 : $prefix.hashCode());
      Object $suffix = this.getSuffix();
      result = result * 59 + ($suffix == null ? 43 : $suffix.hashCode());
      Object $nameTagVisibility = this.getNameTagVisibility();
      result = result * 59 + ($nameTagVisibility == null ? 43 : $nameTagVisibility.hashCode());
      Object $collisionRule = this.getCollisionRule();
      result = result * 59 + ($collisionRule == null ? 43 : $collisionRule.hashCode());
      Object $players = this.getPlayers();
      result = result * 59 + ($players == null ? 43 : $players.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getName();
      return "Team(name=" + var10000 + ", displayName=" + this.getDisplayName() + ", prefix=" + this.getPrefix() + ", suffix=" + this.getSuffix() + ", friendlyFire=" + this.getFriendlyFire() + ", nameTagVisibility=" + this.getNameTagVisibility() + ", collisionRule=" + this.getCollisionRule() + ", color=" + this.getColor() + ", players=" + String.valueOf(this.getPlayers()) + ")";
   }
}
