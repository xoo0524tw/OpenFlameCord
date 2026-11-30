package dev._2lstudios.flamecord;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Arrays;
import lombok.Generated;

public class WrappedArgumentType implements ArgumentType<Object> {
   public final String actualKey;
   public final int actualIntKey;
   public final byte[] actualPayload;

   public Object parse(StringReader stringReader) throws CommandSyntaxException {
      throw new UnsupportedOperationException("Not supported.");
   }

   @Generated
   public WrappedArgumentType(String actualKey, int actualIntKey, byte[] actualPayload) {
      this.actualKey = actualKey;
      this.actualIntKey = actualIntKey;
      this.actualPayload = actualPayload;
   }

   @Generated
   public String getActualKey() {
      return this.actualKey;
   }

   @Generated
   public int getActualIntKey() {
      return this.actualIntKey;
   }

   @Generated
   public byte[] getActualPayload() {
      return this.actualPayload;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof WrappedArgumentType)) {
         return false;
      } else {
         WrappedArgumentType other = (WrappedArgumentType)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getActualIntKey() != other.getActualIntKey()) {
            return false;
         } else {
            Object this$actualKey = this.getActualKey();
            Object other$actualKey = other.getActualKey();
            if (this$actualKey == null) {
               if (other$actualKey != null) {
                  return false;
               }
            } else if (!this$actualKey.equals(other$actualKey)) {
               return false;
            }

            if (!Arrays.equals(this.getActualPayload(), other.getActualPayload())) {
               return false;
            } else {
               return true;
            }
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof WrappedArgumentType;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getActualIntKey();
      Object $actualKey = this.getActualKey();
      result = result * 59 + ($actualKey == null ? 43 : $actualKey.hashCode());
      result = result * 59 + Arrays.hashCode(this.getActualPayload());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getActualKey();
      return "WrappedArgumentType(actualKey=" + var10000 + ", actualIntKey=" + this.getActualIntKey() + ", actualPayload=" + Arrays.toString(this.getActualPayload()) + ")";
   }
}
