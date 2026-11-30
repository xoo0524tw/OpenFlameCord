package net.md_5.bungee.nbt.type;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import lombok.Generated;
import net.md_5.bungee.nbt.TypedTag;
import net.md_5.bungee.nbt.limit.NBTLimiter;

public class LongTag implements TypedTag {
   private long value;

   public void read(DataInput input, NBTLimiter limiter) throws IOException {
      limiter.countBytes(16L);
      this.value = input.readLong();
   }

   public void write(DataOutput output) throws IOException {
      output.writeLong(this.value);
   }

   public byte getId() {
      return 4;
   }

   @Generated
   public long getValue() {
      return this.value;
   }

   @Generated
   public void setValue(long value) {
      this.value = value;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof LongTag)) {
         return false;
      } else {
         LongTag other = (LongTag)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return this.getValue() == other.getValue();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof LongTag;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      long $value = this.getValue();
      result = result * 59 + (int)($value >>> 32 ^ $value);
      return result;
   }

   @Generated
   public String toString() {
      return "LongTag(value=" + this.getValue() + ")";
   }

   @Generated
   public LongTag() {
   }

   @Generated
   public LongTag(long value) {
      this.value = value;
   }
}
