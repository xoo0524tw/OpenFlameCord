package net.md_5.bungee.nbt.type;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import lombok.Generated;
import net.md_5.bungee.nbt.TypedTag;
import net.md_5.bungee.nbt.limit.NBTLimiter;

public class ShortTag implements TypedTag {
   private short value;

   public void read(DataInput input, NBTLimiter limiter) throws IOException {
      limiter.countBytes(10L);
      this.value = input.readShort();
   }

   public void write(DataOutput output) throws IOException {
      output.writeShort(this.value);
   }

   public byte getId() {
      return 2;
   }

   @Generated
   public short getValue() {
      return this.value;
   }

   @Generated
   public void setValue(short value) {
      this.value = value;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ShortTag)) {
         return false;
      } else {
         ShortTag other = (ShortTag)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return this.getValue() == other.getValue();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ShortTag;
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
      return "ShortTag(value=" + this.getValue() + ")";
   }

   @Generated
   public ShortTag() {
   }

   @Generated
   public ShortTag(short value) {
      this.value = value;
   }
}
