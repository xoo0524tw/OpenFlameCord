package dev._2lstudios.flamecord.configuration;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;

public class FlameConfig {
   Configuration load(File file) {
      ConfigurationProvider configurationProvider = ConfigurationProvider.getProvider(YamlConfiguration.class);
      if (file.exists() && file.isFile()) {
         try {
            return configurationProvider.load(file);
         } catch (IOException var4) {
         }
      }

      return new Configuration();
   }

   void save(Configuration config, File file) {
      ConfigurationProvider configurationProvider = ConfigurationProvider.getProvider(YamlConfiguration.class);

      try {
         configurationProvider.save(config, file);
      } catch (IOException var5) {
      }

   }

   double setIfUnexistant(String arg1, double arg2, Configuration configuration) {
      return (Double)this.setIfUnexistant(arg1, (Object)arg2, configuration);
   }

   int setIfUnexistant(String arg1, int arg2, Configuration configuration) {
      return (Integer)this.setIfUnexistant(arg1, (Object)arg2, configuration);
   }

   String setIfUnexistant(String arg1, String arg2, Configuration configuration) {
      return (String)this.setIfUnexistant(arg1, (Object)arg2, configuration);
   }

   boolean setIfUnexistant(String arg1, boolean arg2, Configuration configuration) {
      return (Boolean)this.setIfUnexistant(arg1, (Object)arg2, configuration);
   }

   Object setIfUnexistant(String arg1, Object arg2, Configuration configuration) {
      if (!configuration.contains(arg1)) {
         configuration.set(arg1, arg2);
         return arg2;
      } else {
         return configuration.get(arg1);
      }
   }

   Collection<String> setIfUnexistant(String arg1, Collection<String> arg2, Configuration configuration) {
      if (!configuration.contains(arg1)) {
         configuration.set(arg1, new ArrayList(arg2));
         return arg2;
      } else {
         return new HashSet(configuration.getStringList(arg1));
      }
   }

   List<String> setIfUnexistant(String arg1, List<String> arg2, Configuration configuration) {
      if (!configuration.contains(arg1)) {
         configuration.set(arg1, new ArrayList(arg2));
         return arg2;
      } else {
         return configuration.getStringList(arg1);
      }
   }
}
