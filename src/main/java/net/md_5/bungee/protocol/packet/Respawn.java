package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.nbt.Tag;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.data.Location;

public class Respawn extends DefinedPacket {
   private Object dimension;
   private String worldName;
   private long seed;
   private short difficulty;
   private short gameMode;
   private short previousGameMode;
   private String levelType;
   private boolean debug;
   private boolean flat;
   private byte copyMeta;
   private Location deathLocation;
   private int portalCooldown;
   private int seaLevel;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion >= 735) {
         if (protocolVersion >= 766) {
            this.dimension = readVarInt(buf);
         } else if (protocolVersion >= 751 && protocolVersion < 759) {
            this.dimension = readTag(buf, protocolVersion);
         } else {
            this.dimension = readString(buf);
         }

         this.worldName = readString(buf);
      } else {
         this.dimension = buf.readInt();
      }

      if (protocolVersion >= 573) {
         this.seed = buf.readLong();
      }

      if (protocolVersion < 477) {
         this.difficulty = buf.readUnsignedByte();
      }

      if (protocolVersion >= 777) {
         this.gameMode = (short)readVarInt(buf);
      } else {
         this.gameMode = buf.readUnsignedByte();
      }

      if (protocolVersion >= 735) {
         if (protocolVersion >= 777) {
            this.previousGameMode = readOptionalGameMode(buf);
         } else {
            this.previousGameMode = buf.readUnsignedByte();
         }

         this.debug = buf.readBoolean();
         this.flat = buf.readBoolean();
         if (protocolVersion < 764) {
            this.copyMeta = buf.readByte();
         }
      } else {
         this.levelType = readString(buf);
      }

      if (protocolVersion >= 759 && buf.readBoolean()) {
         this.deathLocation = new Location(readString(buf), buf.readLong());
      }

      if (protocolVersion >= 763) {
         this.portalCooldown = readVarInt(buf);
      }

      if (protocolVersion >= 768) {
         this.seaLevel = readVarInt(buf);
      }

      if (protocolVersion >= 764) {
         this.copyMeta = buf.readByte();
      }

   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion >= 735) {
         if (protocolVersion >= 766) {
            writeVarInt((Integer)this.dimension, buf);
         } else if (protocolVersion >= 751 && protocolVersion < 759) {
            writeTag((Tag)this.dimension, buf, protocolVersion);
         } else {
            writeString((String)this.dimension, buf);
         }

         writeString(this.worldName, buf);
      } else {
         buf.writeInt((Integer)this.dimension);
      }

      if (protocolVersion >= 573) {
         buf.writeLong(this.seed);
      }

      if (protocolVersion < 477) {
         buf.writeByte(this.difficulty);
      }

      if (protocolVersion >= 777) {
         writeVarInt(this.gameMode, buf);
      } else {
         buf.writeByte(this.gameMode);
      }

      if (protocolVersion >= 735) {
         if (protocolVersion >= 777) {
            writeOptionalGameMode(this.previousGameMode, buf);
         } else {
            buf.writeByte(this.previousGameMode);
         }

         buf.writeBoolean(this.debug);
         buf.writeBoolean(this.flat);
         if (protocolVersion < 764) {
            buf.writeByte(this.copyMeta);
         }
      } else {
         writeString(this.levelType, buf);
      }

      if (protocolVersion >= 759) {
         if (this.deathLocation != null) {
            buf.writeBoolean(true);
            writeString(this.deathLocation.getDimension(), buf);
            buf.writeLong(this.deathLocation.getPos());
         } else {
            buf.writeBoolean(false);
         }
      }

      if (protocolVersion >= 763) {
         writeVarInt(this.portalCooldown, buf);
      }

      if (protocolVersion >= 768) {
         writeVarInt(this.seaLevel, buf);
      }

      if (protocolVersion >= 764) {
         buf.writeByte(this.copyMeta);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public Object getDimension() {
      return this.dimension;
   }

   @Generated
   public String getWorldName() {
      return this.worldName;
   }

   @Generated
   public long getSeed() {
      return this.seed;
   }

   @Generated
   public short getDifficulty() {
      return this.difficulty;
   }

   @Generated
   public short getGameMode() {
      return this.gameMode;
   }

   @Generated
   public short getPreviousGameMode() {
      return this.previousGameMode;
   }

   @Generated
   public String getLevelType() {
      return this.levelType;
   }

   @Generated
   public boolean isDebug() {
      return this.debug;
   }

   @Generated
   public boolean isFlat() {
      return this.flat;
   }

   @Generated
   public byte getCopyMeta() {
      return this.copyMeta;
   }

   @Generated
   public Location getDeathLocation() {
      return this.deathLocation;
   }

   @Generated
   public int getPortalCooldown() {
      return this.portalCooldown;
   }

   @Generated
   public int getSeaLevel() {
      return this.seaLevel;
   }

   @Generated
   public void setDimension(Object dimension) {
      this.dimension = dimension;
   }

   @Generated
   public void setWorldName(String worldName) {
      this.worldName = worldName;
   }

   @Generated
   public void setSeed(long seed) {
      this.seed = seed;
   }

   @Generated
   public void setDifficulty(short difficulty) {
      this.difficulty = difficulty;
   }

   @Generated
   public void setGameMode(short gameMode) {
      this.gameMode = gameMode;
   }

   @Generated
   public void setPreviousGameMode(short previousGameMode) {
      this.previousGameMode = previousGameMode;
   }

   @Generated
   public void setLevelType(String levelType) {
      this.levelType = levelType;
   }

   @Generated
   public void setDebug(boolean debug) {
      this.debug = debug;
   }

   @Generated
   public void setFlat(boolean flat) {
      this.flat = flat;
   }

   @Generated
   public void setCopyMeta(byte copyMeta) {
      this.copyMeta = copyMeta;
   }

   @Generated
   public void setDeathLocation(Location deathLocation) {
      this.deathLocation = deathLocation;
   }

   @Generated
   public void setPortalCooldown(int portalCooldown) {
      this.portalCooldown = portalCooldown;
   }

   @Generated
   public void setSeaLevel(int seaLevel) {
      this.seaLevel = seaLevel;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getDimension());
      return "Respawn(dimension=" + var10000 + ", worldName=" + this.getWorldName() + ", seed=" + this.getSeed() + ", difficulty=" + this.getDifficulty() + ", gameMode=" + this.getGameMode() + ", previousGameMode=" + this.getPreviousGameMode() + ", levelType=" + this.getLevelType() + ", debug=" + this.isDebug() + ", flat=" + this.isFlat() + ", copyMeta=" + this.getCopyMeta() + ", deathLocation=" + String.valueOf(this.getDeathLocation()) + ", portalCooldown=" + this.getPortalCooldown() + ", seaLevel=" + this.getSeaLevel() + ")";
   }

   @Generated
   public Respawn() {
   }

   @Generated
   public Respawn(Object dimension, String worldName, long seed, short difficulty, short gameMode, short previousGameMode, String levelType, boolean debug, boolean flat, byte copyMeta, Location deathLocation, int portalCooldown, int seaLevel) {
      this.dimension = dimension;
      this.worldName = worldName;
      this.seed = seed;
      this.difficulty = difficulty;
      this.gameMode = gameMode;
      this.previousGameMode = previousGameMode;
      this.levelType = levelType;
      this.debug = debug;
      this.flat = flat;
      this.copyMeta = copyMeta;
      this.deathLocation = deathLocation;
      this.portalCooldown = portalCooldown;
      this.seaLevel = seaLevel;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Respawn)) {
         return false;
      } else {
         Respawn other = (Respawn)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getSeed() != other.getSeed()) {
            return false;
         } else if (this.getDifficulty() != other.getDifficulty()) {
            return false;
         } else if (this.getGameMode() != other.getGameMode()) {
            return false;
         } else if (this.getPreviousGameMode() != other.getPreviousGameMode()) {
            return false;
         } else if (this.isDebug() != other.isDebug()) {
            return false;
         } else if (this.isFlat() != other.isFlat()) {
            return false;
         } else if (this.getCopyMeta() != other.getCopyMeta()) {
            return false;
         } else if (this.getPortalCooldown() != other.getPortalCooldown()) {
            return false;
         } else if (this.getSeaLevel() != other.getSeaLevel()) {
            return false;
         } else {
            Object this$dimension = this.getDimension();
            Object other$dimension = other.getDimension();
            if (this$dimension == null) {
               if (other$dimension != null) {
                  return false;
               }
            } else if (!this$dimension.equals(other$dimension)) {
               return false;
            }

            Object this$worldName = this.getWorldName();
            Object other$worldName = other.getWorldName();
            if (this$worldName == null) {
               if (other$worldName != null) {
                  return false;
               }
            } else if (!this$worldName.equals(other$worldName)) {
               return false;
            }

            Object this$levelType = this.getLevelType();
            Object other$levelType = other.getLevelType();
            if (this$levelType == null) {
               if (other$levelType != null) {
                  return false;
               }
            } else if (!this$levelType.equals(other$levelType)) {
               return false;
            }

            Object this$deathLocation = this.getDeathLocation();
            Object other$deathLocation = other.getDeathLocation();
            if (this$deathLocation == null) {
               if (other$deathLocation != null) {
                  return false;
               }
            } else if (!this$deathLocation.equals(other$deathLocation)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Respawn;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      long $seed = this.getSeed();
      result = result * 59 + (int)($seed >>> 32 ^ $seed);
      result = result * 59 + this.getDifficulty();
      result = result * 59 + this.getGameMode();
      result = result * 59 + this.getPreviousGameMode();
      result = result * 59 + (this.isDebug() ? 79 : 97);
      result = result * 59 + (this.isFlat() ? 79 : 97);
      result = result * 59 + this.getCopyMeta();
      result = result * 59 + this.getPortalCooldown();
      result = result * 59 + this.getSeaLevel();
      Object $dimension = this.getDimension();
      result = result * 59 + ($dimension == null ? 43 : $dimension.hashCode());
      Object $worldName = this.getWorldName();
      result = result * 59 + ($worldName == null ? 43 : $worldName.hashCode());
      Object $levelType = this.getLevelType();
      result = result * 59 + ($levelType == null ? 43 : $levelType.hashCode());
      Object $deathLocation = this.getDeathLocation();
      result = result * 59 + ($deathLocation == null ? 43 : $deathLocation.hashCode());
      return result;
   }
}
