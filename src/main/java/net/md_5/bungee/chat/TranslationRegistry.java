package net.md_5.bungee.chat;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import lombok.Generated;

public final class TranslationRegistry {
   public static final TranslationRegistry INSTANCE = new TranslationRegistry();
   private final List<TranslationProvider> providers = new LinkedList();

   private void addProvider(TranslationProvider provider) {
      this.providers.add(provider);
   }

   public String translate(String s) {
      for(TranslationProvider provider : this.providers) {
         String translation = provider.translate(s);
         if (translation != null) {
            return translation;
         }
      }

      return s;
   }

   @Generated
   public List<TranslationProvider> getProviders() {
      return this.providers;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof TranslationRegistry)) {
         return false;
      } else {
         TranslationRegistry other = (TranslationRegistry)o;
         Object this$providers = this.getProviders();
         Object other$providers = other.getProviders();
         if (this$providers == null) {
            if (other$providers != null) {
               return false;
            }
         } else if (!this$providers.equals(other$providers)) {
            return false;
         }

         return true;
      }
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $providers = this.getProviders();
      result = result * 59 + ($providers == null ? 43 : $providers.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      return "TranslationRegistry(providers=" + String.valueOf(this.getProviders()) + ")";
   }

   @Generated
   private TranslationRegistry() {
   }

   static {
      try {
         INSTANCE.addProvider(new JsonProvider("/assets/minecraft/lang/en_us.json"));
      } catch (Exception var3) {
      }

      try {
         INSTANCE.addProvider(new JsonProvider("/mojang-translations/en_us.json"));
      } catch (Exception var2) {
      }

      try {
         INSTANCE.addProvider(new ResourceBundleProvider("mojang-translations/en_US"));
      } catch (Exception var1) {
      }

   }

   private static class ResourceBundleProvider implements TranslationProvider {
      private final ResourceBundle bundle;

      public ResourceBundleProvider(String bundlePath) {
         this.bundle = ResourceBundle.getBundle(bundlePath);
      }

      public String translate(String s) {
         return this.bundle.containsKey(s) ? this.bundle.getString(s) : null;
      }

      @Generated
      public ResourceBundle getBundle() {
         return this.bundle;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof ResourceBundleProvider)) {
            return false;
         } else {
            ResourceBundleProvider other = (ResourceBundleProvider)o;
            if (!other.canEqual(this)) {
               return false;
            } else {
               Object this$bundle = this.getBundle();
               Object other$bundle = other.getBundle();
               if (this$bundle == null) {
                  if (other$bundle != null) {
                     return false;
                  }
               } else if (!this$bundle.equals(other$bundle)) {
                  return false;
               }

               return true;
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof ResourceBundleProvider;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         Object $bundle = this.getBundle();
         result = result * 59 + ($bundle == null ? 43 : $bundle.hashCode());
         return result;
      }

      @Generated
      public String toString() {
         return "TranslationRegistry.ResourceBundleProvider(bundle=" + String.valueOf(this.getBundle()) + ")";
      }
   }

   private static class JsonProvider implements TranslationProvider {
      private final Map<String, String> translations = new HashMap();

      public JsonProvider(String resourcePath) throws IOException {
         InputStreamReader rd = new InputStreamReader(JsonProvider.class.getResourceAsStream(resourcePath), StandardCharsets.UTF_8);

         try {
            JsonObject obj = (JsonObject)(new Gson()).fromJson(rd, JsonObject.class);

            for(Map.Entry<String, JsonElement> entries : obj.entrySet()) {
               this.translations.put((String)entries.getKey(), ((JsonElement)entries.getValue()).getAsString());
            }
         } catch (Throwable var7) {
            try {
               rd.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }

            throw var7;
         }

         rd.close();
      }

      public String translate(String s) {
         return (String)this.translations.get(s);
      }

      @Generated
      public Map<String, String> getTranslations() {
         return this.translations;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof JsonProvider)) {
            return false;
         } else {
            JsonProvider other = (JsonProvider)o;
            if (!other.canEqual(this)) {
               return false;
            } else {
               Object this$translations = this.getTranslations();
               Object other$translations = other.getTranslations();
               if (this$translations == null) {
                  if (other$translations != null) {
                     return false;
                  }
               } else if (!this$translations.equals(other$translations)) {
                  return false;
               }

               return true;
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof JsonProvider;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         Object $translations = this.getTranslations();
         result = result * 59 + ($translations == null ? 43 : $translations.hashCode());
         return result;
      }

      @Generated
      public String toString() {
         return "TranslationRegistry.JsonProvider()";
      }
   }

   private interface TranslationProvider {
      String translate(String var1);
   }
}
