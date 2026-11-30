package net.md_5.bungee.nbt;

import com.google.common.base.Preconditions;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import lombok.Generated;
import net.md_5.bungee.nbt.limit.NBTLimiter;
import net.md_5.bungee.nbt.type.CompoundTag;

public class NamedTag implements Tag {
   private String name;
   private TypedTag tag;

   public void read(DataInput input, NBTLimiter limiter) throws IOException {
      byte type = input.readByte();
      this.name = CompoundTag.readString(input, limiter);
      this.tag = Tag.readById(type, input, limiter);
   }

   public void write(DataOutput output) throws IOException {
      Preconditions.checkNotNull(this.name, "name cannot be null");
      Preconditions.checkNotNull(this.tag, "tag cannot be null");
      output.writeByte(this.tag.getId());
      CompoundTag.writeString(this.name, output);
      this.tag.write(output);
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public TypedTag getTag() {
      return this.tag;
   }

   @Generated
   public void setName(String name) {
      this.name = name;
   }

   @Generated
   public void setTag(TypedTag tag) {
      this.tag = tag;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof NamedTag)) {
         return false;
      } else {
         NamedTag other = (NamedTag)o;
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

            Object this$tag = this.getTag();
            Object other$tag = other.getTag();
            if (this$tag == null) {
               if (other$tag != null) {
                  return false;
               }
            } else if (!this$tag.equals(other$tag)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof NamedTag;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      Object $tag = this.getTag();
      result = result * 59 + ($tag == null ? 43 : $tag.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getName();
      return "NamedTag(name=" + var10000 + ", tag=" + String.valueOf(this.getTag()) + ")";
   }

   @Generated
   public NamedTag() {
   }

   @Generated
   public NamedTag(String name, TypedTag tag) {
      this.name = name;
      this.tag = tag;
   }
}
