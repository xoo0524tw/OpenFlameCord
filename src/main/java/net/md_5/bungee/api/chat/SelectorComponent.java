package net.md_5.bungee.api.chat;

import lombok.Generated;

public final class SelectorComponent extends BaseComponent {
   private String selector;
   private BaseComponent separator;

   public SelectorComponent(SelectorComponent original) {
      super(original);
      this.setSelector(original.getSelector());
      this.setSeparator(original.getSeparator());
   }

   public SelectorComponent(String selector) {
      this.setSelector(selector);
   }

   public SelectorComponent duplicate() {
      return new SelectorComponent(this);
   }

   protected void toPlainText(BaseComponent.StringVisitor builder) {
      builder.append(this.selector);
      super.toPlainText(builder);
   }

   protected void toLegacyText(BaseComponent.StringVisitor builder) {
      this.addFormat(builder);
      builder.append(this.selector);
      super.toLegacyText(builder);
   }

   @Generated
   public String getSelector() {
      return this.selector;
   }

   @Generated
   public BaseComponent getSeparator() {
      return this.separator;
   }

   @Generated
   public void setSelector(String selector) {
      this.selector = selector;
   }

   @Generated
   public void setSeparator(BaseComponent separator) {
      this.separator = separator;
   }

   @Generated
   public String toString() {
      String var10000 = this.getSelector();
      return "SelectorComponent(selector=" + var10000 + ", separator=" + String.valueOf(this.getSeparator()) + ")";
   }

   @Generated
   public SelectorComponent(String selector, BaseComponent separator) {
      this.selector = selector;
      this.separator = separator;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof SelectorComponent)) {
         return false;
      } else {
         SelectorComponent other = (SelectorComponent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else {
            Object this$selector = this.getSelector();
            Object other$selector = other.getSelector();
            if (this$selector == null) {
               if (other$selector != null) {
                  return false;
               }
            } else if (!this$selector.equals(other$selector)) {
               return false;
            }

            Object this$separator = this.getSeparator();
            Object other$separator = other.getSeparator();
            if (this$separator == null) {
               if (other$separator != null) {
                  return false;
               }
            } else if (!this$separator.equals(other$separator)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof SelectorComponent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      Object $selector = this.getSelector();
      result = result * 59 + ($selector == null ? 43 : $selector.hashCode());
      Object $separator = this.getSeparator();
      result = result * 59 + ($separator == null ? 43 : $separator.hashCode());
      return result;
   }
}
