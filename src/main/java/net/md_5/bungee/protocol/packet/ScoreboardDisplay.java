package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ScoreboardDisplay extends DefinedPacket {
   private int position;
   private String name;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion >= 764) {
         this.position = readVarInt(buf);
      } else {
         this.position = buf.readByte();
      }

      this.name = readString(buf);
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion >= 764) {
         writeVarInt(this.position, buf);
      } else {
         buf.writeByte(this.position);
      }

      writeString(this.name, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public int getPosition() {
      return this.position;
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public void setPosition(int position) {
      this.position = position;
   }

   @Generated
   public void setName(String name) {
      this.name = name;
   }

   @Generated
   public String toString() {
      int var10000 = this.getPosition();
      return "ScoreboardDisplay(position=" + var10000 + ", name=" + this.getName() + ")";
   }

   @Generated
   public ScoreboardDisplay() {
   }

   @Generated
   public ScoreboardDisplay(int position, String name) {
      this.position = position;
      this.name = name;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ScoreboardDisplay)) {
         return false;
      } else {
         ScoreboardDisplay other = (ScoreboardDisplay)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getPosition() != other.getPosition()) {
            return false;
         } else {
            Object this$name = this.getName();
            Object other$name = other.getName();
            if (this$name == null) {
               if (other$name != null) {
                  return false;
               }
            } else if (!this$name.equals(other$name)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ScoreboardDisplay;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getPosition();
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      return result;
   }
}
