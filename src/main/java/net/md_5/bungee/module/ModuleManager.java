package net.md_5.bungee.module;

import com.google.common.base.Preconditions;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.PluginDescription;
import net.md_5.bungee.util.CaseInsensitiveMap;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.DumperOptions.FlowStyle;

public class ModuleManager {
   private final Map<String, ModuleSource> knownSources = new HashMap();

   public ModuleManager() {
      this.knownSources.put("jenkins", new JenkinsModuleSource());
   }

   public void load(ProxyServer proxy, File moduleDirectory) throws Exception {
      moduleDirectory.mkdir();
      ModuleVersion bungeeVersion = ModuleVersion.parse(proxy.getVersion());
      if (bungeeVersion == null) {
         proxy.getLogger().warning("Couldn't detect bungee version. Custom build?");
      } else {
         List<ModuleSpec> modules = new ArrayList();
         File configFile = new File("modules.yml");
         DumperOptions options = new DumperOptions();
         options.setDefaultFlowStyle(FlowStyle.BLOCK);
         Yaml yaml = new Yaml(options);
         configFile.createNewFile();
         InputStream is = new FileInputStream(configFile);

         Map<String, Object> config;
         try {
            config = (Map)yaml.load(is);
         } catch (Throwable var21) {
            try {
               is.close();
            } catch (Throwable var19) {
               var21.addSuppressed(var19);
            }

            throw var21;
         }

         is.close();
         if (config == null) {
            config = new CaseInsensitiveMap();
         } else {
            config = new CaseInsensitiveMap(config);
         }

         List<String> moduleLocations = new ArrayList<>();
         Object readModules = config.get("modules");
         if (readModules != null) {
            moduleLocations.addAll((Collection<? extends String>)readModules);
         }

         int version = config.containsKey("version") ? (Integer)config.get("version") : 0;
         switch (version) {
            case 0:
               moduleLocations.add("jenkins://cmd_alert");
               moduleLocations.add("jenkins://cmd_find");
               moduleLocations.add("jenkins://cmd_list");
               moduleLocations.add("jenkins://cmd_send");
               moduleLocations.add("jenkins://cmd_server");
            case 1:
               moduleLocations.add("jenkins://reconnect_yaml");
            default:
               config.put("modules", moduleLocations);
               config.put("version", 2);
               FileWriter wr = new FileWriter(configFile);

               try {
                  yaml.dump(config, wr);
               } catch (Throwable var20) {
                  try {
                     wr.close();
                  } catch (Throwable var18) {
                     var20.addSuppressed(var18);
                  }

                  throw var20;
               }

               wr.close();

               for(String s : (List<String>)config.get("modules")) {
                  URI uri = new URI(s);
                  ModuleSource source = (ModuleSource)this.knownSources.get(uri.getScheme());
                  if (source == null) {
                     proxy.getLogger().warning("Unknown module source: " + s);
                  } else {
                     String name = uri.getAuthority();
                     if (name == null) {
                        proxy.getLogger().warning("Unknown module host: " + s);
                     } else {
                        ModuleSpec spec = new ModuleSpec(name, new File(moduleDirectory, name + ".jar"), source);
                        modules.add(spec);
                        proxy.getLogger().info("Discovered module: " + String.valueOf(spec));
                     }
                  }
               }

               for(ModuleSpec module : modules) {
                  ModuleVersion moduleVersion = module.getFile().exists() ? this.getVersion(module.getFile()) : null;
                  if (!bungeeVersion.equals(moduleVersion)) {
                     Logger var10000 = proxy.getLogger();
                     String var10001 = String.valueOf(moduleVersion);
                     var10000.info("Attempting to update plugin from " + var10001 + " to " + String.valueOf(bungeeVersion));
                     module.getProvider().retrieve(module, bungeeVersion);
                  }
               }

         }
      }
   }

   private ModuleVersion getVersion(File file) {
      try {
         JarFile jar = new JarFile(file);

         ModuleVersion var6;
         try {
            JarEntry pdf = jar.getJarEntry("plugin.yml");
            Preconditions.checkNotNull(pdf, "Plugin must have a plugin.yml");
            InputStream in = jar.getInputStream(pdf);

            try {
               PluginDescription desc = (PluginDescription)(new Yaml()).loadAs(in, PluginDescription.class);
               var6 = ModuleVersion.parse(desc.getVersion());
            } catch (Throwable var9) {
               if (in != null) {
                  try {
                     in.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }
               }

               throw var9;
            }

            if (in != null) {
               in.close();
            }
         } catch (Throwable var10) {
            try {
               jar.close();
            } catch (Throwable var7) {
               var10.addSuppressed(var7);
            }

            throw var10;
         }

         jar.close();
         return var6;
      } catch (Exception ex) {
         ProxyServer.getInstance().getLogger().log(Level.WARNING, "Could not check module from file " + String.valueOf(file), ex);
         return null;
      }
   }
}
