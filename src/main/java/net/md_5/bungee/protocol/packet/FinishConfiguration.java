package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;

public class FinishConfiguration extends DefinedPacket {
   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
   }

   public Protocol nextProtocol() {
      return Protocol.GAME;
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String toString() {
      return "FinishConfiguration()";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof FinishConfiguration)) {
         return false;
      } else {
         FinishConfiguration other = (FinishConfiguration)o;
         return other.canEqual(this);
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof FinishConfiguration;
   }

   @Generated
   public int hashCode() {
      int result = 1;
      return 1;
   }
}
