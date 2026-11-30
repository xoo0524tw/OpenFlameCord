package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.util.Either;

public class ServerLinks extends DefinedPacket {
   private Link[] links;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      int len = readVarInt(buf);
      this.links = new Link[len];

      for(int i = 0; i < len; ++i) {
         Either<Integer, BaseComponent> type;
         if (buf.readBoolean()) {
            type = Either.<Integer, BaseComponent>left(readVarInt(buf));
         } else {
            type = Either.<Integer, BaseComponent>right(readBaseComponent(buf, protocolVersion));
         }

         String url = readString(buf);
         this.links[i] = new Link(type, url);
      }

   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeVarInt(this.links.length, buf);

      for(Link link : this.links) {
         Either<Integer, BaseComponent> type = link.getType();
         if (type.isLeft()) {
            buf.writeBoolean(true);
            writeVarInt((Integer)type.getLeft(), buf);
         } else {
            buf.writeBoolean(false);
            writeBaseComponent(type.getRight(), buf, protocolVersion);
         }

         writeString(link.getUrl(), buf);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public Link[] getLinks() {
      return this.links;
   }

   @Generated
   public void setLinks(Link[] links) {
      this.links = links;
   }

   @Generated
   public String toString() {
      return "ServerLinks(links=" + Arrays.deepToString(this.getLinks()) + ")";
   }

   @Generated
   public ServerLinks() {
   }

   @Generated
   public ServerLinks(Link[] links) {
      this.links = links;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ServerLinks)) {
         return false;
      } else {
         ServerLinks other = (ServerLinks)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            return Arrays.deepEquals(this.getLinks(), other.getLinks());
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ServerLinks;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + Arrays.deepHashCode(this.getLinks());
      return result;
   }

   public static class Link {
      private final Either<Integer, BaseComponent> type;
      private final String url;

      @Generated
      public Link(Either<Integer, BaseComponent> type, String url) {
         this.type = type;
         this.url = url;
      }

      @Generated
      public Either<Integer, BaseComponent> getType() {
         return this.type;
      }

      @Generated
      public String getUrl() {
         return this.url;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof Link)) {
            return false;
         } else {
            Link other = (Link)o;
            if (!other.canEqual(this)) {
               return false;
            } else {
               Object this$type = this.getType();
               Object other$type = other.getType();
               if (this$type == null) {
                  if (other$type != null) {
                     return false;
                  }
               } else if (!this$type.equals(other$type)) {
                  return false;
               }

               Object this$url = this.getUrl();
               Object other$url = other.getUrl();
               if (this$url == null) {
                  if (other$url != null) {
                     return false;
                  }
               } else if (!this$url.equals(other$url)) {
                  return false;
               }

               return true;
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof Link;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         Object $type = this.getType();
         result = result * 59 + ($type == null ? 43 : $type.hashCode());
         Object $url = this.getUrl();
         result = result * 59 + ($url == null ? 43 : $url.hashCode());
         return result;
      }

      @Generated
      public String toString() {
         String var10000 = String.valueOf(this.getType());
         return "ServerLinks.Link(type=" + var10000 + ", url=" + this.getUrl() + ")";
      }
   }
}
