package net.md_5.bungee.api.scheduler;

import java.util.concurrent.ThreadFactory;
import lombok.Generated;
import net.md_5.bungee.api.plugin.Plugin;

/** @deprecated */
@Deprecated
public class GroupedThreadFactory implements ThreadFactory {
   private final ThreadGroup group;

   public GroupedThreadFactory(Plugin plugin, String name) {
      this.group = new BungeeGroup(name);
   }

   public Thread newThread(Runnable r) {
      return new Thread(this.group, r);
   }

   @Generated
   public ThreadGroup getGroup() {
      return this.group;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof GroupedThreadFactory)) {
         return false;
      } else {
         GroupedThreadFactory other = (GroupedThreadFactory)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$group = this.getGroup();
            Object other$group = other.getGroup();
            if (this$group == null) {
               if (other$group != null) {
                  return false;
               }
            } else if (!this$group.equals(other$group)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof GroupedThreadFactory;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $group = this.getGroup();
      result = result * 59 + ($group == null ? 43 : $group.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      return "GroupedThreadFactory(group=" + String.valueOf(this.getGroup()) + ")";
   }

   public static final class BungeeGroup extends ThreadGroup {
      private BungeeGroup(String name) {
         super(name);
      }
   }
}
