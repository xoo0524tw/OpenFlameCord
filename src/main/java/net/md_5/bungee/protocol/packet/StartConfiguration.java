package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.Protocol;
import net.md_5.bungee.protocol.ProtocolConstants;

public class StartConfiguration extends DefinedPacket {
   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
   }

   public Protocol nextProtocol() {
      return Protocol.CONFIGURATION;
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String toString() {
      return "StartConfiguration()";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof StartConfiguration)) {
         return false;
      } else {
         StartConfiguration other = (StartConfiguration)o;
         return other.canEqual(this);
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof StartConfiguration;
   }

   @Generated
   public int hashCode() {
      int result = 1;
      return 1;
   }
}
