package net.md_5.bungee.api.dialog;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.dialog.body.DialogBody;
import net.md_5.bungee.api.dialog.input.DialogInput;

public final class DialogBase {
   private @NonNull BaseComponent title;
   @SerializedName("external_title")
   private BaseComponent externalTitle;
   private List<DialogInput> inputs;
   private List<DialogBody> body;
   @SerializedName("can_close_with_escape")
   private Boolean canCloseWithEscape;
   private Boolean pause;
   @SerializedName("after_action")
   private AfterAction afterAction;

   public DialogBase(@NonNull BaseComponent title) {
      this(title, (BaseComponent)null, (List)null, (List)null, (Boolean)null, (Boolean)null, (AfterAction)null);
      if (title == null) {
         throw new NullPointerException("title is marked non-null but is null");
      }
   }

   @Generated
   public @NonNull BaseComponent title() {
      return this.title;
   }

   @Generated
   public BaseComponent externalTitle() {
      return this.externalTitle;
   }

   @Generated
   public List<DialogInput> inputs() {
      return this.inputs;
   }

   @Generated
   public List<DialogBody> body() {
      return this.body;
   }

   @Generated
   public Boolean canCloseWithEscape() {
      return this.canCloseWithEscape;
   }

   @Generated
   public Boolean pause() {
      return this.pause;
   }

   @Generated
   public AfterAction afterAction() {
      return this.afterAction;
   }

   @Generated
   public DialogBase title(@NonNull BaseComponent title) {
      if (title == null) {
         throw new NullPointerException("title is marked non-null but is null");
      } else {
         this.title = title;
         return this;
      }
   }

   @Generated
   public DialogBase externalTitle(BaseComponent externalTitle) {
      this.externalTitle = externalTitle;
      return this;
   }

   @Generated
   public DialogBase inputs(List<DialogInput> inputs) {
      this.inputs = inputs;
      return this;
   }

   @Generated
   public DialogBase body(List<DialogBody> body) {
      this.body = body;
      return this;
   }

   @Generated
   public DialogBase canCloseWithEscape(Boolean canCloseWithEscape) {
      this.canCloseWithEscape = canCloseWithEscape;
      return this;
   }

   @Generated
   public DialogBase pause(Boolean pause) {
      this.pause = pause;
      return this;
   }

   @Generated
   public DialogBase afterAction(AfterAction afterAction) {
      this.afterAction = afterAction;
      return this;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof DialogBase)) {
         return false;
      } else {
         DialogBase other = (DialogBase)o;
         Object this$canCloseWithEscape = this.canCloseWithEscape();
         Object other$canCloseWithEscape = other.canCloseWithEscape();
         if (this$canCloseWithEscape == null) {
            if (other$canCloseWithEscape != null) {
               return false;
            }
         } else if (!this$canCloseWithEscape.equals(other$canCloseWithEscape)) {
            return false;
         }

         Object this$pause = this.pause();
         Object other$pause = other.pause();
         if (this$pause == null) {
            if (other$pause != null) {
               return false;
            }
         } else if (!this$pause.equals(other$pause)) {
            return false;
         }

         Object this$title = this.title();
         Object other$title = other.title();
         if (this$title == null) {
            if (other$title != null) {
               return false;
            }
         } else if (!this$title.equals(other$title)) {
            return false;
         }

         Object this$externalTitle = this.externalTitle();
         Object other$externalTitle = other.externalTitle();
         if (this$externalTitle == null) {
            if (other$externalTitle != null) {
               return false;
            }
         } else if (!this$externalTitle.equals(other$externalTitle)) {
            return false;
         }

         Object this$inputs = this.inputs();
         Object other$inputs = other.inputs();
         if (this$inputs == null) {
            if (other$inputs != null) {
               return false;
            }
         } else if (!this$inputs.equals(other$inputs)) {
            return false;
         }

         Object this$body = this.body();
         Object other$body = other.body();
         if (this$body == null) {
            if (other$body != null) {
               return false;
            }
         } else if (!this$body.equals(other$body)) {
            return false;
         }

         Object this$afterAction = this.afterAction();
         Object other$afterAction = other.afterAction();
         if (this$afterAction == null) {
            if (other$afterAction != null) {
               return false;
            }
         } else if (!this$afterAction.equals(other$afterAction)) {
            return false;
         }

         return true;
      }
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $canCloseWithEscape = this.canCloseWithEscape();
      result = result * 59 + ($canCloseWithEscape == null ? 43 : $canCloseWithEscape.hashCode());
      Object $pause = this.pause();
      result = result * 59 + ($pause == null ? 43 : $pause.hashCode());
      Object $title = this.title();
      result = result * 59 + ($title == null ? 43 : $title.hashCode());
      Object $externalTitle = this.externalTitle();
      result = result * 59 + ($externalTitle == null ? 43 : $externalTitle.hashCode());
      Object $inputs = this.inputs();
      result = result * 59 + ($inputs == null ? 43 : $inputs.hashCode());
      Object $body = this.body();
      result = result * 59 + ($body == null ? 43 : $body.hashCode());
      Object $afterAction = this.afterAction();
      result = result * 59 + ($afterAction == null ? 43 : $afterAction.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.title());
      return "DialogBase(title=" + var10000 + ", externalTitle=" + String.valueOf(this.externalTitle()) + ", inputs=" + String.valueOf(this.inputs()) + ", body=" + String.valueOf(this.body()) + ", canCloseWithEscape=" + this.canCloseWithEscape() + ", pause=" + this.pause() + ", afterAction=" + String.valueOf(this.afterAction()) + ")";
   }

   @Generated
   public DialogBase(@NonNull BaseComponent title, BaseComponent externalTitle, List<DialogInput> inputs, List<DialogBody> body, Boolean canCloseWithEscape, Boolean pause, AfterAction afterAction) {
      if (title == null) {
         throw new NullPointerException("title is marked non-null but is null");
      } else {
         this.title = title;
         this.externalTitle = externalTitle;
         this.inputs = inputs;
         this.body = body;
         this.canCloseWithEscape = canCloseWithEscape;
         this.pause = pause;
         this.afterAction = afterAction;
      }
   }

   public static enum AfterAction {
      @SerializedName("close")
      CLOSE,
      @SerializedName("none")
      NONE,
      @SerializedName("wait_for_response")
      WAIT_FOR_RESPONSE;
   }
}
