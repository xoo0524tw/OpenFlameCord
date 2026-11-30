package net.md_5.bungee.api;

import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.chat.BaseComponent;

public final class ServerLink {
   private final LinkType type;
   private final BaseComponent label;
   private final @NonNull String url;

   public ServerLink(@NonNull LinkType type, @NonNull String url) {
      if (type == null) {
         throw new NullPointerException("type is marked non-null but is null");
      } else if (url == null) {
         throw new NullPointerException("url is marked non-null but is null");
      } else {
         this.type = type;
         this.label = null;
         this.url = url;
      }
   }

   public ServerLink(@NonNull BaseComponent label, @NonNull String url) {
      if (label == null) {
         throw new NullPointerException("label is marked non-null but is null");
      } else if (url == null) {
         throw new NullPointerException("url is marked non-null but is null");
      } else {
         this.type = null;
         this.label = label;
         this.url = url;
      }
   }

   @Generated
   public LinkType getType() {
      return this.type;
   }

   @Generated
   public BaseComponent getLabel() {
      return this.label;
   }

   @Generated
   public @NonNull String getUrl() {
      return this.url;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ServerLink)) {
         return false;
      } else {
         ServerLink other = (ServerLink)o;
         Object this$type = this.getType();
         Object other$type = other.getType();
         if (this$type == null) {
            if (other$type != null) {
               return false;
            }
         } else if (!this$type.equals(other$type)) {
            return false;
         }

         Object this$label = this.getLabel();
         Object other$label = other.getLabel();
         if (this$label == null) {
            if (other$label != null) {
               return false;
            }
         } else if (!this$label.equals(other$label)) {
            return false;
         }

         Object this$url = this.getUrl();
         Object other$url = other.getUrl();
         if (this$url == null) {
            if (other$url != null) {
               return false;
            }
         } else if (!this$url.equals(other$url)) {
            return false;
         }

         return true;
      }
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $type = this.getType();
      result = result * 59 + ($type == null ? 43 : $type.hashCode());
      Object $label = this.getLabel();
      result = result * 59 + ($label == null ? 43 : $label.hashCode());
      Object $url = this.getUrl();
      result = result * 59 + ($url == null ? 43 : $url.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getType());
      return "ServerLink(type=" + var10000 + ", label=" + String.valueOf(this.getLabel()) + ", url=" + this.getUrl() + ")";
   }

   @Generated
   private ServerLink(LinkType type, BaseComponent label, @NonNull String url) {
      if (url == null) {
         throw new NullPointerException("url is marked non-null but is null");
      } else {
         this.type = type;
         this.label = label;
         this.url = url;
      }
   }

   public static enum LinkType {
      REPORT_BUG,
      COMMUNITY_GUIDELINES,
      SUPPORT,
      STATUS,
      FEEDBACK,
      COMMUNITY,
      WEBSITE,
      FORUMS,
      NEWS,
      ANNOUNCEMENTS;
   }
}
