package net.md_5.bungee.chat;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ComponentStyle;
import net.md_5.bungee.api.chat.hover.content.Content;

public class ComponentSerializer implements JsonDeserializer<BaseComponent> {
   public static BaseComponent[] parse(String json) {
      return VersionedComponentSerializer.getDefault().parse(json);
   }

   public static BaseComponent deserialize(String json) {
      return VersionedComponentSerializer.getDefault().deserialize(json);
   }

   public static BaseComponent deserialize(JsonElement jsonElement) {
      return VersionedComponentSerializer.getDefault().deserialize(jsonElement);
   }

   public static ComponentStyle deserializeStyle(String json) {
      return VersionedComponentSerializer.getDefault().deserializeStyle(json);
   }

   public static ComponentStyle deserializeStyle(JsonElement jsonElement) {
      return VersionedComponentSerializer.getDefault().deserializeStyle(jsonElement);
   }

   public static JsonElement toJson(BaseComponent component) {
      return VersionedComponentSerializer.getDefault().toJson(component);
   }

   public static JsonElement toJson(ComponentStyle style) {
      return VersionedComponentSerializer.getDefault().toJson(style);
   }

   /** @deprecated */
   @Deprecated
   public static String toString(Object object) {
      return VersionedComponentSerializer.getDefault().toString(object);
   }

   /** @deprecated */
   @Deprecated
   public static String toString(Content content) {
      return VersionedComponentSerializer.getDefault().toString(content);
   }

   public static String toString(BaseComponent component) {
      return VersionedComponentSerializer.getDefault().toString(component);
   }

   public static String toString(BaseComponent... components) {
      return VersionedComponentSerializer.getDefault().toString(components);
   }

   public static String toString(ComponentStyle style) {
      return VersionedComponentSerializer.getDefault().toString(style);
   }

   public BaseComponent deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
      return VersionedComponentSerializer.getDefault().deserialize(json, typeOfT, context);
   }
}
