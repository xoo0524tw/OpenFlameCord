package net.md_5.bungee.nbt.type;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import lombok.Generated;
import net.md_5.bungee.nbt.TypedTag;
import net.md_5.bungee.nbt.limit.NBTLimiter;

public class IntTag implements TypedTag {
   private int value;

   public void read(DataInput input, NBTLimiter limiter) throws IOException {
      limiter.countBytes(12L);
      this.value = input.readInt();
   }

   public void write(DataOutput output) throws IOException {
      output.writeInt(this.value);
   }

   public byte getId() {
      return 3;
   }

   @Generated
   public int getValue() {
      return this.value;
   }

   @Generated
   public void setValue(int value) {
      this.value = value;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof IntTag)) {
         return false;
      } else {
         IntTag other = (IntTag)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return this.getValue() == other.getValue();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof IntTag;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getValue();
      return result;
   }

   @Generated
   public String toString() {
      return "IntTag(value=" + this.getValue() + ")";
   }

   @Generated
   public IntTag() {
   }

   @Generated
   public IntTag(int value) {
      this.value = value;
   }
}
