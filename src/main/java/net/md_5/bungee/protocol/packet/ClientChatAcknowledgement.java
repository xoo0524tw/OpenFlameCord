package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ClientChatAcknowledgement extends DefinedPacket {
   private int offset;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.offset = DefinedPacket.readVarInt(buf);
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      DefinedPacket.writeVarInt(this.offset, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public int getOffset() {
      return this.offset;
   }

   @Generated
   public void setOffset(int offset) {
      this.offset = offset;
   }

   @Generated
   public String toString() {
      return "ClientChatAcknowledgement(offset=" + this.getOffset() + ")";
   }

   @Generated
   public ClientChatAcknowledgement() {
   }

   @Generated
   public ClientChatAcknowledgement(int offset) {
      this.offset = offset;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ClientChatAcknowledgement)) {
         return false;
      } else {
         ClientChatAcknowledgement other = (ClientChatAcknowledgement)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return this.getOffset() == other.getOffset();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ClientChatAcknowledgement;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getOffset();
      return result;
   }
}
