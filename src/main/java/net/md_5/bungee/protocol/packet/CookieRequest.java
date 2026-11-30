package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class CookieRequest extends DefinedPacket {
   private String cookie;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.cookie = readString(buf);
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeString(this.cookie, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String getCookie() {
      return this.cookie;
   }

   @Generated
   public void setCookie(String cookie) {
      this.cookie = cookie;
   }

   @Generated
   public String toString() {
      return "CookieRequest(cookie=" + this.getCookie() + ")";
   }

   @Generated
   public CookieRequest() {
   }

   @Generated
   public CookieRequest(String cookie) {
      this.cookie = cookie;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof CookieRequest)) {
         return false;
      } else {
         CookieRequest other = (CookieRequest)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$cookie = this.getCookie();
            Object other$cookie = other.getCookie();
            if (this$cookie == null) {
               if (other$cookie != null) {
                  return false;
               }
            } else if (!this$cookie.equals(other$cookie)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof CookieRequest;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $cookie = this.getCookie();
      result = result * 59 + ($cookie == null ? 43 : $cookie.hashCode());
      return result;
   }
}
