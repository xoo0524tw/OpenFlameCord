package net.md_5.bungee.protocol.data;

import io.netty.buffer.ByteBuf;
import java.util.BitSet;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class SeenMessages extends DefinedPacket {
   private int offset;
   private BitSet acknowledged;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.offset = DefinedPacket.readVarInt(buf);
      this.acknowledged = DefinedPacket.readFixedBitSet(20, buf);
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      DefinedPacket.writeVarInt(this.offset, buf);
      DefinedPacket.writeFixedBitSet(this.acknowledged, 20, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      throw new UnsupportedOperationException("Not supported.");
   }

   @Generated
   public int getOffset() {
      return this.offset;
   }

   @Generated
   public BitSet getAcknowledged() {
      return this.acknowledged;
   }

   @Generated
   public void setOffset(int offset) {
      this.offset = offset;
   }

   @Generated
   public void setAcknowledged(BitSet acknowledged) {
      this.acknowledged = acknowledged;
   }

   @Generated
   public String toString() {
      int var10000 = this.getOffset();
      return "SeenMessages(offset=" + var10000 + ", acknowledged=" + String.valueOf(this.getAcknowledged()) + ")";
   }

   @Generated
   public SeenMessages() {
   }

   @Generated
   public SeenMessages(int offset, BitSet acknowledged) {
      this.offset = offset;
      this.acknowledged = acknowledged;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof SeenMessages)) {
         return false;
      } else {
         SeenMessages other = (SeenMessages)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getOffset() != other.getOffset()) {
            return false;
         } else {
            Object this$acknowledged = this.getAcknowledged();
            Object other$acknowledged = other.getAcknowledged();
            if (this$acknowledged == null) {
               if (other$acknowledged != null) {
                  return false;
               }
            } else if (!this$acknowledged.equals(other$acknowledged)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof SeenMessages;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getOffset();
      Object $acknowledged = this.getAcknowledged();
      result = result * 59 + ($acknowledged == null ? 43 : $acknowledged.hashCode());
      return result;
   }
}
