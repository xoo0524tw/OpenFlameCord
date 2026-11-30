package net.md_5.bungee.protocol.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import net.md_5.bungee.nbt.TypedTag;
import net.md_5.bungee.nbt.type.ByteArrayTag;
import net.md_5.bungee.nbt.type.ByteTag;
import net.md_5.bungee.nbt.type.CompoundTag;
import net.md_5.bungee.nbt.type.DoubleTag;
import net.md_5.bungee.nbt.type.EndTag;
import net.md_5.bungee.nbt.type.FloatTag;
import net.md_5.bungee.nbt.type.IntArrayTag;
import net.md_5.bungee.nbt.type.IntTag;
import net.md_5.bungee.nbt.type.ListTag;
import net.md_5.bungee.nbt.type.LongArrayTag;
import net.md_5.bungee.nbt.type.LongTag;
import net.md_5.bungee.nbt.type.ShortTag;
import net.md_5.bungee.nbt.type.StringTag;

public final class TagUtil {
   private static byte nbtTypeOfJson(JsonElement json) {
      if (json instanceof JsonPrimitive jsonPrimitive) {
         if (jsonPrimitive.isNumber()) {
            Number number = json.getAsNumber();
            if (number instanceof Byte) {
               return 1;
            }

            if (number instanceof Short) {
               return 2;
            }

            if (number instanceof Integer) {
               return 3;
            }

            if (number instanceof Long) {
               return 4;
            }

            if (number instanceof Float) {
               return 5;
            }

            if (number instanceof Double) {
               return 6;
            }
         } else {
            if (jsonPrimitive.isString()) {
               return 8;
            }

            if (jsonPrimitive.isBoolean()) {
               return 1;
            }
         }

         throw new IllegalArgumentException("Unknown JSON primitive: " + String.valueOf(jsonPrimitive));
      } else if (json instanceof JsonObject) {
         return 10;
      } else if (!(json instanceof JsonArray)) {
         if (json instanceof JsonNull) {
            return 0;
         } else {
            throw new IllegalArgumentException("Unknown JSON element: " + String.valueOf(json));
         }
      } else {
         JsonArray array = json.getAsJsonArray();
         Byte listType = null;

         for(JsonElement jsonEl : array) {
            byte type = nbtTypeOfJson(jsonEl);
            if (listType == null) {
               listType = type;
            } else if (listType != type) {
               listType = 10;
               break;
            }
         }

         if (listType == null) {
            return 9;
         } else {
            switch (listType) {
               case 1:
                  return 7;
               case 2:
               default:
                  return 9;
               case 3:
                  return 11;
               case 4:
                  return 12;
            }
         }
      }
   }

   public static TypedTag fromJson(JsonElement json) {
      if (json instanceof JsonPrimitive jsonPrimitive) {
         if (jsonPrimitive.isNumber()) {
            Number number = json.getAsNumber();
            if (number instanceof Byte) {
               return new ByteTag((Byte)number);
            }

            if (number instanceof Short) {
               return new ShortTag((Short)number);
            }

            if (number instanceof Integer) {
               return new IntTag((Integer)number);
            }

            if (number instanceof Long) {
               return new LongTag((Long)number);
            }

            if (number instanceof Float) {
               return new FloatTag((Float)number);
            }

            if (number instanceof Double) {
               return new DoubleTag((Double)number);
            }
         } else {
            if (jsonPrimitive.isString()) {
               return new StringTag(jsonPrimitive.getAsString());
            }

            if (jsonPrimitive.isBoolean()) {
               return new ByteTag((byte)(jsonPrimitive.getAsBoolean() ? 1 : 0));
            }
         }

         throw new IllegalArgumentException("Unknown JSON primitive: " + String.valueOf(jsonPrimitive));
      } else if (json instanceof JsonObject) {
         CompoundTag compoundTag = new CompoundTag(new LinkedHashMap());

         for(Map.Entry<String, JsonElement> property : ((JsonObject)json).entrySet()) {
            compoundTag.getValue().put((String)property.getKey(), fromJson((JsonElement)property.getValue()));
         }

         return compoundTag;
      } else if (!(json instanceof JsonArray)) {
         if (json instanceof JsonNull) {
            return EndTag.INSTANCE;
         } else {
            throw new IllegalArgumentException("Unknown JSON element: " + String.valueOf(json));
         }
      } else {
         List<JsonElement> jsonArray = ((JsonArray)json).asList();
         Byte listType = null;

         for(JsonElement jsonEl : jsonArray) {
            byte type = nbtTypeOfJson(jsonEl);
            if (listType == null) {
               listType = type;
            } else if (listType != type) {
               listType = 10;
               break;
            }
         }

         if (listType != null && listType != 0) {
            TypedTag listTag;
            switch (listType) {
               case 1:
                  byte[] bytes = new byte[jsonArray.size()];

                  for(int i = 0; i < bytes.length; ++i) {
                     bytes[i] = (Byte)((JsonElement)jsonArray.get(i)).getAsNumber();
                  }

                  listTag = new ByteArrayTag(bytes);
                  break;
               case 2:
               default:
                  List<TypedTag> tagItems = new ArrayList(jsonArray.size());

                  for(JsonElement jsonEl : jsonArray) {
                     TypedTag subTag = fromJson(jsonEl);
                     if (listType == 10 && !(subTag instanceof CompoundTag)) {
                        CompoundTag wrapper = new CompoundTag(new LinkedHashMap());
                        wrapper.getValue().put("", subTag);
                        subTag = wrapper;
                     }

                     tagItems.add(subTag);
                  }

                  listTag = new ListTag(tagItems, listType);
                  break;
               case 3:
                  int[] ints = new int[jsonArray.size()];

                  for(int i = 0; i < ints.length; ++i) {
                     ints[i] = (Integer)((JsonElement)jsonArray.get(i)).getAsNumber();
                  }

                  listTag = new IntArrayTag(ints);
                  break;
               case 4:
                  long[] longs = new long[jsonArray.size()];

                  for(int i = 0; i < longs.length; ++i) {
                     longs[i] = (Long)((JsonElement)jsonArray.get(i)).getAsNumber();
                  }

                  listTag = new LongArrayTag(longs);
            }

            return listTag;
         } else if (!jsonArray.isEmpty()) {
            throw new IllegalArgumentException("Invalid end tag in json array: " + String.valueOf(json));
         } else {
            return new ListTag(Collections.emptyList(), (byte)0);
         }
      }
   }

   public static JsonElement toJson(TypedTag tag) {
      switch (tag.getId()) {
         case 0:
            return JsonNull.INSTANCE;
         case 1:
            return new JsonPrimitive(((ByteTag)tag).getValue());
         case 2:
            return new JsonPrimitive(((ShortTag)tag).getValue());
         case 3:
            return new JsonPrimitive(((IntTag)tag).getValue());
         case 4:
            return new JsonPrimitive(((LongTag)tag).getValue());
         case 5:
            return new JsonPrimitive(((FloatTag)tag).getValue());
         case 6:
            return new JsonPrimitive(((DoubleTag)tag).getValue());
         case 7:
            byte[] byteArray = ((ByteArrayTag)tag).getValue();
            JsonArray jsonByteArray = new JsonArray(byteArray.length);

            for(byte b : byteArray) {
               jsonByteArray.add(new JsonPrimitive(b));
            }

            return jsonByteArray;
         case 8:
            return new JsonPrimitive(((StringTag)tag).getValue());
         case 9:
            List<TypedTag> items = ((ListTag)tag).getValue();
            JsonArray jsonList = new JsonArray(items.size());

            for(TypedTag subTag : items) {
               if (subTag instanceof CompoundTag compound) {
                  if (compound.getValue().size() == 1) {
                     TypedTag first = (TypedTag)compound.getValue().get("");
                     if (first != null) {
                        jsonList.add(toJson(first));
                        continue;
                     }
                  }
               }

               jsonList.add(toJson(subTag));
            }

            return jsonList;
         case 10:
            JsonObject jsonObject = new JsonObject();
            CompoundTag compoundTag = (CompoundTag)tag;
            compoundTag.getValue().forEach((key, value) -> jsonObject.add(key, toJson(value)));
            return jsonObject;
         case 11:
            int[] intArray = ((IntArrayTag)tag).getValue();
            JsonArray jsonIntArray = new JsonArray(intArray.length);

            for(int i : intArray) {
               jsonIntArray.add(new JsonPrimitive(i));
            }

            return jsonIntArray;
         case 12:
            long[] longArray = ((LongArrayTag)tag).getValue();
            JsonArray jsonLongArray = new JsonArray(longArray.length);

            for(long l : longArray) {
               jsonLongArray.add(new JsonPrimitive(l));
            }

            return jsonLongArray;
         default:
            throw new IllegalArgumentException("Unknown NBT tag: " + String.valueOf(tag));
      }
   }

   @Generated
   private TagUtil() {
   }
}
