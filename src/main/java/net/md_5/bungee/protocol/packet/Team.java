package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.Optional;
import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.util.Either;

public class Team extends DefinedPacket {
   private String name;
   private byte mode;
   private Either<String, BaseComponent> displayName;
   private Either<String, BaseComponent> prefix;
   private Either<String, BaseComponent> suffix;
   private Either<String, NameTagVisibility> nameTagVisibility;
   private Either<String, CollisionRule> collisionRule;
   private Optional<Integer> color;
   private byte friendlyFire;
   private String[] players;

   public Team(String name) {
      this.name = name;
      this.mode = 1;
   }

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.name = readString(buf);
      this.mode = buf.readByte();
      if (this.mode == 0 || this.mode == 2) {
         if (protocolVersion >= 776) {
            this.displayName = readEitherBaseComponent(buf, protocolVersion, false);
            this.prefix = readEitherBaseComponent(buf, protocolVersion, false);
            this.suffix = readEitherBaseComponent(buf, protocolVersion, false);
            this.nameTagVisibility = Either.<String, NameTagVisibility>right(Team.NameTagVisibility.BY_ID[readVarInt(buf)]);
            this.collisionRule = Either.<String, CollisionRule>right(Team.CollisionRule.BY_ID[readVarInt(buf)]);
            this.color = readOptional(DefinedPacket::readVarInt, buf);
            this.friendlyFire = buf.readByte();
         } else {
            if (protocolVersion < 393) {
               this.displayName = readEitherBaseComponent(buf, protocolVersion, true);
               this.prefix = readEitherBaseComponent(buf, protocolVersion, true);
               this.suffix = readEitherBaseComponent(buf, protocolVersion, true);
            } else {
               this.displayName = readEitherBaseComponent(buf, protocolVersion, false);
            }

            this.friendlyFire = buf.readByte();
            if (protocolVersion >= 770) {
               this.nameTagVisibility = Either.<String, NameTagVisibility>right(Team.NameTagVisibility.BY_ID[readVarInt(buf)]);
               this.collisionRule = Either.<String, CollisionRule>right(Team.CollisionRule.BY_ID[readVarInt(buf)]);
            } else {
               if (protocolVersion >= 47) {
                  this.nameTagVisibility = Either.<String, NameTagVisibility>left(readString(buf));
               }

               if (protocolVersion >= 107) {
                  this.collisionRule = Either.<String, CollisionRule>left(readString(buf));
               }
            }

            if (protocolVersion >= 47) {
               this.color = Optional.of(protocolVersion >= 393 ? readVarInt(buf) : buf.readByte());
            } else {
               this.color = Optional.empty();
            }

            if (protocolVersion >= 393) {
               this.prefix = readEitherBaseComponent(buf, protocolVersion, false);
               this.suffix = readEitherBaseComponent(buf, protocolVersion, false);
            }
         }
      }

      if (this.mode == 0 || this.mode == 3 || this.mode == 4) {
         int len = protocolVersion >= 47 ? readVarInt(buf) : buf.readShort();
         this.players = new String[len];

         for(int i = 0; i < len; ++i) {
            this.players[i] = readString(buf);
         }
      }

   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion <= 5) {
         writeString(this.name, buf);
         buf.writeByte(this.mode);
         if (this.mode == 0 || this.mode == 2) {
            writeEitherBaseComponent(this.displayName, buf, protocolVersion);
            writeEitherBaseComponent(this.prefix, buf, protocolVersion);
            writeEitherBaseComponent(this.suffix, buf, protocolVersion);
            buf.writeByte(this.friendlyFire);
         }

         if (this.mode == 0 || this.mode == 3 || this.mode == 4) {
            buf.writeShort(this.players.length);

            for(String player : this.players) {
               writeString(player, buf);
            }
         }

      } else {
         writeString(this.name, buf);
         buf.writeByte(this.mode);
         if (this.mode == 0 || this.mode == 2) {
            if (protocolVersion >= 776) {
               writeEitherBaseComponent(this.displayName, buf, protocolVersion);
               writeEitherBaseComponent(this.prefix, buf, protocolVersion);
               writeEitherBaseComponent(this.suffix, buf, protocolVersion);
               writeVarInt(((NameTagVisibility)this.nameTagVisibility.getRight()).ordinal(), buf);
               writeVarInt(((CollisionRule)this.collisionRule.getRight()).ordinal(), buf);
               writeOptional(this.color, DefinedPacket::writeVarInt, buf);
               buf.writeByte(this.friendlyFire);
            } else {
               writeEitherBaseComponent(this.displayName, buf, protocolVersion);
               if (protocolVersion < 393) {
                  writeEitherBaseComponent(this.prefix, buf, protocolVersion);
                  writeEitherBaseComponent(this.suffix, buf, protocolVersion);
               }

               buf.writeByte(this.friendlyFire);
               if (protocolVersion >= 770) {
                  writeVarInt(((NameTagVisibility)this.nameTagVisibility.getRight()).ordinal(), buf);
                  writeVarInt(((CollisionRule)this.collisionRule.getRight()).ordinal(), buf);
               } else {
                  writeString(this.nameTagVisibility.getLeft(), buf);
                  if (protocolVersion >= 107) {
                     writeString(this.collisionRule.getLeft(), buf);
                  }
               }

               if (protocolVersion >= 393) {
                  writeVarInt((Integer)this.color.get(), buf);
                  writeEitherBaseComponent(this.prefix, buf, protocolVersion);
                  writeEitherBaseComponent(this.suffix, buf, protocolVersion);
               } else {
                  buf.writeByte((Integer)this.color.get());
               }
            }
         }

         if (this.mode == 0 || this.mode == 3 || this.mode == 4) {
            writeVarInt(this.players.length, buf);

            for(String player : this.players) {
               writeString(player, buf);
            }
         }

      }
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public byte getMode() {
      return this.mode;
   }

   @Generated
   public Either<String, BaseComponent> getDisplayName() {
      return this.displayName;
   }

   @Generated
   public Either<String, BaseComponent> getPrefix() {
      return this.prefix;
   }

   @Generated
   public Either<String, BaseComponent> getSuffix() {
      return this.suffix;
   }

   @Generated
   public Either<String, NameTagVisibility> getNameTagVisibility() {
      return this.nameTagVisibility;
   }

   @Generated
   public Either<String, CollisionRule> getCollisionRule() {
      return this.collisionRule;
   }

   @Generated
   public Optional<Integer> getColor() {
      return this.color;
   }

   @Generated
   public byte getFriendlyFire() {
      return this.friendlyFire;
   }

   @Generated
   public String[] getPlayers() {
      return this.players;
   }

   @Generated
   public void setName(String name) {
      this.name = name;
   }

   @Generated
   public void setMode(byte mode) {
      this.mode = mode;
   }

   @Generated
   public void setDisplayName(Either<String, BaseComponent> displayName) {
      this.displayName = displayName;
   }

   @Generated
   public void setPrefix(Either<String, BaseComponent> prefix) {
      this.prefix = prefix;
   }

   @Generated
   public void setSuffix(Either<String, BaseComponent> suffix) {
      this.suffix = suffix;
   }

   @Generated
   public void setNameTagVisibility(Either<String, NameTagVisibility> nameTagVisibility) {
      this.nameTagVisibility = nameTagVisibility;
   }

   @Generated
   public void setCollisionRule(Either<String, CollisionRule> collisionRule) {
      this.collisionRule = collisionRule;
   }

   @Generated
   public void setColor(Optional<Integer> color) {
      this.color = color;
   }

   @Generated
   public void setFriendlyFire(byte friendlyFire) {
      this.friendlyFire = friendlyFire;
   }

   @Generated
   public void setPlayers(String[] players) {
      this.players = players;
   }

   @Generated
   public String toString() {
      String var10000 = this.getName();
      return "Team(name=" + var10000 + ", mode=" + this.getMode() + ", displayName=" + String.valueOf(this.getDisplayName()) + ", prefix=" + String.valueOf(this.getPrefix()) + ", suffix=" + String.valueOf(this.getSuffix()) + ", nameTagVisibility=" + String.valueOf(this.getNameTagVisibility()) + ", collisionRule=" + String.valueOf(this.getCollisionRule()) + ", color=" + String.valueOf(this.getColor()) + ", friendlyFire=" + this.getFriendlyFire() + ", players=" + Arrays.deepToString(this.getPlayers()) + ")";
   }

   @Generated
   public Team() {
   }

   @Generated
   public Team(String name, byte mode, Either<String, BaseComponent> displayName, Either<String, BaseComponent> prefix, Either<String, BaseComponent> suffix, Either<String, NameTagVisibility> nameTagVisibility, Either<String, CollisionRule> collisionRule, Optional<Integer> color, byte friendlyFire, String[] players) {
      this.name = name;
      this.mode = mode;
      this.displayName = displayName;
      this.prefix = prefix;
      this.suffix = suffix;
      this.nameTagVisibility = nameTagVisibility;
      this.collisionRule = collisionRule;
      this.color = color;
      this.friendlyFire = friendlyFire;
      this.players = players;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Team)) {
         return false;
      } else {
         Team other = (Team)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getMode() != other.getMode()) {
            return false;
         } else if (this.getFriendlyFire() != other.getFriendlyFire()) {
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

            Object this$displayName = this.getDisplayName();
            Object other$displayName = other.getDisplayName();
            if (this$displayName == null) {
               if (other$displayName != null) {
                  return false;
               }
            } else if (!this$displayName.equals(other$displayName)) {
               return false;
            }

            Object this$prefix = this.getPrefix();
            Object other$prefix = other.getPrefix();
            if (this$prefix == null) {
               if (other$prefix != null) {
                  return false;
               }
            } else if (!this$prefix.equals(other$prefix)) {
               return false;
            }

            Object this$suffix = this.getSuffix();
            Object other$suffix = other.getSuffix();
            if (this$suffix == null) {
               if (other$suffix != null) {
                  return false;
               }
            } else if (!this$suffix.equals(other$suffix)) {
               return false;
            }

            Object this$nameTagVisibility = this.getNameTagVisibility();
            Object other$nameTagVisibility = other.getNameTagVisibility();
            if (this$nameTagVisibility == null) {
               if (other$nameTagVisibility != null) {
                  return false;
               }
            } else if (!this$nameTagVisibility.equals(other$nameTagVisibility)) {
               return false;
            }

            Object this$collisionRule = this.getCollisionRule();
            Object other$collisionRule = other.getCollisionRule();
            if (this$collisionRule == null) {
               if (other$collisionRule != null) {
                  return false;
               }
            } else if (!this$collisionRule.equals(other$collisionRule)) {
               return false;
            }

            Object this$color = this.getColor();
            Object other$color = other.getColor();
            if (this$color == null) {
               if (other$color != null) {
                  return false;
               }
            } else if (!this$color.equals(other$color)) {
               return false;
            }

            if (!Arrays.deepEquals(this.getPlayers(), other.getPlayers())) {
               return false;
            } else {
               return true;
            }
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Team;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getMode();
      result = result * 59 + this.getFriendlyFire();
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      Object $displayName = this.getDisplayName();
      result = result * 59 + ($displayName == null ? 43 : $displayName.hashCode());
      Object $prefix = this.getPrefix();
      result = result * 59 + ($prefix == null ? 43 : $prefix.hashCode());
      Object $suffix = this.getSuffix();
      result = result * 59 + ($suffix == null ? 43 : $suffix.hashCode());
      Object $nameTagVisibility = this.getNameTagVisibility();
      result = result * 59 + ($nameTagVisibility == null ? 43 : $nameTagVisibility.hashCode());
      Object $collisionRule = this.getCollisionRule();
      result = result * 59 + ($collisionRule == null ? 43 : $collisionRule.hashCode());
      Object $color = this.getColor();
      result = result * 59 + ($color == null ? 43 : $color.hashCode());
      result = result * 59 + Arrays.deepHashCode(this.getPlayers());
      return result;
   }

   public static enum NameTagVisibility {
      ALWAYS("always"),
      NEVER("never"),
      HIDE_FOR_OTHER_TEAMS("hideForOtherTeams"),
      HIDE_FOR_OWN_TEAM("hideForOwnTeam");

      private final String key;
      private static final NameTagVisibility[] BY_ID = values();

      @Generated
      public String getKey() {
         return this.key;
      }

      @Generated
      private NameTagVisibility(final String key) {
         this.key = key;
      }
   }

   public static enum CollisionRule {
      ALWAYS("always"),
      NEVER("never"),
      PUSH_OTHER_TEAMS("pushOtherTeams"),
      PUSH_OWN_TEAM("pushOwnTeam");

      private final String key;
      private static final CollisionRule[] BY_ID = values();

      @Generated
      public String getKey() {
         return this.key;
      }

      @Generated
      private CollisionRule(final String key) {
         this.key = key;
      }
   }
}
