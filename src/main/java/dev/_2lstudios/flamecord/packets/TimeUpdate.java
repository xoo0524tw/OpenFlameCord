package dev._2lstudios.flamecord.packets;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class TimeUpdate extends DefinedPacket {
   long age;
   long time;

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      buf.writeLong(this.age);
      buf.writeLong(this.time);
      if (protocolVersion >= 768) {
         buf.writeBoolean(false);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
   }

   @Generated
   public long getAge() {
      return this.age;
   }

   @Generated
   public long getTime() {
      return this.time;
   }

   @Generated
   public void setAge(long age) {
      this.age = age;
   }

   @Generated
   public void setTime(long time) {
      this.time = time;
   }

   @Generated
   public String toString() {
      long var10000 = this.getAge();
      return "TimeUpdate(age=" + var10000 + ", time=" + this.getTime() + ")";
   }

   @Generated
   public TimeUpdate() {
   }

   @Generated
   public TimeUpdate(long age, long time) {
      this.age = age;
      this.time = time;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof TimeUpdate)) {
         return false;
      } else {
         TimeUpdate other = (TimeUpdate)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getAge() != other.getAge()) {
            return false;
         } else {
            return this.getTime() == other.getTime();
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof TimeUpdate;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      long $age = this.getAge();
      result = result * 59 + (int)($age >>> 32 ^ $age);
      long $time = this.getTime();
      result = result * 59 + (int)($time >>> 32 ^ $time);
      return result;
   }
}
