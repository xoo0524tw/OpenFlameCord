package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class UnsignedClientCommand extends DefinedPacket {
   private String command;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.command = readString(buf);
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeString(this.command, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String getCommand() {
      return this.command;
   }

   @Generated
   public void setCommand(String command) {
      this.command = command;
   }

   @Generated
   public String toString() {
      return "UnsignedClientCommand(command=" + this.getCommand() + ")";
   }

   @Generated
   public UnsignedClientCommand() {
   }

   @Generated
   public UnsignedClientCommand(String command) {
      this.command = command;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof UnsignedClientCommand)) {
         return false;
      } else {
         UnsignedClientCommand other = (UnsignedClientCommand)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$command = this.getCommand();
            Object other$command = other.getCommand();
            if (this$command == null) {
               if (other$command != null) {
                  return false;
               }
            } else if (!this$command.equals(other$command)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof UnsignedClientCommand;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $command = this.getCommand();
      result = result * 59 + ($command == null ? 43 : $command.hashCode());
      return result;
   }
}
