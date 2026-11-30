package net.md_5.bungee.protocol.packet;

import com.google.common.base.Preconditions;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class KnownPacks extends DefinedPacket {
   private List<KnownPack> knownPacks;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      int amount = readVarInt(buf);
      Preconditions.checkState(amount >= 0 && (direction == ProtocolConstants.Direction.TO_CLIENT || amount <= 64), "invalid known packs amount");
      List<KnownPack> packs = new ArrayList(amount);

      for(int i = 0; i < amount; ++i) {
         packs.add(new KnownPack(readString(buf), readString(buf), readString(buf)));
      }

      this.knownPacks = packs;
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      writeVarInt(this.knownPacks.size(), buf);

      for(KnownPack pack : this.knownPacks) {
         writeString(pack.getNamespace(), buf);
         writeString(pack.getId(), buf);
         writeString(pack.getVersion(), buf);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public List<KnownPack> getKnownPacks() {
      return this.knownPacks;
   }

   @Generated
   public void setKnownPacks(List<KnownPack> knownPacks) {
      this.knownPacks = knownPacks;
   }

   @Generated
   public String toString() {
      return "KnownPacks(knownPacks=" + String.valueOf(this.getKnownPacks()) + ")";
   }

   @Generated
   public KnownPacks() {
   }

   @Generated
   public KnownPacks(List<KnownPack> knownPacks) {
      this.knownPacks = knownPacks;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof KnownPacks)) {
         return false;
      } else {
         KnownPacks other = (KnownPacks)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$knownPacks = this.getKnownPacks();
            Object other$knownPacks = other.getKnownPacks();
            if (this$knownPacks == null) {
               if (other$knownPacks != null) {
                  return false;
               }
            } else if (!this$knownPacks.equals(other$knownPacks)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof KnownPacks;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $knownPacks = this.getKnownPacks();
      result = result * 59 + ($knownPacks == null ? 43 : $knownPacks.hashCode());
      return result;
   }

   public static class KnownPack {
      private String namespace;
      private String id;
      private String version;

      @Generated
      public String getNamespace() {
         return this.namespace;
      }

      @Generated
      public String getId() {
         return this.id;
      }

      @Generated
      public String getVersion() {
         return this.version;
      }

      @Generated
      public void setNamespace(String namespace) {
         this.namespace = namespace;
      }

      @Generated
      public void setId(String id) {
         this.id = id;
      }

      @Generated
      public void setVersion(String version) {
         this.version = version;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof KnownPack)) {
            return false;
         } else {
            KnownPack other = (KnownPack)o;
            if (!other.canEqual(this)) {
               return false;
            } else {
               Object this$namespace = this.getNamespace();
               Object other$namespace = other.getNamespace();
               if (this$namespace == null) {
                  if (other$namespace != null) {
                     return false;
                  }
               } else if (!this$namespace.equals(other$namespace)) {
                  return false;
               }

               Object this$id = this.getId();
               Object other$id = other.getId();
               if (this$id == null) {
                  if (other$id != null) {
                     return false;
                  }
               } else if (!this$id.equals(other$id)) {
                  return false;
               }

               Object this$version = this.getVersion();
               Object other$version = other.getVersion();
               if (this$version == null) {
                  if (other$version != null) {
                     return false;
                  }
               } else if (!this$version.equals(other$version)) {
                  return false;
               }

               return true;
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof KnownPack;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         Object $namespace = this.getNamespace();
         result = result * 59 + ($namespace == null ? 43 : $namespace.hashCode());
         Object $id = this.getId();
         result = result * 59 + ($id == null ? 43 : $id.hashCode());
         Object $version = this.getVersion();
         result = result * 59 + ($version == null ? 43 : $version.hashCode());
         return result;
      }

      @Generated
      public String toString() {
         String var10000 = this.getNamespace();
         return "KnownPacks.KnownPack(namespace=" + var10000 + ", id=" + this.getId() + ", version=" + this.getVersion() + ")";
      }

      @Generated
      public KnownPack(String namespace, String id, String version) {
         this.namespace = namespace;
         this.id = id;
         this.version = version;
      }
   }
}
