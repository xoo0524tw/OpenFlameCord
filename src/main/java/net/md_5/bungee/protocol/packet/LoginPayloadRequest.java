package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.OverflowPacketException;

public class LoginPayloadRequest extends DefinedPacket {
   private int id;
   private String channel;
   private byte[] data;

   public void read(ByteBuf buf) {
      this.id = readVarInt(buf);
      this.channel = readString(buf);
      int len = buf.readableBytes();
      if (len > 1048576) {
         throw new OverflowPacketException("Payload may not be larger than 1048576 bytes");
      } else {
         this.data = new byte[len];
         buf.readBytes(this.data);
      }
   }

   public void write(ByteBuf buf) {
      writeVarInt(this.id, buf);
      writeString(this.channel, buf);
      buf.writeBytes(this.data);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public int getId() {
      return this.id;
   }

   @Generated
   public String getChannel() {
      return this.channel;
   }

   @Generated
   public byte[] getData() {
      return this.data;
   }

   @Generated
   public void setId(int id) {
      this.id = id;
   }

   @Generated
   public void setChannel(String channel) {
      this.channel = channel;
   }

   @Generated
   public void setData(byte[] data) {
      this.data = data;
   }

   @Generated
   public String toString() {
      int var10000 = this.getId();
      return "LoginPayloadRequest(id=" + var10000 + ", channel=" + this.getChannel() + ", data=" + Arrays.toString(this.getData()) + ")";
   }

   @Generated
   public LoginPayloadRequest() {
   }

   @Generated
   public LoginPayloadRequest(int id, String channel, byte[] data) {
      this.id = id;
      this.channel = channel;
      this.data = data;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof LoginPayloadRequest)) {
         return false;
      } else {
         LoginPayloadRequest other = (LoginPayloadRequest)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getId() != other.getId()) {
            return false;
         } else {
            Object this$channel = this.getChannel();
            Object other$channel = other.getChannel();
            if (this$channel == null) {
               if (other$channel != null) {
                  return false;
               }
            } else if (!this$channel.equals(other$channel)) {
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
      return other instanceof LoginPayloadRequest;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getId();
      Object $channel = this.getChannel();
      result = result * 59 + ($channel == null ? 43 : $channel.hashCode());
      result = result * 59 + Arrays.hashCode(this.getData());
      return result;
   }
}
