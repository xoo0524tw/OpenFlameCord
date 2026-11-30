package net.md_5.bungee.nbt.type;

import com.google.common.base.Preconditions;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.md_5.bungee.nbt.Tag;
import net.md_5.bungee.nbt.TypedTag;
import net.md_5.bungee.nbt.exception.NBTFormatException;
import net.md_5.bungee.nbt.limit.NBTLimiter;

public class ListTag implements TypedTag {
   public static final int LIST_HEADER = 12;
   private List<TypedTag> value;
   private byte listType;

   public void read(DataInput input, NBTLimiter limiter) throws IOException {
      limiter.push();
      limiter.countBytes(37L);
      this.listType = input.readByte();
      int length = input.readInt();
      if (length < 0) {
         throw new NBTFormatException("ListTag length cannot be negative");
      } else if (this.listType == 0 && length > 0) {
         throw new NBTFormatException("Missing type in ListTag");
      } else {
         limiter.countBytes((long)length, 4L);
         List<TypedTag> tagList = new ArrayList(length);

         for(int i = 0; i < length; ++i) {
            tagList.add(Tag.readById(this.listType, input, limiter));
         }

         limiter.pop();
         this.value = tagList;
      }
   }

   public void write(DataOutput output) throws IOException {
      Preconditions.checkNotNull(this.value, "list value cannot be null");
      if (this.listType == 0 && !this.value.isEmpty()) {
         throw new NBTFormatException("Missing type in ListTag");
      } else {
         output.writeByte(this.listType);
         output.writeInt(this.value.size());

         for(TypedTag tag : this.value) {
            if (tag.getId() != this.listType) {
               throw new NBTFormatException("ListTag type mismatch");
            }

            tag.write(output);
         }

      }
   }

   public byte getId() {
      return 9;
   }

   public TypedTag get(int index) {
      return (TypedTag)this.value.get(index);
   }

   public int size() {
      return this.value.size();
   }

   @Generated
   public List<TypedTag> getValue() {
      return this.value;
   }

   @Generated
   public byte getListType() {
      return this.listType;
   }

   @Generated
   public void setValue(List<TypedTag> value) {
      this.value = value;
   }

   @Generated
   public void setListType(byte listType) {
      this.listType = listType;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ListTag)) {
         return false;
      } else {
         ListTag other = (ListTag)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getListType() != other.getListType()) {
            return false;
         } else {
            Object this$value = this.getValue();
            Object other$value = other.getValue();
            if (this$value == null) {
               if (other$value != null) {
                  return false;
               }
            } else if (!this$value.equals(other$value)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ListTag;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getListType();
      Object $value = this.getValue();
      result = result * 59 + ($value == null ? 43 : $value.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getValue());
      return "ListTag(value=" + var10000 + ", listType=" + this.getListType() + ")";
   }

   @Generated
   public ListTag() {
   }

   @Generated
   public ListTag(List<TypedTag> value, byte listType) {
      this.value = value;
      this.listType = listType;
   }
}
