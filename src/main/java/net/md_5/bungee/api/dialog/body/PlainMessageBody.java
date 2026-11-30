package net.md_5.bungee.api.dialog.body;

import com.google.common.base.Preconditions;
import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.chat.BaseComponent;

public class PlainMessageBody extends DialogBody {
   private @NonNull BaseComponent contents;
   private Integer width;

   public PlainMessageBody(@NonNull BaseComponent contents) {
      this(contents, (Integer)null);
      if (contents == null) {
         throw new NullPointerException("contents is marked non-null but is null");
      }
   }

   public PlainMessageBody(@NonNull BaseComponent contents, Integer width) {
      super("minecraft:plain_message");
      if (contents == null) {
         throw new NullPointerException("contents is marked non-null but is null");
      } else {
         this.contents = contents;
         this.width(width);
      }
   }

   public void width(Integer width) {
      Preconditions.checkArgument(width == null || width >= 1 && width <= 1024, "width must be between 1 and 1024");
      this.width = width;
   }

   @Generated
   public @NonNull BaseComponent contents() {
      return this.contents;
   }

   @Generated
   public Integer width() {
      return this.width;
   }

   @Generated
   public PlainMessageBody contents(@NonNull BaseComponent contents) {
      if (contents == null) {
         throw new NullPointerException("contents is marked non-null but is null");
      } else {
         this.contents = contents;
         return this;
      }
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "PlainMessageBody(super=" + var10000 + ", contents=" + String.valueOf(this.contents()) + ", width=" + this.width() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PlainMessageBody)) {
         return false;
      } else {
         PlainMessageBody other = (PlainMessageBody)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else {
            Object this$width = this.width();
            Object other$width = other.width();
            if (this$width == null) {
               if (other$width != null) {
                  return false;
               }
            } else if (!this$width.equals(other$width)) {
               return false;
            }

            Object this$contents = this.contents();
            Object other$contents = other.contents();
            if (this$contents == null) {
               if (other$contents != null) {
                  return false;
               }
            } else if (!this$contents.equals(other$contents)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PlainMessageBody;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      Object $width = this.width();
      result = result * 59 + ($width == null ? 43 : $width.hashCode());
      Object $contents = this.contents();
      result = result * 59 + ($contents == null ? 43 : $contents.hashCode());
      return result;
   }
}
