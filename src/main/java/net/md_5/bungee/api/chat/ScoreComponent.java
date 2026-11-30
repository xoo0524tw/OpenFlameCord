package net.md_5.bungee.api.chat;

import lombok.Generated;

public final class ScoreComponent extends BaseComponent {
   private String name;
   private String objective;
   private String value = "";

   public ScoreComponent(String name, String objective) {
      this.setName(name);
      this.setObjective(objective);
   }

   public ScoreComponent(ScoreComponent original) {
      super(original);
      this.setName(original.getName());
      this.setObjective(original.getObjective());
      this.setValue(original.getValue());
   }

   public ScoreComponent duplicate() {
      return new ScoreComponent(this);
   }

   protected void toPlainText(BaseComponent.StringVisitor builder) {
      builder.append(this.value);
      super.toPlainText(builder);
   }

   protected void toLegacyText(BaseComponent.StringVisitor builder) {
      this.addFormat(builder);
      builder.append(this.value);
      super.toLegacyText(builder);
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public String getObjective() {
      return this.objective;
   }

   @Generated
   public String getValue() {
      return this.value;
   }

   @Generated
   public void setName(String name) {
      this.name = name;
   }

   @Generated
   public void setObjective(String objective) {
      this.objective = objective;
   }

   @Generated
   public void setValue(String value) {
      this.value = value;
   }

   @Generated
   public String toString() {
      String var10000 = this.getName();
      return "ScoreComponent(name=" + var10000 + ", objective=" + this.getObjective() + ", value=" + this.getValue() + ")";
   }

   @Generated
   public ScoreComponent(String name, String objective, String value) {
      this.name = name;
      this.objective = objective;
      this.value = value;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ScoreComponent)) {
         return false;
      } else {
         ScoreComponent other = (ScoreComponent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else {
            Object this$name = this.getName();
            Object other$name = other.getName();
            if (this$name == null) {
               if (other$name != null) {
                  return false;
               }
            } else if (!this$name.equals(other$name)) {
               return false;
            }

            Object this$objective = this.getObjective();
            Object other$objective = other.getObjective();
            if (this$objective == null) {
               if (other$objective != null) {
                  return false;
               }
            } else if (!this$objective.equals(other$objective)) {
               return false;
            }

            Object this$value = this.getValue();
            Object other$value = other.getValue();
            if (this$value == null) {
               if (other$value != null) {
                  return false;
               }
            } else if (!this$value.equals(other$value)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ScoreComponent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      Object $objective = this.getObjective();
      result = result * 59 + ($objective == null ? 43 : $objective.hashCode());
      Object $value = this.getValue();
      result = result * 59 + ($value == null ? 43 : $value.hashCode());
      return result;
   }
}
