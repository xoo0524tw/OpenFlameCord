package net.md_5.bungee.jni;

import com.google.common.io.ByteStreams;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.function.Supplier;
import net.md_5.bungee.jni.cipher.BungeeCipher;

public final class NativeCode<T> {
   private final String name;
   private final Supplier<? extends T> javaImpl;
   private final Supplier<? extends T> nativeImpl;
   private final boolean enableNativeFlag;
   private final boolean extendedSupportCheck;
   private boolean loaded;

   public NativeCode(String name, Supplier<? extends T> javaImpl, Supplier<? extends T> nativeImpl) {
      this(name, javaImpl, nativeImpl, false);
   }

   public NativeCode(String name, Supplier<? extends T> javaImpl, Supplier<? extends T> nativeImpl, boolean extendedSupportCheck) {
      this(name, javaImpl, nativeImpl, extendedSupportCheck, true);
   }

   public NativeCode(String name, Supplier<? extends T> javaImpl, Supplier<? extends T> nativeImpl, boolean extendedSupportCheck, boolean defaultEnabled) {
      this.name = name;
      this.javaImpl = javaImpl;
      this.nativeImpl = nativeImpl;
      this.enableNativeFlag = Boolean.parseBoolean(System.getProperty("net.md_5.bungee.jni." + name + ".enable", String.valueOf(defaultEnabled)));
      this.extendedSupportCheck = extendedSupportCheck;
   }

   public T newInstance() {
      return (T)(this.loaded ? this.nativeImpl.get() : this.javaImpl.get());
   }

   public boolean load() {
      if (this.enableNativeFlag && !this.loaded && isSupported()) {
         String var10000 = this.name;
         String name = var10000 + (isAarch64() ? "-arm" : "");
         String fullName = "bungeecord-" + name;

         try {
            System.loadLibrary(fullName);
            this.loaded = true;
         } catch (Throwable var11) {
         }

         if (!this.loaded) {
            try {
               InputStream soFile = BungeeCipher.class.getClassLoader().getResourceAsStream(name + ".so");

               try {
                  File temp = File.createTempFile(fullName, ".so");
                  temp.deleteOnExit();
                  OutputStream outputStream = new FileOutputStream(temp);

                  try {
                     ByteStreams.copy(soFile, outputStream);
                  } catch (Throwable var10) {
                     try {
                        outputStream.close();
                     } catch (Throwable var9) {
                        var10.addSuppressed(var9);
                     }

                     throw var10;
                  }

                  outputStream.close();
                  System.load(temp.getPath());
                  if (this.extendedSupportCheck) {
                     this.nativeImpl.get();
                  }

                  this.loaded = true;
               } catch (Throwable var12) {
                  if (soFile != null) {
                     try {
                        soFile.close();
                     } catch (Throwable var8) {
                        var12.addSuppressed(var8);
                     }
                  }

                  throw var12;
               }

               if (soFile != null) {
                  soFile.close();
               }
            } catch (IOException var13) {
            } catch (UnsatisfiedLinkError ex) {
               System.out.println("Could not load native library: " + ex.getMessage());
            } catch (NativeCodeException ex) {
               System.out.println("Native library " + name + " is incompatible: " + ex.getMessage());
            }
         }
      }

      return this.loaded;
   }

   public static boolean hasDirectBuffers() {
      ByteBuf directBuffer = null;
      boolean hasMemoryAddress = false;

      try {
         directBuffer = Unpooled.directBuffer();
         hasMemoryAddress = directBuffer.hasMemoryAddress();
      } finally {
         if (directBuffer != null) {
            directBuffer.release();
         }

      }

      return hasMemoryAddress;
   }

   public static boolean isSupported() {
      return isSupportedPlatformAndArch() && hasDirectBuffers();
   }

   private static boolean isSupportedPlatformAndArch() {
      return "Linux".equals(System.getProperty("os.name")) && (isAmd64() || isAarch64());
   }

   private static boolean isAmd64() {
      return "amd64".equals(System.getProperty("os.arch"));
   }

   private static boolean isAarch64() {
      return "aarch64".equals(System.getProperty("os.arch"));
   }
}
