package net.md_5.bungee.api.chat;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import lombok.Generated;

public final class ItemTag {
   private final String nbt;

   private ItemTag(String nbt) {
      this.nbt = nbt;
   }

   public static ItemTag ofNbt(String nbt) {
      return new ItemTag(nbt);
   }

   @Generated
   private static Builder builder() {
      return new Builder();
   }

   @Generated
   public String toString() {
      return "ItemTag(nbt=" + this.getNbt() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ItemTag)) {
         return false;
      } else {
         ItemTag other = (ItemTag)o;
         Object this$nbt = this.getNbt();
         Object other$nbt = other.getNbt();
         if (this$nbt == null) {
            if (other$nbt != null) {
               return false;
            }
         } else if (!this$nbt.equals(other$nbt)) {
            return false;
         }

         return true;
      }
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $nbt = this.getNbt();
      result = result * 59 + ($nbt == null ? 43 : $nbt.hashCode());
      return result;
   }

   @Generated
   public String getNbt() {
      return this.nbt;
   }

   @Generated
   private static class Builder {
      @Generated
      private String nbt;

      @Generated
      Builder() {
      }

      @Generated
      private Builder nbt(String nbt) {
         this.nbt = nbt;
         return this;
      }

      @Generated
      private ItemTag build() {
         return new ItemTag(this.nbt);
      }

      @Generated
      public String toString() {
         return "ItemTag.Builder(nbt=" + this.nbt + ")";
      }
   }

   public static class Serializer implements JsonSerializer<ItemTag>, JsonDeserializer<ItemTag> {
      public ItemTag deserialize(JsonElement element, Type type, JsonDeserializationContext context) throws JsonParseException {
         return ItemTag.ofNbt(element.getAsJsonPrimitive().getAsString());
      }

      public JsonElement serialize(ItemTag itemTag, Type type, JsonSerializationContext context) {
         return context.serialize(itemTag.getNbt());
      }
   }
}
