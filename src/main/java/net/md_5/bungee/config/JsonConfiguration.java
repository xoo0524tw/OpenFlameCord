package net.md_5.bungee.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import lombok.Generated;

public class JsonConfiguration extends ConfigurationProvider {
   private final Gson json = (new GsonBuilder()).serializeNulls().setPrettyPrinting().registerTypeAdapter(Configuration.class, new JsonSerializer<Configuration>() {
      public JsonElement serialize(Configuration src, Type typeOfSrc, JsonSerializationContext context) {
         return context.serialize(src.self);
      }
   }).create();

   public void save(Configuration config, File file) throws IOException {
      Writer writer = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8);

      try {
         this.save(config, writer);
      } catch (Throwable var7) {
         try {
            writer.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
         }

         throw var7;
      }

      writer.close();
   }

   public void save(Configuration config, Writer writer) {
      this.json.toJson(config.self, writer);
   }

   public Configuration load(File file) throws IOException {
      return this.load((File)file, (Configuration)null);
   }

   public Configuration load(File file, Configuration defaults) throws IOException {
      FileInputStream is = new FileInputStream(file);

      Configuration var4;
      try {
         var4 = this.load((InputStream)is, defaults);
      } catch (Throwable var7) {
         try {
            is.close();
         } catch (Throwable var6) {
            var7.addSuppressed(var6);
         }

         throw var7;
      }

      is.close();
      return var4;
   }

   public Configuration load(Reader reader) {
      return this.load((Reader)reader, (Configuration)null);
   }

   public Configuration load(Reader reader, Configuration defaults) {
      Map<String, Object> map = (Map)this.json.fromJson(reader, LinkedHashMap.class);
      if (map == null) {
         map = new LinkedHashMap();
      }

      return new Configuration(map, defaults);
   }

   public Configuration load(InputStream is) {
      return this.load((InputStream)is, (Configuration)null);
   }

   public Configuration load(InputStream is, Configuration defaults) {
      return this.load((Reader)(new InputStreamReader(is, StandardCharsets.UTF_8)), defaults);
   }

   public Configuration load(String string) {
      return this.load((String)string, (Configuration)null);
   }

   public Configuration load(String string, Configuration defaults) {
      Map<String, Object> map = (Map)this.json.fromJson(string, LinkedHashMap.class);
      if (map == null) {
         map = new LinkedHashMap();
      }

      return new Configuration(map, defaults);
   }

   @Generated
   JsonConfiguration() {
   }
}
