package net.md_5.bungee.protocol.data;

import com.google.common.base.Preconditions;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class ChatChain extends DefinedPacket {
   private List<ChainLink> seen;
   private List<ChainLink> received;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.seen = readLinks(buf);
      if (buf.readBoolean()) {
         this.received = readLinks(buf);
      }

   }

   private static List<ChainLink> readLinks(ByteBuf buf) {
      int cnt = readVarInt(buf);
      Preconditions.checkArgument(cnt <= 5, "Too many entries");
      List<ChainLink> chain = new LinkedList();

      for(int i = 0; i < cnt; ++i) {
         chain.add(new ChainLink(readUUID(buf), readArray(buf)));
      }

      return chain;
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeLinks(this.seen, buf);
      if (this.received != null) {
         buf.writeBoolean(true);
         writeLinks(this.received, buf);
      } else {
         buf.writeBoolean(false);
      }

   }

   private static void writeLinks(List<ChainLink> links, ByteBuf buf) {
      writeVarInt(links.size(), buf);

      for(ChainLink link : links) {
         writeUUID(link.sender, buf);
         writeArray(link.signature, buf);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      throw new UnsupportedOperationException("Not supported.");
   }

   @Generated
   public List<ChainLink> getSeen() {
      return this.seen;
   }

   @Generated
   public List<ChainLink> getReceived() {
      return this.received;
   }

   @Generated
   public void setSeen(List<ChainLink> seen) {
      this.seen = seen;
   }

   @Generated
   public void setReceived(List<ChainLink> received) {
      this.received = received;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getSeen());
      return "ChatChain(seen=" + var10000 + ", received=" + String.valueOf(this.getReceived()) + ")";
   }

   @Generated
   public ChatChain() {
   }

   @Generated
   public ChatChain(List<ChainLink> seen, List<ChainLink> received) {
      this.seen = seen;
      this.received = received;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ChatChain)) {
         return false;
      } else {
         ChatChain other = (ChatChain)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$seen = this.getSeen();
            Object other$seen = other.getSeen();
            if (this$seen == null) {
               if (other$seen != null) {
                  return false;
               }
            } else if (!this$seen.equals(other$seen)) {
               return false;
            }

            Object this$received = this.getReceived();
            Object other$received = other.getReceived();
            if (this$received == null) {
               if (other$received != null) {
                  return false;
               }
            } else if (!this$received.equals(other$received)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ChatChain;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $seen = this.getSeen();
      result = result * 59 + ($seen == null ? 43 : $seen.hashCode());
      Object $received = this.getReceived();
      result = result * 59 + ($received == null ? 43 : $received.hashCode());
      return result;
   }

   public static class ChainLink {
      private final UUID sender;
      private final byte[] signature;

      @Generated
      public ChainLink(UUID sender, byte[] signature) {
         this.sender = sender;
         this.signature = signature;
      }

      @Generated
      public UUID getSender() {
         return this.sender;
      }

      @Generated
      public byte[] getSignature() {
         return this.signature;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof ChainLink)) {
            return false;
         } else {
            ChainLink other = (ChainLink)o;
            if (!other.canEqual(this)) {
               return false;
            } else {
               Object this$sender = this.getSender();
               Object other$sender = other.getSender();
               if (this$sender == null) {
                  if (other$sender != null) {
                     return false;
                  }
               } else if (!this$sender.equals(other$sender)) {
                  return false;
               }

               if (!Arrays.equals(this.getSignature(), other.getSignature())) {
                  return false;
               } else {
                  return true;
               }
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof ChainLink;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         Object $sender = this.getSender();
         result = result * 59 + ($sender == null ? 43 : $sender.hashCode());
         result = result * 59 + Arrays.hashCode(this.getSignature());
         return result;
      }

      @Generated
      public String toString() {
         String var10000 = String.valueOf(this.getSender());
         return "ChatChain.ChainLink(sender=" + var10000 + ", signature=" + Arrays.toString(this.getSignature()) + ")";
      }
   }
}
