package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.nbt.TypedTag;
import net.md_5.bungee.nbt.limit.NBTLimiter;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;

public class CustomClickAction extends DefinedPacket {
   private String id;
   private TypedTag data;

   public void read(ByteBuf buf, Protocol protocol, ProtocolConstants.Direction direction, int protocolVersion) {
      this.id = readString(buf);
      this.data = (TypedTag)readLengthPrefixed((buf0) -> (TypedTag)readTag(buf0, protocolVersion, new NBTLimiter(32768L, 16)), buf, 65536);
   }

   public void write(ByteBuf buf, Protocol protocol, ProtocolConstants.Direction direction, int protocolVersion) {
      writeString(this.id, buf);
      writeLengthPrefixed(this.data, (data0, buf0) -> writeTag(data0, buf0, protocolVersion), buf, 65536);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String getId() {
      return this.id;
   }

   @Generated
   public TypedTag getData() {
      return this.data;
   }

   @Generated
   public void setId(String id) {
      this.id = id;
   }

   @Generated
   public void setData(TypedTag data) {
      this.data = data;
   }

   @Generated
   public String toString() {
      String var10000 = this.getId();
      return "CustomClickAction(id=" + var10000 + ", data=" + String.valueOf(this.getData()) + ")";
   }

   @Generated
   public CustomClickAction() {
   }

   @Generated
   public CustomClickAction(String id, TypedTag data) {
      this.id = id;
      this.data = data;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof CustomClickAction)) {
         return false;
      } else {
         CustomClickAction other = (CustomClickAction)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$id = this.getId();
            Object other$id = other.getId();
            if (this$id == null) {
               if (other$id != null) {
                  return false;
               }
            } else if (!this$id.equals(other$id)) {
               return false;
            }

            Object this$data = this.getData();
            Object other$data = other.getData();
            if (this$data == null) {
               if (other$data != null) {
                  return false;
               }
            } else if (!this$data.equals(other$data)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof CustomClickAction;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $id = this.getId();
      result = result * 59 + ($id == null ? 43 : $id.hashCode());
      Object $data = this.getData();
      result = result * 59 + ($data == null ? 43 : $data.hashCode());
      return result;
   }
}
