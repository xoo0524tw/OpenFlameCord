package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class StoreCookie extends DefinedPacket {
   private String key;
   private byte[] data;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.key = readString(buf);
      this.data = readArray(buf, 5120);
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeString(this.key, buf);
      writeArray(this.data, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String getKey() {
      return this.key;
   }

   @Generated
   public byte[] getData() {
      return this.data;
   }

   @Generated
   public void setKey(String key) {
      this.key = key;
   }

   @Generated
   public void setData(byte[] data) {
      this.data = data;
   }

   @Generated
   public String toString() {
      String var10000 = this.getKey();
      return "StoreCookie(key=" + var10000 + ", data=" + Arrays.toString(this.getData()) + ")";
   }

   @Generated
   public StoreCookie() {
   }

   @Generated
   public StoreCookie(String key, byte[] data) {
      this.key = key;
      this.data = data;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof StoreCookie)) {
         return false;
      } else {
         StoreCookie other = (StoreCookie)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$key = this.getKey();
            Object other$key = other.getKey();
            if (this$key == null) {
               if (other$key != null) {
                  return false;
               }
            } else if (!this$key.equals(other$key)) {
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
      return other instanceof StoreCookie;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $key = this.getKey();
      result = result * 59 + ($key == null ? 43 : $key.hashCode());
      result = result * 59 + Arrays.hashCode(this.getData());
      return result;
   }
}
