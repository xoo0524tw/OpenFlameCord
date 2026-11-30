package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ClearDialog extends DefinedPacket {
   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String toString() {
      return "ClearDialog()";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ClearDialog)) {
         return false;
      } else {
         ClearDialog other = (ClearDialog)o;
         return other.canEqual(this);
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ClearDialog;
   }

   @Generated
   public int hashCode() {
      int result = 1;
      return 1;
   }
}
