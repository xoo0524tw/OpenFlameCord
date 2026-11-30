package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class PingPacket extends DefinedPacket {
   private long time;

   public void read(ByteBuf buf) {
      this.time = buf.readLong();
   }

   public void write(ByteBuf buf) {
      buf.writeLong(this.time);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   public int expectedMaxLength(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      return 8;
   }

   public int expectedMinLength(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      return 8;
   }

   @Generated
   public long getTime() {
      return this.time;
   }

   @Generated
   public void setTime(long time) {
      this.time = time;
   }

   @Generated
   public String toString() {
      return "PingPacket(time=" + this.getTime() + ")";
   }

   @Generated
   public PingPacket() {
   }

   @Generated
   public PingPacket(long time) {
      this.time = time;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PingPacket)) {
         return false;
      } else {
         PingPacket other = (PingPacket)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return this.getTime() == other.getTime();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PingPacket;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      long $time = this.getTime();
      result = result * 59 + (int)($time >>> 32 ^ $time);
      return result;
   }
}
