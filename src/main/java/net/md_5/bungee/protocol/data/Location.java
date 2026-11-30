package net.md_5.bungee.protocol.data;

import lombok.Generated;

public class Location {
   private final String dimension;
   private final long pos;

   @Generated
   public Location(String dimension, long pos) {
      this.dimension = dimension;
      this.pos = pos;
   }

   @Generated
   public String getDimension() {
      return this.dimension;
   }

   @Generated
   public long getPos() {
      return this.pos;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Location)) {
         return false;
      } else {
         Location other = (Location)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getPos() != other.getPos()) {
            return false;
         } else {
            Object this$dimension = this.getDimension();
            Object other$dimension = other.getDimension();
            if (this$dimension == null) {
               if (other$dimension != null) {
                  return false;
               }
            } else if (!this$dimension.equals(other$dimension)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Location;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      long $pos = this.getPos();
      result = result * 59 + (int)($pos >>> 32 ^ $pos);
      Object $dimension = this.getDimension();
      result = result * 59 + ($dimension == null ? 43 : $dimension.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getDimension();
      return "Location(dimension=" + var10000 + ", pos=" + this.getPos() + ")";
   }
}
