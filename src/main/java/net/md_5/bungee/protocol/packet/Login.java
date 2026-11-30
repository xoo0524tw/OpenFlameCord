package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.HashSet;
import java.util.Set;
import lombok.Generated;
import net.md_5.bungee.nbt.Tag;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.data.Location;

public class Login extends DefinedPacket {
   private int entityId;
   private boolean hardcore;
   private short gameMode;
   private short previousGameMode;
   private Set<String> worldNames;
   private Tag dimensions;
   private Object dimension;
   private String worldName;
   private long seed;
   private short difficulty;
   private int maxPlayers;
   private String levelType;
   private int viewDistance;
   private int simulationDistance;
   private boolean reducedDebugInfo;
   private boolean normalRespawn;
   private boolean limitedCrafting;
   private boolean debug;
   private boolean flat;
   private Location deathLocation;
   private int portalCooldown;
   private int seaLevel;
   private boolean onlineMode;
   private boolean secureProfile;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      this.entityId = buf.readInt();
      if (protocolVersion >= 751) {
         this.hardcore = buf.readBoolean();
      }

      if (protocolVersion < 764) {
         this.gameMode = buf.readUnsignedByte();
      }

      if (protocolVersion >= 735) {
         if (protocolVersion < 764) {
            this.previousGameMode = buf.readUnsignedByte();
         }

         this.worldNames = new HashSet();
         int worldCount = readVarInt(buf);

         for(int i = 0; i < worldCount; ++i) {
            this.worldNames.add(readString(buf));
         }

         if (protocolVersion < 764) {
            this.dimensions = readTag(buf, protocolVersion);
         }
      }

      if (protocolVersion >= 735) {
         if (protocolVersion >= 751 && protocolVersion < 759) {
            this.dimension = readTag(buf, protocolVersion);
         } else if (protocolVersion < 764) {
            this.dimension = readString(buf);
         }

         if (protocolVersion < 764) {
            this.worldName = readString(buf);
         }
      } else if (protocolVersion > 107) {
         this.dimension = buf.readInt();
      } else {
         this.dimension = buf.readByte();
      }

      if (protocolVersion >= 573 && protocolVersion < 764) {
         this.seed = buf.readLong();
      }

      if (protocolVersion < 477) {
         this.difficulty = buf.readUnsignedByte();
      }

      if (protocolVersion >= 751) {
         this.maxPlayers = readVarInt(buf);
      } else {
         this.maxPlayers = buf.readUnsignedByte();
      }

      if (protocolVersion < 735) {
         this.levelType = readString(buf);
      }

      if (protocolVersion >= 477) {
         this.viewDistance = readVarInt(buf);
      }

      if (protocolVersion >= 757) {
         this.simulationDistance = readVarInt(buf);
      }

      if (protocolVersion >= 29) {
         this.reducedDebugInfo = buf.readBoolean();
      }

      if (protocolVersion >= 573) {
         this.normalRespawn = buf.readBoolean();
      }

      if (protocolVersion >= 764) {
         this.limitedCrafting = buf.readBoolean();
         if (protocolVersion >= 766) {
            this.dimension = readVarInt(buf);
         } else {
            this.dimension = readString(buf);
         }

         this.worldName = readString(buf);
         this.seed = buf.readLong();
         if (protocolVersion >= 777) {
            this.gameMode = (short)readVarInt(buf);
            this.previousGameMode = readOptionalGameMode(buf);
         } else {
            this.gameMode = buf.readUnsignedByte();
            this.previousGameMode = (short)buf.readByte();
         }
      }

      if (protocolVersion >= 735) {
         this.debug = buf.readBoolean();
         this.flat = buf.readBoolean();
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

      if (protocolVersion >= 776) {
         this.onlineMode = buf.readBoolean();
      }

      if (protocolVersion >= 766) {
         this.secureProfile = buf.readBoolean();
      }

   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      buf.writeInt(this.entityId);
      if (protocolVersion >= 751) {
         buf.writeBoolean(this.hardcore);
      }

      if (protocolVersion < 764) {
         buf.writeByte(this.gameMode);
      }

      if (protocolVersion >= 735) {
         if (protocolVersion < 764) {
            buf.writeByte(this.previousGameMode);
         }

         writeVarInt(this.worldNames.size(), buf);

         for(String world : this.worldNames) {
            writeString(world, buf);
         }

         if (protocolVersion < 764) {
            writeTag(this.dimensions, buf, protocolVersion);
         }
      }

      if (protocolVersion >= 735) {
         if (protocolVersion >= 751 && protocolVersion < 759) {
            writeTag((Tag)this.dimension, buf, protocolVersion);
         } else if (protocolVersion < 764) {
            writeString((String)this.dimension, buf);
         }

         if (protocolVersion < 764) {
            writeString(this.worldName, buf);
         }
      } else if (protocolVersion > 107) {
         buf.writeInt((Integer)this.dimension);
      } else {
         buf.writeByte((Integer)this.dimension);
      }

      if (protocolVersion >= 573 && protocolVersion < 764) {
         buf.writeLong(this.seed);
      }

      if (protocolVersion < 477) {
         buf.writeByte(this.difficulty);
      }

      if (protocolVersion >= 751) {
         writeVarInt(this.maxPlayers, buf);
      } else {
         buf.writeByte(this.maxPlayers);
      }

      if (protocolVersion < 735) {
         writeString(this.levelType, buf);
      }

      if (protocolVersion >= 477) {
         writeVarInt(this.viewDistance, buf);
      }

      if (protocolVersion >= 757) {
         writeVarInt(this.simulationDistance, buf);
      }

      if (protocolVersion >= 29) {
         buf.writeBoolean(this.reducedDebugInfo);
      }

      if (protocolVersion >= 573) {
         buf.writeBoolean(this.normalRespawn);
      }

      if (protocolVersion >= 764) {
         buf.writeBoolean(this.limitedCrafting);
         if (protocolVersion >= 766) {
            writeVarInt((Integer)this.dimension, buf);
         } else {
            writeString((String)this.dimension, buf);
         }

         writeString(this.worldName, buf);
         buf.writeLong(this.seed);
         if (protocolVersion >= 777) {
            writeVarInt(this.gameMode, buf);
            writeOptionalGameMode(this.previousGameMode, buf);
         } else {
            buf.writeByte(this.gameMode);
            buf.writeByte(this.previousGameMode);
         }
      }

      if (protocolVersion >= 735) {
         buf.writeBoolean(this.debug);
         buf.writeBoolean(this.flat);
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

      if (protocolVersion >= 776) {
         buf.writeBoolean(this.onlineMode);
      }

      if (protocolVersion >= 766) {
         buf.writeBoolean(this.secureProfile);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public int getEntityId() {
      return this.entityId;
   }

   @Generated
   public boolean isHardcore() {
      return this.hardcore;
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
   public Set<String> getWorldNames() {
      return this.worldNames;
   }

   @Generated
   public Tag getDimensions() {
      return this.dimensions;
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
   public int getMaxPlayers() {
      return this.maxPlayers;
   }

   @Generated
   public String getLevelType() {
      return this.levelType;
   }

   @Generated
   public int getViewDistance() {
      return this.viewDistance;
   }

   @Generated
   public int getSimulationDistance() {
      return this.simulationDistance;
   }

   @Generated
   public boolean isReducedDebugInfo() {
      return this.reducedDebugInfo;
   }

   @Generated
   public boolean isNormalRespawn() {
      return this.normalRespawn;
   }

   @Generated
   public boolean isLimitedCrafting() {
      return this.limitedCrafting;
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
   public boolean isOnlineMode() {
      return this.onlineMode;
   }

   @Generated
   public boolean isSecureProfile() {
      return this.secureProfile;
   }

   @Generated
   public void setEntityId(int entityId) {
      this.entityId = entityId;
   }

   @Generated
   public void setHardcore(boolean hardcore) {
      this.hardcore = hardcore;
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
   public void setWorldNames(Set<String> worldNames) {
      this.worldNames = worldNames;
   }

   @Generated
   public void setDimensions(Tag dimensions) {
      this.dimensions = dimensions;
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
   public void setMaxPlayers(int maxPlayers) {
      this.maxPlayers = maxPlayers;
   }

   @Generated
   public void setLevelType(String levelType) {
      this.levelType = levelType;
   }

   @Generated
   public void setViewDistance(int viewDistance) {
      this.viewDistance = viewDistance;
   }

   @Generated
   public void setSimulationDistance(int simulationDistance) {
      this.simulationDistance = simulationDistance;
   }

   @Generated
   public void setReducedDebugInfo(boolean reducedDebugInfo) {
      this.reducedDebugInfo = reducedDebugInfo;
   }

   @Generated
   public void setNormalRespawn(boolean normalRespawn) {
      this.normalRespawn = normalRespawn;
   }

   @Generated
   public void setLimitedCrafting(boolean limitedCrafting) {
      this.limitedCrafting = limitedCrafting;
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
   public void setOnlineMode(boolean onlineMode) {
      this.onlineMode = onlineMode;
   }

   @Generated
   public void setSecureProfile(boolean secureProfile) {
      this.secureProfile = secureProfile;
   }

   @Generated
   public String toString() {
      int var10000 = this.getEntityId();
      return "Login(entityId=" + var10000 + ", hardcore=" + this.isHardcore() + ", gameMode=" + this.getGameMode() + ", previousGameMode=" + this.getPreviousGameMode() + ", worldNames=" + String.valueOf(this.getWorldNames()) + ", dimensions=" + String.valueOf(this.getDimensions()) + ", dimension=" + String.valueOf(this.getDimension()) + ", worldName=" + this.getWorldName() + ", seed=" + this.getSeed() + ", difficulty=" + this.getDifficulty() + ", maxPlayers=" + this.getMaxPlayers() + ", levelType=" + this.getLevelType() + ", viewDistance=" + this.getViewDistance() + ", simulationDistance=" + this.getSimulationDistance() + ", reducedDebugInfo=" + this.isReducedDebugInfo() + ", normalRespawn=" + this.isNormalRespawn() + ", limitedCrafting=" + this.isLimitedCrafting() + ", debug=" + this.isDebug() + ", flat=" + this.isFlat() + ", deathLocation=" + String.valueOf(this.getDeathLocation()) + ", portalCooldown=" + this.getPortalCooldown() + ", seaLevel=" + this.getSeaLevel() + ", onlineMode=" + this.isOnlineMode() + ", secureProfile=" + this.isSecureProfile() + ")";
   }

   @Generated
   public Login() {
   }

   @Generated
   public Login(int entityId, boolean hardcore, short gameMode, short previousGameMode, Set<String> worldNames, Tag dimensions, Object dimension, String worldName, long seed, short difficulty, int maxPlayers, String levelType, int viewDistance, int simulationDistance, boolean reducedDebugInfo, boolean normalRespawn, boolean limitedCrafting, boolean debug, boolean flat, Location deathLocation, int portalCooldown, int seaLevel, boolean onlineMode, boolean secureProfile) {
      this.entityId = entityId;
      this.hardcore = hardcore;
      this.gameMode = gameMode;
      this.previousGameMode = previousGameMode;
      this.worldNames = worldNames;
      this.dimensions = dimensions;
      this.dimension = dimension;
      this.worldName = worldName;
      this.seed = seed;
      this.difficulty = difficulty;
      this.maxPlayers = maxPlayers;
      this.levelType = levelType;
      this.viewDistance = viewDistance;
      this.simulationDistance = simulationDistance;
      this.reducedDebugInfo = reducedDebugInfo;
      this.normalRespawn = normalRespawn;
      this.limitedCrafting = limitedCrafting;
      this.debug = debug;
      this.flat = flat;
      this.deathLocation = deathLocation;
      this.portalCooldown = portalCooldown;
      this.seaLevel = seaLevel;
      this.onlineMode = onlineMode;
      this.secureProfile = secureProfile;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Login)) {
         return false;
      } else {
         Login other = (Login)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getEntityId() != other.getEntityId()) {
            return false;
         } else if (this.isHardcore() != other.isHardcore()) {
            return false;
         } else if (this.getGameMode() != other.getGameMode()) {
            return false;
         } else if (this.getPreviousGameMode() != other.getPreviousGameMode()) {
            return false;
         } else if (this.getSeed() != other.getSeed()) {
            return false;
         } else if (this.getDifficulty() != other.getDifficulty()) {
            return false;
         } else if (this.getMaxPlayers() != other.getMaxPlayers()) {
            return false;
         } else if (this.getViewDistance() != other.getViewDistance()) {
            return false;
         } else if (this.getSimulationDistance() != other.getSimulationDistance()) {
            return false;
         } else if (this.isReducedDebugInfo() != other.isReducedDebugInfo()) {
            return false;
         } else if (this.isNormalRespawn() != other.isNormalRespawn()) {
            return false;
         } else if (this.isLimitedCrafting() != other.isLimitedCrafting()) {
            return false;
         } else if (this.isDebug() != other.isDebug()) {
            return false;
         } else if (this.isFlat() != other.isFlat()) {
            return false;
         } else if (this.getPortalCooldown() != other.getPortalCooldown()) {
            return false;
         } else if (this.getSeaLevel() != other.getSeaLevel()) {
            return false;
         } else if (this.isOnlineMode() != other.isOnlineMode()) {
            return false;
         } else if (this.isSecureProfile() != other.isSecureProfile()) {
            return false;
         } else {
            Object this$worldNames = this.getWorldNames();
            Object other$worldNames = other.getWorldNames();
            if (this$worldNames == null) {
               if (other$worldNames != null) {
                  return false;
               }
            } else if (!this$worldNames.equals(other$worldNames)) {
               return false;
            }

            Object this$dimensions = this.getDimensions();
            Object other$dimensions = other.getDimensions();
            if (this$dimensions == null) {
               if (other$dimensions != null) {
                  return false;
               }
            } else if (!this$dimensions.equals(other$dimensions)) {
               return false;
            }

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
      return other instanceof Login;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getEntityId();
      result = result * 59 + (this.isHardcore() ? 79 : 97);
      result = result * 59 + this.getGameMode();
      result = result * 59 + this.getPreviousGameMode();
      long $seed = this.getSeed();
      result = result * 59 + (int)($seed >>> 32 ^ $seed);
      result = result * 59 + this.getDifficulty();
      result = result * 59 + this.getMaxPlayers();
      result = result * 59 + this.getViewDistance();
      result = result * 59 + this.getSimulationDistance();
      result = result * 59 + (this.isReducedDebugInfo() ? 79 : 97);
      result = result * 59 + (this.isNormalRespawn() ? 79 : 97);
      result = result * 59 + (this.isLimitedCrafting() ? 79 : 97);
      result = result * 59 + (this.isDebug() ? 79 : 97);
      result = result * 59 + (this.isFlat() ? 79 : 97);
      result = result * 59 + this.getPortalCooldown();
      result = result * 59 + this.getSeaLevel();
      result = result * 59 + (this.isOnlineMode() ? 79 : 97);
      result = result * 59 + (this.isSecureProfile() ? 79 : 97);
      Object $worldNames = this.getWorldNames();
      result = result * 59 + ($worldNames == null ? 43 : $worldNames.hashCode());
      Object $dimensions = this.getDimensions();
      result = result * 59 + ($dimensions == null ? 43 : $dimensions.hashCode());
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
