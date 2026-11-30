package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class CookieResponse extends DefinedPacket {
   private String cookie;
   private byte[] data;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.cookie = readString(buf);
      this.data = (byte[])readNullable((read) -> DefinedPacket.readArray(read, 5120), buf);
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeString(this.cookie, buf);
      writeNullable(this.data, DefinedPacket::writeArray, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String getCookie() {
      return this.cookie;
   }

   @Generated
   public byte[] getData() {
      return this.data;
   }

   @Generated
   public void setCookie(String cookie) {
      this.cookie = cookie;
   }

   @Generated
   public void setData(byte[] data) {
      this.data = data;
   }

   @Generated
   public String toString() {
      String var10000 = this.getCookie();
      return "CookieResponse(cookie=" + var10000 + ", data=" + Arrays.toString(this.getData()) + ")";
   }

   @Generated
   public CookieResponse() {
   }

   @Generated
   public CookieResponse(String cookie, byte[] data) {
      this.cookie = cookie;
      this.data = data;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof CookieResponse)) {
         return false;
      } else {
         CookieResponse other = (CookieResponse)o;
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

            if (!Arrays.equals(this.getData(), other.getData())) {
               return false;
            } else {
               return true;
            }
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof CookieResponse;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $cookie = this.getCookie();
      result = result * 59 + ($cookie == null ? 43 : $cookie.hashCode());
      result = result * 59 + Arrays.hashCode(this.getData());
      return result;
   }
}
