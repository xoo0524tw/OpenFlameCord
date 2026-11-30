package net.md_5.bungee.protocol.packet;

import com.google.gson.JsonElement;
import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.api.dialog.Dialog;
import net.md_5.bungee.nbt.TypedTag;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.ChatSerializer;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.util.Either;
import net.md_5.bungee.protocol.util.TagUtil;

public class ShowDialog extends DefinedPacket {
   protected Either<Integer, Dialog> dialog;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      int id = readVarInt(buf);
      if (id == 0) {
         this.dialog = Either.<Integer, Dialog>right(readDialog(buf, direction, protocolVersion));
      } else {
         this.dialog = Either.<Integer, Dialog>left(id);
      }

   }

   protected static Dialog readDialog(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      TypedTag nbt = (TypedTag)readTag(buf, protocolVersion);
      JsonElement json = TagUtil.toJson(nbt);
      return ChatSerializer.forVersion(protocolVersion).getDialogSerializer().deserialize(json);
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (this.dialog.isLeft()) {
         writeVarInt((Integer)this.dialog.getLeft(), buf);
      } else {
         writeVarInt(0, buf);
         writeDialog(this.dialog.getRight(), buf, direction, protocolVersion);
      }

   }

   protected static void writeDialog(Dialog dialog, ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      JsonElement json = ChatSerializer.forVersion(protocolVersion).getDialogSerializer().toJson(dialog);
      TypedTag nbt = TagUtil.fromJson(json);
      writeTag(nbt, buf, protocolVersion);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public Either<Integer, Dialog> getDialog() {
      return this.dialog;
   }

   @Generated
   public void setDialog(Either<Integer, Dialog> dialog) {
      this.dialog = dialog;
   }

   @Generated
   public String toString() {
      return "ShowDialog(dialog=" + String.valueOf(this.getDialog()) + ")";
   }

   @Generated
   public ShowDialog() {
   }

   @Generated
   public ShowDialog(Either<Integer, Dialog> dialog) {
      this.dialog = dialog;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ShowDialog)) {
         return false;
      } else {
         ShowDialog other = (ShowDialog)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$dialog = this.getDialog();
            Object other$dialog = other.getDialog();
            if (this$dialog == null) {
               if (other$dialog != null) {
                  return false;
               }
            } else if (!this$dialog.equals(other$dialog)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ShowDialog;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $dialog = this.getDialog();
      result = result * 59 + ($dialog == null ? 43 : $dialog.hashCode());
      return result;
   }
}
