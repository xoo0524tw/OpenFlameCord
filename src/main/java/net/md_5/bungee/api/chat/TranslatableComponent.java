package net.md_5.bungee.api.chat;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import net.md_5.bungee.chat.TranslationRegistry;

public final class TranslatableComponent extends BaseComponent {
   private static final Pattern FORMAT = Pattern.compile("%(?:(\\d+)\\$)?([A-Za-z%]|$)");
   private String translate;
   private List<BaseComponent> with;
   private String fallback;

   public TranslatableComponent(TranslatableComponent original) {
      super(original);
      this.setTranslate(original.getTranslate());
      this.setFallback(original.getFallback());
      if (original.getWith() != null) {
         List<BaseComponent> temp = new ArrayList();

         for(BaseComponent baseComponent : original.getWith()) {
            temp.add(baseComponent.duplicate());
         }

         this.setWith(temp);
      }

   }

   public TranslatableComponent(String translate, Object... with) {
      this.setTranslate(translate);
      if (with != null && with.length != 0) {
         List<BaseComponent> temp = new ArrayList();

         for(Object w : with) {
            if (w instanceof BaseComponent) {
               temp.add((BaseComponent)w);
            } else {
               temp.add(new TextComponent(String.valueOf(w)));
            }
         }

         this.setWith(temp);
      }

   }

   public TranslatableComponent(TranslationProvider translatable, Object... with) {
      this(translatable.getTranslationKey(), with);
   }

   public TranslatableComponent duplicate() {
      return new TranslatableComponent(this);
   }

   public void setWith(List<BaseComponent> components) {
      for(BaseComponent component : components) {
         component.parent = this;
      }

      this.with = components;
   }

   public void addWith(String text) {
      this.addWith((BaseComponent)(new TextComponent(text)));
   }

   public void addWith(BaseComponent component) {
      if (this.with == null) {
         this.with = new ArrayList();
      }

      component.parent = this;
      this.with.add(component);
   }

   protected void toPlainText(BaseComponent.StringVisitor builder) {
      this.convert(builder, false);
      super.toPlainText(builder);
   }

   protected void toLegacyText(BaseComponent.StringVisitor builder) {
      this.convert(builder, true);
      super.toLegacyText(builder);
   }

   private void convert(BaseComponent.StringVisitor builder, boolean applyFormat) {
      String trans = TranslationRegistry.INSTANCE.translate(this.translate);
      if (trans.equals(this.translate) && this.fallback != null) {
         trans = this.fallback;
      }

      Matcher matcher = FORMAT.matcher(trans);
      int position = 0;
      int i = 0;

      while(matcher.find(position)) {
         int pos = matcher.start();
         if (pos != position) {
            if (applyFormat) {
               this.addFormat(builder);
            }

            builder.append(trans.substring(position, pos));
         }

         position = matcher.end();
         String formatCode = matcher.group(2);
         switch (formatCode.charAt(0)) {
            case '%':
               if (applyFormat) {
                  this.addFormat(builder);
               }

               builder.append((Object)'%');
               break;
            case 'd':
            case 's':
               String withIndex = matcher.group(1);
               BaseComponent withComponent = (BaseComponent)this.with.get(withIndex != null ? Integer.parseInt(withIndex) - 1 : i++);
               if (applyFormat) {
                  withComponent.toLegacyText(builder);
               } else {
                  withComponent.toPlainText(builder);
               }
         }
      }

      if (trans.length() != position) {
         if (applyFormat) {
            this.addFormat(builder);
         }

         builder.append(trans.substring(position, trans.length()));
      }

   }

   @Generated
   public String getTranslate() {
      return this.translate;
   }

   @Generated
   public List<BaseComponent> getWith() {
      return this.with;
   }

   @Generated
   public String getFallback() {
      return this.fallback;
   }

   @Generated
   public void setTranslate(String translate) {
      this.translate = translate;
   }

   @Generated
   public void setFallback(String fallback) {
      this.fallback = fallback;
   }

   @Generated
   public String toString() {
      String var10000 = this.getTranslate();
      return "TranslatableComponent(translate=" + var10000 + ", with=" + String.valueOf(this.getWith()) + ", fallback=" + this.getFallback() + ")";
   }

   @Generated
   public TranslatableComponent() {
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof TranslatableComponent)) {
         return false;
      } else {
         TranslatableComponent other = (TranslatableComponent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else {
            Object this$translate = this.getTranslate();
            Object other$translate = other.getTranslate();
            if (this$translate == null) {
               if (other$translate != null) {
                  return false;
               }
            } else if (!this$translate.equals(other$translate)) {
               return false;
            }

            Object this$with = this.getWith();
            Object other$with = other.getWith();
            if (this$with == null) {
               if (other$with != null) {
                  return false;
               }
            } else if (!this$with.equals(other$with)) {
               return false;
            }

            Object this$fallback = this.getFallback();
            Object other$fallback = other.getFallback();
            if (this$fallback == null) {
               if (other$fallback != null) {
                  return false;
               }
            } else if (!this$fallback.equals(other$fallback)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof TranslatableComponent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      Object $translate = this.getTranslate();
      result = result * 59 + ($translate == null ? 43 : $translate.hashCode());
      Object $with = this.getWith();
      result = result * 59 + ($with == null ? 43 : $with.hashCode());
      Object $fallback = this.getFallback();
      result = result * 59 + ($fallback == null ? 43 : $fallback.hashCode());
      return result;
   }
}
