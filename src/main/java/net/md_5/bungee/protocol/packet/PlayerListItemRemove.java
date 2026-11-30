package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.UUID;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class PlayerListItemRemove extends DefinedPacket {
   private UUID[] uuids;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.uuids = new UUID[DefinedPacket.readVarInt(buf)];

      for(int i = 0; i < this.uuids.length; ++i) {
         this.uuids[i] = DefinedPacket.readUUID(buf);
      }

   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      DefinedPacket.writeVarInt(this.uuids.length, buf);

      for(UUID uuid : this.uuids) {
         DefinedPacket.writeUUID(uuid, buf);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public UUID[] getUuids() {
      return this.uuids;
   }

   @Generated
   public void setUuids(UUID[] uuids) {
      this.uuids = uuids;
   }

   @Generated
   public String toString() {
      return "PlayerListItemRemove(uuids=" + Arrays.deepToString(this.getUuids()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PlayerListItemRemove)) {
         return false;
      } else {
         PlayerListItemRemove other = (PlayerListItemRemove)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return Arrays.deepEquals(this.getUuids(), other.getUuids());
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PlayerListItemRemove;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + Arrays.deepHashCode(this.getUuids());
      return result;
   }
}
