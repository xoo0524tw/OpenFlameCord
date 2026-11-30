package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;

public class GameState extends DefinedPacket {
   public static final short IMMEDIATE_RESPAWN = 11;
   private short state;
   private float value;

   public void read(ByteBuf buf) {
      this.state = buf.readUnsignedByte();
      this.value = buf.readFloat();
   }

   public void write(ByteBuf buf) {
      buf.writeByte(this.state);
      buf.writeFloat(this.value);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public short getState() {
      return this.state;
   }

   @Generated
   public float getValue() {
      return this.value;
   }

   @Generated
   public void setState(short state) {
      this.state = state;
   }

   @Generated
   public void setValue(float value) {
      this.value = value;
   }

   @Generated
   public String toString() {
      short var10000 = this.getState();
      return "GameState(state=" + var10000 + ", value=" + this.getValue() + ")";
   }

   @Generated
   public GameState() {
   }

   @Generated
   public GameState(short state, float value) {
      this.state = state;
      this.value = value;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof GameState)) {
         return false;
      } else {
         GameState other = (GameState)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getState() != other.getState()) {
            return false;
         } else {
            return Float.compare(this.getValue(), other.getValue()) == 0;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof GameState;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getState();
      result = result * 59 + Float.floatToIntBits(this.getValue());
      return result;
   }
}
