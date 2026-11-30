package net.md_5.bungee.api.chat;

import lombok.Generated;

public final class KeybindComponent extends BaseComponent {
   private String keybind;

   public KeybindComponent(KeybindComponent original) {
      super(original);
      this.setKeybind(original.getKeybind());
   }

   public KeybindComponent(String keybind) {
      this.setKeybind(keybind);
   }

   public KeybindComponent duplicate() {
      return new KeybindComponent(this);
   }

   protected void toPlainText(BaseComponent.StringVisitor builder) {
      builder.append(this.getKeybind());
      super.toPlainText(builder);
   }

   protected void toLegacyText(BaseComponent.StringVisitor builder) {
      this.addFormat(builder);
      builder.append(this.getKeybind());
      super.toLegacyText(builder);
   }

   @Generated
   public String getKeybind() {
      return this.keybind;
   }

   @Generated
   public void setKeybind(String keybind) {
      this.keybind = keybind;
   }

   @Generated
   public String toString() {
      return "KeybindComponent(keybind=" + this.getKeybind() + ")";
   }

   @Generated
   public KeybindComponent() {
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof KeybindComponent)) {
         return false;
      } else {
         KeybindComponent other = (KeybindComponent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else {
            Object this$keybind = this.getKeybind();
            Object other$keybind = other.getKeybind();
            if (this$keybind == null) {
               if (other$keybind != null) {
                  return false;
               }
            } else if (!this$keybind.equals(other$keybind)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof KeybindComponent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      Object $keybind = this.getKeybind();
      result = result * 59 + ($keybind == null ? 43 : $keybind.hashCode());
      return result;
   }
}
