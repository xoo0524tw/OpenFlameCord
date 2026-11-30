package net.md_5.bungee.api.score;

import lombok.Generated;

public class Score {
   private final String itemName;
   private final String scoreName;
   private final int value;

   @Generated
   public Score(String itemName, String scoreName, int value) {
      this.itemName = itemName;
      this.scoreName = scoreName;
      this.value = value;
   }

   @Generated
   public String getItemName() {
      return this.itemName;
   }

   @Generated
   public String getScoreName() {
      return this.scoreName;
   }

   @Generated
   public int getValue() {
      return this.value;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Score)) {
         return false;
      } else {
         Score other = (Score)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getValue() != other.getValue()) {
            return false;
         } else {
            Object this$itemName = this.getItemName();
            Object other$itemName = other.getItemName();
            if (this$itemName == null) {
               if (other$itemName != null) {
                  return false;
               }
            } else if (!this$itemName.equals(other$itemName)) {
               return false;
            }

            Object this$scoreName = this.getScoreName();
            Object other$scoreName = other.getScoreName();
            if (this$scoreName == null) {
               if (other$scoreName != null) {
                  return false;
               }
            } else if (!this$scoreName.equals(other$scoreName)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Score;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getValue();
      Object $itemName = this.getItemName();
      result = result * 59 + ($itemName == null ? 43 : $itemName.hashCode());
      Object $scoreName = this.getScoreName();
      result = result * 59 + ($scoreName == null ? 43 : $scoreName.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getItemName();
      return "Score(itemName=" + var10000 + ", scoreName=" + this.getScoreName() + ", value=" + this.getValue() + ")";
   }
}
