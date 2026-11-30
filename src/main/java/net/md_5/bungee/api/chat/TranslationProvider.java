package net.md_5.bungee.api.chat;

public interface TranslationProvider {
   String getTranslationKey();

   default TranslatableComponent asTranslatableComponent() {
      return this.asTranslatableComponent((Object[])null);
   }

   default TranslatableComponent asTranslatableComponent(Object... with) {
      return new TranslatableComponent(this, with);
   }
}
