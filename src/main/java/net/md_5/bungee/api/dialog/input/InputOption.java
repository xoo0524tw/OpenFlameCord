package net.md_5.bungee.api.dialog.input;

import lombok.Generated;
import lombok.NonNull;
import net.md_5.bungee.api.chat.BaseComponent;

public class InputOption {
   private @NonNull String id;
   private BaseComponent display;
   private Boolean initial;

   public InputOption(@NonNull String id) {
      this(id, (BaseComponent)null, (Boolean)null);
      if (id == null) {
         throw new NullPointerException("id is marked non-null but is null");
      }
   }

   @Generated
   public @NonNull String id() {
      return this.id;
   }

   @Generated
   public BaseComponent display() {
      return this.display;
   }

   @Generated
   public Boolean initial() {
      return this.initial;
   }

   @Generated
   public InputOption id(@NonNull String id) {
      if (id == null) {
         throw new NullPointerException("id is marked non-null but is null");
      } else {
         this.id = id;
         return this;
      }
   }

   @Generated
   public InputOption display(BaseComponent display) {
      this.display = display;
      return this;
   }

   @Generated
   public InputOption initial(Boolean initial) {
      this.initial = initial;
      return this;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof InputOption)) {
         return false;
      } else {
         InputOption other = (InputOption)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$initial = this.initial();
            Object other$initial = other.initial();
            if (this$initial == null) {
               if (other$initial != null) {
                  return false;
               }
            } else if (!this$initial.equals(other$initial)) {
               return false;
            }

            Object this$id = this.id();
            Object other$id = other.id();
            if (this$id == null) {
               if (other$id != null) {
                  return false;
               }
            } else if (!this$id.equals(other$id)) {
               return false;
            }

            Object this$display = this.display();
            Object other$display = other.display();
            if (this$display == null) {
               if (other$display != null) {
                  return false;
               }
            } else if (!this$display.equals(other$display)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof InputOption;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $initial = this.initial();
      result = result * 59 + ($initial == null ? 43 : $initial.hashCode());
      Object $id = this.id();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $display = this.display();
      result = result * 59 + ($display == null ? 43 : $display.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.id();
      return "InputOption(id=" + var10000 + ", display=" + String.valueOf(this.display()) + ", initial=" + this.initial() + ")";
   }

   @Generated
   public InputOption(@NonNull String id, BaseComponent display, Boolean initial) {
      if (id == null) {
         throw new NullPointerException("id is marked non-null but is null");
      } else {
         this.id = id;
         this.display = display;
         this.initial = initial;
      }
   }
}
