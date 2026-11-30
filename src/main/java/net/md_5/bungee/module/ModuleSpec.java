package net.md_5.bungee.module;

import java.io.File;
import lombok.Generated;

public class ModuleSpec {
   private final String name;
   private final File file;
   private final ModuleSource provider;

   @Generated
   public ModuleSpec(String name, File file, ModuleSource provider) {
      this.name = name;
      this.file = file;
      this.provider = provider;
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public File getFile() {
      return this.file;
   }

   @Generated
   public ModuleSource getProvider() {
      return this.provider;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ModuleSpec)) {
         return false;
      } else {
         ModuleSpec other = (ModuleSpec)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$name = this.getName();
            Object other$name = other.getName();
            if (this$name == null) {
               if (other$name != null) {
                  return false;
               }
            } else if (!this$name.equals(other$name)) {
               return false;
            }

            Object this$file = this.getFile();
            Object other$file = other.getFile();
            if (this$file == null) {
               if (other$file != null) {
                  return false;
               }
            } else if (!this$file.equals(other$file)) {
               return false;
            }

            Object this$provider = this.getProvider();
            Object other$provider = other.getProvider();
            if (this$provider == null) {
               if (other$provider != null) {
                  return false;
               }
            } else if (!this$provider.equals(other$provider)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ModuleSpec;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      Object $file = this.getFile();
      result = result * 59 + ($file == null ? 43 : $file.hashCode());
      Object $provider = this.getProvider();
      result = result * 59 + ($provider == null ? 43 : $provider.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getName();
      return "ModuleSpec(name=" + var10000 + ", file=" + String.valueOf(this.getFile()) + ", provider=" + String.valueOf(this.getProvider()) + ")";
   }
}
