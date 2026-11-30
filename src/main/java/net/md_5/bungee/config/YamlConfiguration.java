package net.md_5.bungee.config;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import lombok.Generated;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.DumperOptions.FlowStyle;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.representer.Represent;
import org.yaml.snakeyaml.representer.Representer;

public class YamlConfiguration extends ConfigurationProvider {
   private final ThreadLocal<Yaml> yaml = new ThreadLocal<Yaml>() {
      protected Yaml initialValue() {
         DumperOptions options = new DumperOptions();
         options.setDefaultFlowStyle(FlowStyle.BLOCK);
         Representer representer = new Representer(options) {
            {
               this.representers.put(Configuration.class, new Represent() {
                  public Node representData(Object data) {
                     return represent(((Configuration)data).self);
                  }
               });
            }
         };
         return new Yaml(new Constructor(new LoaderOptions()), representer, options);
      }
   };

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
      ((Yaml)this.yaml.get()).dump(config.self, writer);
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
      Map<String, Object> map = (Map)((Yaml)this.yaml.get()).loadAs(reader, LinkedHashMap.class);
      if (map == null) {
         map = new LinkedHashMap();
      }

      return new Configuration(map, defaults);
   }

   public Configuration load(InputStream is) {
      return this.load((InputStream)is, (Configuration)null);
   }

   public Configuration load(InputStream is, Configuration defaults) {
      Map<String, Object> map = (Map)((Yaml)this.yaml.get()).loadAs(is, LinkedHashMap.class);
      if (map == null) {
         map = new LinkedHashMap();
      }

      return new Configuration(map, defaults);
   }

   public Configuration load(String string) {
      return this.load((String)string, (Configuration)null);
   }

   public Configuration load(String string, Configuration defaults) {
      Map<String, Object> map = (Map)((Yaml)this.yaml.get()).loadAs(string, LinkedHashMap.class);
      if (map == null) {
         map = new LinkedHashMap();
      }

      return new Configuration(map, defaults);
   }

   @Generated
   YamlConfiguration() {
   }
}
