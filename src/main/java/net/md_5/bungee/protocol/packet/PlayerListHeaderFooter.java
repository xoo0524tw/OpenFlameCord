package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class PlayerListHeaderFooter extends DefinedPacket {
   private BaseComponent header;
   private BaseComponent footer;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.header = readBaseComponent(buf, protocolVersion);
      this.footer = readBaseComponent(buf, protocolVersion);
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeBaseComponent(this.header, buf, protocolVersion);
      writeBaseComponent(this.footer, buf, protocolVersion);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public BaseComponent getHeader() {
      return this.header;
   }

   @Generated
   public BaseComponent getFooter() {
      return this.footer;
   }

   @Generated
   public void setHeader(BaseComponent header) {
      this.header = header;
   }

   @Generated
   public void setFooter(BaseComponent footer) {
      this.footer = footer;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getHeader());
      return "PlayerListHeaderFooter(header=" + var10000 + ", footer=" + String.valueOf(this.getFooter()) + ")";
   }

   @Generated
   public PlayerListHeaderFooter() {
   }

   @Generated
   public PlayerListHeaderFooter(BaseComponent header, BaseComponent footer) {
      this.header = header;
      this.footer = footer;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PlayerListHeaderFooter)) {
         return false;
      } else {
         PlayerListHeaderFooter other = (PlayerListHeaderFooter)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$header = this.getHeader();
            Object other$header = other.getHeader();
            if (this$header == null) {
               if (other$header != null) {
                  return false;
               }
            } else if (!this$header.equals(other$header)) {
               return false;
            }

            Object this$footer = this.getFooter();
            Object other$footer = other.getFooter();
            if (this$footer == null) {
               if (other$footer != null) {
                  return false;
               }
            } else if (!this$footer.equals(other$footer)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PlayerListHeaderFooter;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $header = this.getHeader();
      result = result * 59 + ($header == null ? 43 : $header.hashCode());
      Object $footer = this.getFooter();
      result = result * 59 + ($footer == null ? 43 : $footer.hashCode());
      return result;
   }
}
