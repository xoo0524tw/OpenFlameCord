package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;

public class StatusResponse extends DefinedPacket {
   private String response;

   public void read(ByteBuf buf) {
      this.response = readString(buf);
   }

   public void write(ByteBuf buf) {
      writeString(this.response, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String getResponse() {
      return this.response;
   }

   @Generated
   public void setResponse(String response) {
      this.response = response;
   }

   @Generated
   public String toString() {
      return "StatusResponse(response=" + this.getResponse() + ")";
   }

   @Generated
   public StatusResponse() {
   }

   @Generated
   public StatusResponse(String response) {
      this.response = response;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof StatusResponse)) {
         return false;
      } else {
         StatusResponse other = (StatusResponse)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$response = this.getResponse();
            Object other$response = other.getResponse();
            if (this$response == null) {
               if (other$response != null) {
                  return false;
               }
            } else if (!this$response.equals(other$response)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof StatusResponse;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $response = this.getResponse();
      result = result * 59 + ($response == null ? 43 : $response.hashCode());
      return result;
   }
}
