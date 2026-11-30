package net.md_5.bungee.module;

import lombok.Generated;

public class ModuleVersion {
   private final String build;
   private final String git;

   public static ModuleVersion parse(String version) {
      int lastColon = version.lastIndexOf(58);
      int secondLastColon = version.lastIndexOf(58, lastColon - 1);
      if (lastColon != -1 && secondLastColon != -1) {
         String buildNumber = version.substring(lastColon + 1, version.length());
         String gitCommit = version.substring(secondLastColon + 1, lastColon).replaceAll("\"", "");
         return !"unknown".equals(buildNumber) && !"unknown".equals(gitCommit) ? new ModuleVersion(buildNumber, gitCommit) : null;
      } else {
         return null;
      }
   }

   @Generated
   public String getBuild() {
      return this.build;
   }

   @Generated
   public String getGit() {
      return this.git;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ModuleVersion)) {
         return false;
      } else {
         ModuleVersion other = (ModuleVersion)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$build = this.getBuild();
            Object other$build = other.getBuild();
            if (this$build == null) {
               if (other$build != null) {
                  return false;
               }
            } else if (!this$build.equals(other$build)) {
               return false;
            }

            Object this$git = this.getGit();
            Object other$git = other.getGit();
            if (this$git == null) {
               if (other$git != null) {
                  return false;
               }
            } else if (!this$git.equals(other$git)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ModuleVersion;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $build = this.getBuild();
      result = result * 59 + ($build == null ? 43 : $build.hashCode());
      Object $git = this.getGit();
      result = result * 59 + ($git == null ? 43 : $git.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getBuild();
      return "ModuleVersion(build=" + var10000 + ", git=" + this.getGit() + ")";
   }

   @Generated
   private ModuleVersion(String build, String git) {
      this.build = build;
      this.git = git;
   }
}
