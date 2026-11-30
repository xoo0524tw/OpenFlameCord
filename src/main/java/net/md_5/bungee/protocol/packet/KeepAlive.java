package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class KeepAlive extends DefinedPacket {
   private long randomId;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (ProtocolConstants.isBeforeOrEq(protocolVersion, 5)) {
         this.randomId = (long)buf.readInt();
      } else {
         this.randomId = protocolVersion >= 340 ? buf.readLong() : (long)readVarInt(buf);
      }
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (ProtocolConstants.isBeforeOrEq(protocolVersion, 5)) {
         buf.writeInt((int)this.randomId);
      } else {
         if (protocolVersion >= 340) {
            buf.writeLong(this.randomId);
         } else {
            writeVarInt((int)this.randomId, buf);
         }

      }
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public long getRandomId() {
      return this.randomId;
   }

   @Generated
   public void setRandomId(long randomId) {
      this.randomId = randomId;
   }

   @Generated
   public String toString() {
      return "KeepAlive(randomId=" + this.getRandomId() + ")";
   }

   @Generated
   public KeepAlive() {
   }

   @Generated
   public KeepAlive(long randomId) {
      this.randomId = randomId;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof KeepAlive)) {
         return false;
      } else {
         KeepAlive other = (KeepAlive)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return this.getRandomId() == other.getRandomId();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof KeepAlive;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      long $randomId = this.getRandomId();
      result = result * 59 + (int)($randomId >>> 32 ^ $randomId);
      return result;
   }
}
