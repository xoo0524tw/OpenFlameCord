package net.md_5.bungee.api.event;

import java.util.Arrays;
import lombok.Generated;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.plugin.Cancellable;

public class PluginMessageEvent extends TargetedEvent implements Cancellable {
   private boolean cancelled;
   private final String tag;
   private final byte[] data;

   public PluginMessageEvent(Connection sender, Connection receiver, String tag, byte[] data) {
      super(sender, receiver);
      this.tag = tag;
      this.data = data;
   }

   @Generated
   public boolean isCancelled() {
      return this.cancelled;
   }

   @Generated
   public String getTag() {
      return this.tag;
   }

   @Generated
   public byte[] getData() {
      return this.data;
   }

   @Generated
   public void setCancelled(boolean cancelled) {
      this.cancelled = cancelled;
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "PluginMessageEvent(super=" + var10000 + ", cancelled=" + this.isCancelled() + ", tag=" + this.getTag() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PluginMessageEvent)) {
         return false;
      } else {
         PluginMessageEvent other = (PluginMessageEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else if (this.isCancelled() != other.isCancelled()) {
            return false;
         } else {
            Object this$tag = this.getTag();
            Object other$tag = other.getTag();
            if (this$tag == null) {
               if (other$tag != null) {
                  return false;
               }
            } else if (!this$tag.equals(other$tag)) {
               return false;
            }

            if (!Arrays.equals(this.getData(), other.getData())) {
               return false;
            } else {
               return true;
            }
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PluginMessageEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      result = result * 59 + (this.isCancelled() ? 79 : 97);
      Object $tag = this.getTag();
      result = result * 59 + ($tag == null ? 43 : $tag.hashCode());
      result = result * 59 + Arrays.hashCode(this.getData());
      return result;
   }
}
