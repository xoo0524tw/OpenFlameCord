package net.md_5.bungee.chat;

import com.google.common.base.Preconditions;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import java.util.Locale;
import lombok.Generated;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ClickEventCustom;
import net.md_5.bungee.api.dialog.chat.ShowDialogClickEvent;

public class ClickEventSerializer {
   public static final ClickEventSerializer OLD;
   public static final ClickEventSerializer NEW;
   public static final ClickEventSerializer DIALOG;
   private final ClickType type;

   public ClickEvent deserialize(JsonObject clickEvent, JsonDeserializationContext context) throws JsonParseException {
      ClickEvent.Action action = ClickEvent.Action.valueOf(clickEvent.get(this.type == ClickEventSerializer.ClickType.DIALOG ? "type" : "action").getAsString().toUpperCase(Locale.ROOT));
      switch (this.type.ordinal()) {
         case 0:
            return new ClickEvent(action, clickEvent.has("value") ? clickEvent.get("value").getAsString() : "");
         case 1:
         case 2:
            switch (action) {
               case OPEN_URL:
                  return new ClickEvent(action, clickEvent.get("url").getAsString());
               case RUN_COMMAND:
               case SUGGEST_COMMAND:
                  return new ClickEvent(action, clickEvent.get("command").getAsString());
               case CHANGE_PAGE:
                  int page = clickEvent.get("page").getAsInt();
                  Preconditions.checkArgument(page >= 0, "Page number has to be positive");
                  return new ClickEvent(action, Integer.toString(page));
               case SHOW_DIALOG:
                  return (ClickEvent)context.deserialize(clickEvent.get("dialog"), ShowDialogClickEvent.class);
               case CUSTOM:
                  return new ClickEventCustom(clickEvent.get("id").getAsString(), clickEvent.has("payload") ? clickEvent.get("payload").getAsString() : null);
               default:
                  return new ClickEvent(action, clickEvent.has("value") ? clickEvent.get("value").getAsString() : "");
            }
         default:
            throw new IllegalArgumentException("Unknown serializer type");
      }
   }

   public JsonElement serialize(ClickEvent src, JsonSerializationContext context) {
      JsonObject clickEvent = new JsonObject();
      String actionName = src.getAction().toString().toLowerCase(Locale.ROOT);
      clickEvent.addProperty(this.type == ClickEventSerializer.ClickType.DIALOG ? "type" : "action", actionName.toLowerCase(Locale.ROOT));
      switch (this.type.ordinal()) {
         case 0:
            clickEvent.addProperty("value", src.getValue());
            return clickEvent;
         case 1:
         case 2:
            ClickEvent.Action action = ClickEvent.Action.valueOf(actionName.toUpperCase(Locale.ROOT));
            switch (action) {
               case OPEN_URL:
                  clickEvent.addProperty("url", src.getValue());
                  return clickEvent;
               case RUN_COMMAND:
               case SUGGEST_COMMAND:
                  clickEvent.addProperty("command", src.getValue());
                  return clickEvent;
               case CHANGE_PAGE:
                  clickEvent.addProperty("page", Integer.parseInt(src.getValue()));
                  return clickEvent;
               case SHOW_DIALOG:
                  clickEvent.add("dialog", context.serialize(src));
                  return clickEvent;
               case CUSTOM:
                  ClickEventCustom custom = (ClickEventCustom)src;
                  clickEvent.addProperty("id", custom.getValue());
                  if (custom.getPayload() != null) {
                     clickEvent.addProperty("payload", custom.getPayload());
                  }

                  return clickEvent;
               default:
                  clickEvent.addProperty("value", src.getValue());
                  return clickEvent;
            }
         default:
            throw new IllegalArgumentException("Unknown serializer type");
      }
   }

   @Generated
   public ClickEventSerializer(ClickType type) {
      this.type = type;
   }

   @Generated
   public ClickType getType() {
      return this.type;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ClickEventSerializer)) {
         return false;
      } else {
         ClickEventSerializer other = (ClickEventSerializer)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$type = this.getType();
            Object other$type = other.getType();
            if (this$type == null) {
               if (other$type != null) {
                  return false;
               }
            } else if (!this$type.equals(other$type)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ClickEventSerializer;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $type = this.getType();
      result = result * 59 + ($type == null ? 43 : $type.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      return "ClickEventSerializer(type=" + String.valueOf(this.getType()) + ")";
   }

   static {
      OLD = new ClickEventSerializer(ClickEventSerializer.ClickType.OLD);
      NEW = new ClickEventSerializer(ClickEventSerializer.ClickType.NEW);
      DIALOG = new ClickEventSerializer(ClickEventSerializer.ClickType.DIALOG);
   }

   public static enum ClickType {
      OLD,
      NEW,
      DIALOG;
   }
}
