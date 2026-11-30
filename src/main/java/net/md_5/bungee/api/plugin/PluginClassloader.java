package net.md_5.bungee.api.plugin;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.io.ByteStreams;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.CodeSigner;
import java.security.CodeSource;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import java.util.logging.Level;
import java.util.logging.Logger;
import lombok.Generated;
import net.md_5.bungee.api.ProxyServer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.SimpleRemapper;

final class PluginClassloader extends URLClassLoader {
   private static final Set<PluginClassloader> allLoaders = new CopyOnWriteArraySet();
   private final ProxyServer proxy;
   private final PluginDescription desc;
   private final JarFile jar;
   private final Manifest manifest;
   private final URL url;
   private final ClassLoader libraryLoader;
   private Plugin plugin;
   private static final Map<String, String> MAPPINGS;

   public PluginClassloader(ProxyServer proxy, PluginDescription desc, File file, ClassLoader libraryLoader) throws IOException {
      super(new URL[]{file.toURI().toURL()});
      this.proxy = proxy;
      this.desc = desc;
      this.jar = new JarFile(file);
      this.manifest = this.jar.getManifest();
      this.url = file.toURI().toURL();
      this.libraryLoader = libraryLoader;
      allLoaders.add(this);
   }

   protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
      return this.loadClass0(name, resolve, true, true);
   }

   private Class<?> loadClass0(String name, boolean resolve, boolean checkOther, boolean checkLibraries) throws ClassNotFoundException {
      try {
         Class<?> result = super.loadClass(name, resolve);
         if (checkOther || result.getClassLoader() == this) {
            return result;
         }
      } catch (ClassNotFoundException var10) {
      }

      if (checkLibraries && this.libraryLoader != null) {
         try {
            return this.libraryLoader.loadClass(name);
         } catch (ClassNotFoundException var9) {
         }
      }

      if (checkOther) {
         for(PluginClassloader loader : allLoaders) {
            if (loader != this) {
               try {
                  return loader.loadClass0(name, resolve, false, this.proxy.getPluginManager().isTransitiveDepend(this.desc, loader.desc));
               } catch (ClassNotFoundException var8) {
               }
            }
         }
      }

      throw new ClassNotFoundException(name);
   }

   protected Class<?> findClass(String name) throws ClassNotFoundException {
      String path = name.replace('.', '/').concat(".class");
      JarEntry entry = this.jar.getJarEntry(path);
      if (entry != null) {
         byte[] classBytes;
         try {
            InputStream is = this.jar.getInputStream(entry);

            try {
               classBytes = ByteStreams.toByteArray(is);
            } catch (Throwable var9) {
               if (is != null) {
                  try {
                     is.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }
               }

               throw var9;
            }

            if (is != null) {
               is.close();
            }
         } catch (IOException ex) {
            throw new ClassNotFoundException(name, ex);
         }

         try {
            classBytes = remap(classBytes);
         } catch (Exception ex) {
            Logger logger = this.plugin != null ? this.plugin.getLogger() : this.proxy.getLogger();
            logger.log(Level.SEVERE, "Error trying to remap class " + path, ex);
         }

         int dot = name.lastIndexOf(46);
         if (dot != -1) {
            String pkgName = name.substring(0, dot);
            if (this.getPackage(pkgName) == null) {
               try {
                  if (this.manifest != null) {
                     this.definePackage(pkgName, this.manifest, this.url);
                  } else {
                     this.definePackage(pkgName, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (URL)null);
                  }
               } catch (IllegalArgumentException var10) {
                  if (this.getPackage(pkgName) == null) {
                     throw new IllegalStateException("Cannot find package " + pkgName);
                  }
               }
            }
         }

         CodeSigner[] signers = entry.getCodeSigners();
         CodeSource source = new CodeSource(this.url, signers);
         return this.defineClass(name, classBytes, 0, classBytes.length, source);
      } else {
         return super.findClass(name);
      }
   }

   private static byte[] remap(byte[] b) {
      ClassReader cr = new ClassReader(b);
      ClassWriter cw = new ClassWriter(cr, 0);
      cr.accept(new ClassRemapper(cw, new SimpleRemapper(MAPPINGS)), 0);
      return cw.toByteArray();
   }

   public void close() throws IOException {
      try {
         super.close();
      } finally {
         this.jar.close();
      }

   }

   void init(Plugin plugin) {
      Preconditions.checkArgument(plugin != null, "plugin");
      Preconditions.checkArgument(plugin.getClass().getClassLoader() == this, "Plugin has incorrect ClassLoader");
      if (this.plugin != null) {
         throw new IllegalArgumentException("Plugin already initialized!");
      } else {
         this.plugin = plugin;
         plugin.init(this.proxy, this.desc);
      }
   }

   @Generated
   public String toString() {
      return "PluginClassloader(desc=" + String.valueOf(this.desc) + ")";
   }

   static {
      ClassLoader.registerAsParallelCapable();
      MAPPINGS = ImmutableMap.of("net/md_5/bungee/protocol/ChatChain", "net/md_5/bungee/protocol/data/ChatChain", "net/md_5/bungee/protocol/Location", "net/md_5/bungee/protocol/data/Location", "net/md_5/bungee/protocol/NumberFormat", "net/md_5/bungee/protocol/data/NumberFormat", "net/md_5/bungee/protocol/PlayerPublicKey", "net/md_5/bungee/protocol/data/PlayerPublicKey", "net/md_5/bungee/protocol/Property", "net/md_5/bungee/protocol/data/Property", "net/md_5/bungee/protocol/SeenMessages", "net/md_5/bungee/protocol/data/SeenMessages", "net/md_5/bungee/protocol/Either", "net/md_5/bungee/protocol/util/Either", "net/md_5/bungee/protocol/TagUtil", "net/md_5/bungee/protocol/util/TagUtil");
   }
}
