package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Transfer extends DefinedPacket {
   private String host;
   private int port;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.host = readString(buf);
      this.port = readVarInt(buf);
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeString(this.host, buf);
      writeVarInt(this.port, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String getHost() {
      return this.host;
   }

   @Generated
   public int getPort() {
      return this.port;
   }

   @Generated
   public void setHost(String host) {
      this.host = host;
   }

   @Generated
   public void setPort(int port) {
      this.port = port;
   }

   @Generated
   public String toString() {
      String var10000 = this.getHost();
      return "Transfer(host=" + var10000 + ", port=" + this.getPort() + ")";
   }

   @Generated
   public Transfer() {
   }

   @Generated
   public Transfer(String host, int port) {
      this.host = host;
      this.port = port;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Transfer)) {
         return false;
      } else {
         Transfer other = (Transfer)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getPort() != other.getPort()) {
            return false;
         } else {
            Object this$host = this.getHost();
            Object other$host = other.getHost();
            if (this$host == null) {
               if (other$host != null) {
                  return false;
               }
            } else if (!this$host.equals(other$host)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Transfer;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getPort();
      Object $host = this.getHost();
      result = result * 59 + ($host == null ? 43 : $host.hashCode());
      return result;
   }
}
