package net.md_5.bungee.chat;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Type;
import java.util.Set;
import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ComponentStyle;
import net.md_5.bungee.api.chat.ItemTag;
import net.md_5.bungee.api.chat.KeybindComponent;
import net.md_5.bungee.api.chat.ObjectComponent;
import net.md_5.bungee.api.chat.ScoreComponent;
import net.md_5.bungee.api.chat.SelectorComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.TranslatableComponent;
import net.md_5.bungee.api.chat.hover.content.Content;
import net.md_5.bungee.api.chat.hover.content.Entity;
import net.md_5.bungee.api.chat.hover.content.EntitySerializer;
import net.md_5.bungee.api.chat.hover.content.Item;
import net.md_5.bungee.api.chat.hover.content.ItemSerializer;
import net.md_5.bungee.api.chat.hover.content.Text;
import net.md_5.bungee.api.chat.hover.content.TextSerializer;
import net.md_5.bungee.api.dialog.Dialog;
import net.md_5.bungee.api.dialog.action.Action;
import net.md_5.bungee.api.dialog.chat.ShowDialogClickEvent;
import net.md_5.bungee.serializer.dialog.DialogActionSerializer;
import net.md_5.bungee.serializer.dialog.DialogSerializer;
import net.md_5.bungee.serializer.dialog.ShowDialogClickEventSerializer;
import org.jetbrains.annotations.ApiStatus.Experimental;
import org.jetbrains.annotations.ApiStatus.Internal;

@Experimental
public class VersionedComponentSerializer implements JsonDeserializer<BaseComponent> {
   @Internal
   private final Gson gson;
   @Internal
   private final ChatVersion version;
   @Internal
   private final DialogSerializer dialogSerializer;
   private static final VersionedComponentSerializer v1_16;
   private static final VersionedComponentSerializer v1_21_5;
   @Internal
   public static final ThreadLocal<Set<BaseComponent>> serializedComponents;

   public VersionedComponentSerializer(ChatVersion version) {
      this.version = version;
      this.dialogSerializer = new DialogSerializer(this);
      this.gson = (new GsonBuilder()).registerTypeAdapter(BaseComponent.class, this).registerTypeAdapter(TextComponent.class, new TextComponentSerializer(this)).registerTypeAdapter(TranslatableComponent.class, new TranslatableComponentSerializer(this)).registerTypeAdapter(KeybindComponent.class, new KeybindComponentSerializer(this)).registerTypeAdapter(ScoreComponent.class, new ScoreComponentSerializer(this)).registerTypeAdapter(SelectorComponent.class, new SelectorComponentSerializer(this)).registerTypeAdapter(ObjectComponent.class, new ObjectComponentSerializer(this)).registerTypeAdapter(ComponentStyle.class, new ComponentStyleSerializer()).registerTypeAdapter(Entity.class, new EntitySerializer(this)).registerTypeAdapter(Text.class, new TextSerializer()).registerTypeAdapter(Item.class, new ItemSerializer()).registerTypeAdapter(ItemTag.class, new ItemTag.Serializer()).registerTypeAdapter(Dialog.class, this.dialogSerializer).registerTypeAdapter(ShowDialogClickEvent.class, new ShowDialogClickEventSerializer()).registerTypeAdapter(Action.class, new DialogActionSerializer()).create();
   }

   public static VersionedComponentSerializer forVersion(ChatVersion version) {
      switch (version) {
         case V1_16 -> {
            return v1_16;
         }
         case V1_21_5 -> {
            return v1_21_5;
         }
         default -> throw new IllegalArgumentException("Unknown version " + String.valueOf(version));
      }
   }

   /** @deprecated */
   @Deprecated
   @Internal
   public static VersionedComponentSerializer getDefault() {
      return v1_16;
   }

   public BaseComponent[] parse(String json) {
      JsonElement jsonElement = JsonParser.parseString(json);
      return jsonElement.isJsonArray() ? (BaseComponent[])this.gson.fromJson(jsonElement, BaseComponent[].class) : new BaseComponent[]{(BaseComponent)this.gson.fromJson(jsonElement, BaseComponent.class)};
   }

   public BaseComponent deserialize(String json) {
      JsonElement jsonElement = JsonParser.parseString(json);
      return this.deserialize(jsonElement);
   }

   public BaseComponent deserialize(JsonElement jsonElement) {
      if (jsonElement instanceof JsonPrimitive primitive) {
         if (primitive.isString()) {
            return new TextComponent(primitive.getAsString());
         }
      } else if (jsonElement instanceof JsonArray) {
         BaseComponent[] array = (BaseComponent[])this.gson.fromJson(jsonElement, BaseComponent[].class);
         return TextComponent.fromArray(array);
      }

      return (BaseComponent)this.gson.fromJson(jsonElement, BaseComponent.class);
   }

   public ComponentStyle deserializeStyle(String json) {
      JsonElement jsonElement = JsonParser.parseString(json);
      return this.deserializeStyle(jsonElement);
   }

   public ComponentStyle deserializeStyle(JsonElement jsonElement) {
      return (ComponentStyle)this.gson.fromJson(jsonElement, ComponentStyle.class);
   }

   public JsonElement toJson(BaseComponent component) {
      return this.gson.toJsonTree(component);
   }

   public JsonElement toJson(ComponentStyle style) {
      return this.gson.toJsonTree(style);
   }

   /** @deprecated */
   @Deprecated
   public String toString(Object object) {
      return this.gson.toJson(object);
   }

   /** @deprecated */
   @Deprecated
   public String toString(Content content) {
      return this.gson.toJson(content);
   }

   public String toString(BaseComponent component) {
      return this.gson.toJson(component);
   }

   public String toString(BaseComponent... components) {
      return components.length == 1 ? this.gson.toJson(components[0]) : this.gson.toJson(new TextComponent(components));
   }

   public String toString(ComponentStyle style) {
      return this.gson.toJson(style);
   }

   public BaseComponent deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
      if (json.isJsonPrimitive()) {
         return new TextComponent(json.getAsString());
      } else if (!json.isJsonArray()) {
         JsonObject object = json.getAsJsonObject();
         if (object.has("translate")) {
            return (BaseComponent)context.deserialize(json, TranslatableComponent.class);
         } else if (object.has("keybind")) {
            return (BaseComponent)context.deserialize(json, KeybindComponent.class);
         } else if (object.has("score")) {
            return (BaseComponent)context.deserialize(json, ScoreComponent.class);
         } else if (object.has("selector")) {
            return (BaseComponent)context.deserialize(json, SelectorComponent.class);
         } else {
            return !object.has("player") && !object.has("sprite") ? (BaseComponent)context.deserialize(json, TextComponent.class) : (BaseComponent)context.deserialize(json, ObjectComponent.class);
         }
      } else {
         JsonArray arr = json.getAsJsonArray();
         BaseComponent[] components = new BaseComponent[arr.size()];

         for(int i = 0; i < arr.size(); ++i) {
            components[i] = this.deserialize(arr.get(i), BaseComponent.class, context);
         }

         return TextComponent.fromArray(components);
      }
   }

   @Generated
   public Gson getGson() {
      return this.gson;
   }

   @Generated
   public ChatVersion getVersion() {
      return this.version;
   }

   @Generated
   public DialogSerializer getDialogSerializer() {
      return this.dialogSerializer;
   }

   static {
      v1_16 = new VersionedComponentSerializer(ChatVersion.V1_16);
      v1_21_5 = new VersionedComponentSerializer(ChatVersion.V1_21_5);
      serializedComponents = new ThreadLocal();
   }
}
