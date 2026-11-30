package net.md_5.bungee.api.plugin;

import java.io.File;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import lombok.Generated;

public class PluginDescription {
   private String name;
   private String main;
   private String version;
   private String author;
   private Set<String> depends = new HashSet();
   private Set<String> softDepends = new HashSet();
   private File file = null;
   private String description = null;
   private List<String> libraries = new LinkedList();

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public String getMain() {
      return this.main;
   }

   @Generated
   public String getVersion() {
      return this.version;
   }

   @Generated
   public String getAuthor() {
      return this.author;
   }

   @Generated
   public Set<String> getDepends() {
      return this.depends;
   }

   @Generated
   public Set<String> getSoftDepends() {
      return this.softDepends;
   }

   @Generated
   public File getFile() {
      return this.file;
   }

   @Generated
   public String getDescription() {
      return this.description;
   }

   @Generated
   public List<String> getLibraries() {
      return this.libraries;
   }

   @Generated
   public void setName(String name) {
      this.name = name;
   }

   @Generated
   public void setMain(String main) {
      this.main = main;
   }

   @Generated
   public void setVersion(String version) {
      this.version = version;
   }

   @Generated
   public void setAuthor(String author) {
      this.author = author;
   }

   @Generated
   public void setDepends(Set<String> depends) {
      this.depends = depends;
   }

   @Generated
   public void setSoftDepends(Set<String> softDepends) {
      this.softDepends = softDepends;
   }

   @Generated
   public void setFile(File file) {
      this.file = file;
   }

   @Generated
   public void setDescription(String description) {
      this.description = description;
   }

   @Generated
   public void setLibraries(List<String> libraries) {
      this.libraries = libraries;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PluginDescription)) {
         return false;
      } else {
         PluginDescription other = (PluginDescription)o;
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

            Object this$main = this.getMain();
            Object other$main = other.getMain();
            if (this$main == null) {
               if (other$main != null) {
                  return false;
               }
            } else if (!this$main.equals(other$main)) {
               return false;
            }

            Object this$version = this.getVersion();
            Object other$version = other.getVersion();
            if (this$version == null) {
               if (other$version != null) {
                  return false;
               }
            } else if (!this$version.equals(other$version)) {
               return false;
            }

            Object this$author = this.getAuthor();
            Object other$author = other.getAuthor();
            if (this$author == null) {
               if (other$author != null) {
                  return false;
               }
            } else if (!this$author.equals(other$author)) {
               return false;
            }

            Object this$depends = this.getDepends();
            Object other$depends = other.getDepends();
            if (this$depends == null) {
               if (other$depends != null) {
                  return false;
               }
            } else if (!this$depends.equals(other$depends)) {
               return false;
            }

            Object this$softDepends = this.getSoftDepends();
            Object other$softDepends = other.getSoftDepends();
            if (this$softDepends == null) {
               if (other$softDepends != null) {
                  return false;
               }
            } else if (!this$softDepends.equals(other$softDepends)) {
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

            Object this$description = this.getDescription();
            Object other$description = other.getDescription();
            if (this$description == null) {
               if (other$description != null) {
                  return false;
               }
            } else if (!this$description.equals(other$description)) {
               return false;
            }

            Object this$libraries = this.getLibraries();
            Object other$libraries = other.getLibraries();
            if (this$libraries == null) {
               if (other$libraries != null) {
                  return false;
               }
            } else if (!this$libraries.equals(other$libraries)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PluginDescription;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      Object $main = this.getMain();
      result = result * 59 + ($main == null ? 43 : $main.hashCode());
      Object $version = this.getVersion();
      result = result * 59 + ($version == null ? 43 : $version.hashCode());
      Object $author = this.getAuthor();
      result = result * 59 + ($author == null ? 43 : $author.hashCode());
      Object $depends = this.getDepends();
      result = result * 59 + ($depends == null ? 43 : $depends.hashCode());
      Object $softDepends = this.getSoftDepends();
      result = result * 59 + ($softDepends == null ? 43 : $softDepends.hashCode());
      Object $file = this.getFile();
      result = result * 59 + ($file == null ? 43 : $file.hashCode());
      Object $description = this.getDescription();
      result = result * 59 + ($description == null ? 43 : $description.hashCode());
      Object $libraries = this.getLibraries();
      result = result * 59 + ($libraries == null ? 43 : $libraries.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getName();
      return "PluginDescription(name=" + var10000 + ", main=" + this.getMain() + ", version=" + this.getVersion() + ", author=" + this.getAuthor() + ", depends=" + String.valueOf(this.getDepends()) + ", softDepends=" + String.valueOf(this.getSoftDepends()) + ", file=" + String.valueOf(this.getFile()) + ", description=" + this.getDescription() + ", libraries=" + String.valueOf(this.getLibraries()) + ")";
   }

   @Generated
   public PluginDescription() {
   }

   @Generated
   public PluginDescription(String name, String main, String version, String author, Set<String> depends, Set<String> softDepends, File file, String description, List<String> libraries) {
      this.name = name;
      this.main = main;
      this.version = version;
      this.author = author;
      this.depends = depends;
      this.softDepends = softDepends;
      this.file = file;
      this.description = description;
      this.libraries = libraries;
   }
}
