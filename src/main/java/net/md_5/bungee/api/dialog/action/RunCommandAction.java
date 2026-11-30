package net.md_5.bungee.api.dialog.action;

import lombok.Generated;
import lombok.NonNull;

public class RunCommandAction implements Action {
   private @NonNull String template;

   @Generated
   public RunCommandAction(@NonNull String template) {
      if (template == null) {
         throw new NullPointerException("template is marked non-null but is null");
      } else {
         this.template = template;
      }
   }

   @Generated
   public @NonNull String template() {
      return this.template;
   }

   @Generated
   public RunCommandAction template(@NonNull String template) {
      if (template == null) {
         throw new NullPointerException("template is marked non-null but is null");
      } else {
         this.template = template;
         return this;
      }
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof RunCommandAction)) {
         return false;
      } else {
         RunCommandAction other = (RunCommandAction)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$template = this.template();
            Object other$template = other.template();
            if (this$template == null) {
               if (other$template != null) {
                  return false;
               }
            } else if (!this$template.equals(other$template)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof RunCommandAction;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $template = this.template();
      result = result * 59 + ($template == null ? 43 : $template.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "RunCommandAction(super=" + var10000 + ", template=" + this.template() + ")";
   }
}
