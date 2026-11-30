package net.md_5.bungee.nbt.type;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import lombok.Generated;
import net.md_5.bungee.nbt.TypedTag;
import net.md_5.bungee.nbt.limit.NBTLimiter;

public class ByteTag implements TypedTag {
   private byte value;

   public void read(DataInput input, NBTLimiter limiter) throws IOException {
      limiter.countBytes(9L);
      this.value = input.readByte();
   }

   public void write(DataOutput output) throws IOException {
      output.write(this.value);
   }

   public byte getId() {
      return 1;
   }

   @Generated
   public byte getValue() {
      return this.value;
   }

   @Generated
   public void setValue(byte value) {
      this.value = value;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ByteTag)) {
         return false;
      } else {
         ByteTag other = (ByteTag)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return this.getValue() == other.getValue();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ByteTag;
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
      return "ByteTag(value=" + this.getValue() + ")";
   }

   @Generated
   public ByteTag() {
   }

   @Generated
   public ByteTag(byte value) {
      this.value = value;
   }
}
