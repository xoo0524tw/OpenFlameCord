package net.md_5.bungee.api.chat;

import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.chat.objects.ChatObject;

public final class ObjectComponent extends BaseComponent {
   private ChatObject object;

   public ObjectComponent(@NonNull ChatObject object) {
      if (object == null) {
         throw new NullPointerException("object is marked non-null but is null");
      } else {
         this.object = object;
      }
   }

   public ObjectComponent(ObjectComponent original) {
      super(original);
      this.setObject(original.object);
   }

   public ObjectComponent duplicate() {
      return new ObjectComponent(this);
   }

   protected void toPlainText(BaseComponent.StringVisitor builder) {
      super.toPlainText(builder);
   }

   protected void toLegacyText(BaseComponent.StringVisitor builder) {
      this.addFormat(builder);
      super.toLegacyText(builder);
   }

   @Generated
   public ChatObject getObject() {
      return this.object;
   }

   @Generated
   public void setObject(ChatObject object) {
      this.object = object;
   }

   @Generated
   public String toString() {
      return "ObjectComponent(object=" + String.valueOf(this.getObject()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ObjectComponent)) {
         return false;
      } else {
         ObjectComponent other = (ObjectComponent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else {
            Object this$object = this.getObject();
            Object other$object = other.getObject();
            if (this$object == null) {
               if (other$object != null) {
                  return false;
               }
            } else if (!this$object.equals(other$object)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ObjectComponent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      Object $object = this.getObject();
      result = result * 59 + ($object == null ? 43 : $object.hashCode());
      return result;
   }
}
