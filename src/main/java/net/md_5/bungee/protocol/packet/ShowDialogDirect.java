package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.api.dialog.Dialog;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.util.Either;

public class ShowDialogDirect extends ShowDialog {
   public ShowDialogDirect(Dialog dialog) {
      super(Either.right(dialog));
   }

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.dialog = Either.<Integer, Dialog>right(readDialog(buf, direction, protocolVersion));
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeDialog(this.dialog.getRight(), buf, direction, protocolVersion);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String toString() {
      return "ShowDialogDirect()";
   }

   @Generated
   public ShowDialogDirect() {
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ShowDialogDirect)) {
         return false;
      } else {
         ShowDialogDirect other = (ShowDialogDirect)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return super.equals(o);
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ShowDialogDirect;
   }

   @Generated
   public int hashCode() {
      int result = super.hashCode();
      return result;
   }
}
