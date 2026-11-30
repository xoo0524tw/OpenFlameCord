package net.md_5.bungee.api.chat;

import lombok.Generated;

public class ClickEventCustom extends ClickEvent {
   private final String payload;

   public ClickEventCustom(String id, String payload) {
      super(ClickEvent.Action.CUSTOM, id);
      this.payload = payload;
   }

   @Generated
   public String getPayload() {
      return this.payload;
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "ClickEventCustom(super=" + var10000 + ", payload=" + this.getPayload() + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ClickEventCustom)) {
         return false;
      } else {
         ClickEventCustom other = (ClickEventCustom)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else {
            Object this$payload = this.getPayload();
            Object other$payload = other.getPayload();
            if (this$payload == null) {
               if (other$payload != null) {
                  return false;
               }
            } else if (!this$payload.equals(other$payload)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ClickEventCustom;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      Object $payload = this.getPayload();
      result = result * 59 + ($payload == null ? 43 : $payload.hashCode());
      return result;
   }
}
