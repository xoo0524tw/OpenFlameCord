package net.md_5.bungee.serializer.dialog;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.md_5.bungee.api.dialog.Dialog;
import net.md_5.bungee.api.dialog.chat.ShowDialogClickEvent;

public class ShowDialogClickEventSerializer implements JsonDeserializer<ShowDialogClickEvent>, JsonSerializer<ShowDialogClickEvent> {
   public ShowDialogClickEvent deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
      return json.isJsonPrimitive() && json.getAsJsonPrimitive().isString() ? new ShowDialogClickEvent(json.getAsJsonPrimitive().getAsString()) : new ShowDialogClickEvent((Dialog)context.deserialize(json, Dialog.class));
   }

   public JsonElement serialize(ShowDialogClickEvent src, Type typeOfSrc, JsonSerializationContext context) {
      return (JsonElement)(src.getReference() != null ? new JsonPrimitive(src.getReference()) : context.serialize(src.getDialog(), Dialog.class));
   }
}
