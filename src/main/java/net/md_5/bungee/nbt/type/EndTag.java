package net.md_5.bungee.nbt.type;

import java.io.DataInput;
import java.io.DataOutput;
import lombok.Generated;
import net.md_5.bungee.nbt.TypedTag;
import net.md_5.bungee.nbt.limit.NBTLimiter;

public class EndTag implements TypedTag {
   public static final EndTag INSTANCE = new EndTag();

   public void read(DataInput input, NBTLimiter limiter) {
      limiter.countBytes(8L);
   }

   public void write(DataOutput output) {
   }

   public byte getId() {
      return 0;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof EndTag)) {
         return false;
      } else {
         EndTag other = (EndTag)o;
         return other.canEqual(this);
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof EndTag;
   }

   @Generated
   public int hashCode() {
      int result = 1;
      return 1;
   }

   @Generated
   public String toString() {
      return "EndTag()";
   }
}
