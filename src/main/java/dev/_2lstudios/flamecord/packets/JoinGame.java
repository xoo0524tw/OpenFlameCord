package dev._2lstudios.flamecord.packets;

import dev._2lstudios.flamecord.utils.Dimension;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class JoinGame extends DefinedPacket {
   private final int entityId;
   private boolean hardcore;
   private short gameMode;
   private short previousGameMode;
   private Set<String> worldNames;
   private String worldName;
   private int dimensionId;
   private long seed;
   private short difficulty;
   private short maxPlayers;
   private String levelType;
   private int viewDistance;
   private boolean reducedDebugInfo;
   private boolean normalRespawn;
   private boolean debug;
   private boolean flat;
   private Dimension dimension;

   public JoinGame() {
      this(0, Dimension.OVERWORLD);
   }

   public JoinGame(int entityId, Dimension dimension) {
      this.hardcore = false;
      this.gameMode = 0;
      this.previousGameMode = 0;
      this.worldNames = new HashSet(Arrays.asList("minecraft:overworld"));
      this.worldName = "minecraft:overworld";
      this.dimensionId = 0;
      this.seed = 1L;
      this.difficulty = 0;
      this.maxPlayers = 1;
      this.levelType = "flat";
      this.viewDistance = 0;
      this.reducedDebugInfo = false;
      this.normalRespawn = true;
      this.debug = false;
      this.flat = true;
      this.entityId = entityId;
      this.dimensionId = dimension.getDimensionId();
      this.worldName = dimension.getKey();
      this.worldNames = new HashSet(Arrays.asList(dimension.getKey()));
      this.dimension = dimension;
   }

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      throw new UnsupportedOperationException();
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
            writeTag(this.dimension.getFullCodec(protocolVersion), buf, protocolVersion);
         }
      }

      if (protocolVersion >= 735) {
         if (protocolVersion >= 751 && protocolVersion < 759) {
            writeTag(this.dimension.getAttributes(protocolVersion), buf, protocolVersion);
         } else if (protocolVersion < 764) {
            writeString(this.worldName, buf);
         }

         if (protocolVersion < 764) {
            writeString(this.worldName, buf);
         }
      } else if (protocolVersion > 107) {
         buf.writeInt(this.dimensionId);
      } else {
         buf.writeByte(this.dimensionId);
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
         writeVarInt(this.viewDistance, buf);
      }

      if (protocolVersion >= 29) {
         buf.writeBoolean(this.reducedDebugInfo);
      }

      if (protocolVersion >= 573) {
         buf.writeBoolean(this.normalRespawn);
      }

      if (protocolVersion >= 764) {
         buf.writeBoolean(true);
         if (protocolVersion >= 766) {
            writeVarInt(0, buf);
         } else {
            writeString(this.worldName, buf);
         }

         writeString(this.worldName, buf);
         buf.writeLong(this.seed);
         buf.writeByte(this.gameMode);
         buf.writeByte(this.previousGameMode);
      }

      if (protocolVersion >= 735) {
         buf.writeBoolean(this.debug);
         buf.writeBoolean(this.flat);
      }

      if (protocolVersion >= 759) {
         buf.writeBoolean(false);
      }

      if (protocolVersion >= 763) {
         writeVarInt(0, buf);
      }

      if (protocolVersion >= 768) {
         writeVarInt(60, buf);
      }

      if (protocolVersion >= 766) {
         buf.writeBoolean(false);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      throw new UnsupportedOperationException();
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
   public String getWorldName() {
      return this.worldName;
   }

   @Generated
   public int getDimensionId() {
      return this.dimensionId;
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
   public short getMaxPlayers() {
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
   public boolean isReducedDebugInfo() {
      return this.reducedDebugInfo;
   }

   @Generated
   public boolean isNormalRespawn() {
      return this.normalRespawn;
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
   public Dimension getDimension() {
      return this.dimension;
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
   public void setWorldName(String worldName) {
      this.worldName = worldName;
   }

   @Generated
   public void setDimensionId(int dimensionId) {
      this.dimensionId = dimensionId;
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
   public void setMaxPlayers(short maxPlayers) {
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
   public void setReducedDebugInfo(boolean reducedDebugInfo) {
      this.reducedDebugInfo = reducedDebugInfo;
   }

   @Generated
   public void setNormalRespawn(boolean normalRespawn) {
      this.normalRespawn = normalRespawn;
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
   public void setDimension(Dimension dimension) {
      this.dimension = dimension;
   }

   @Generated
   public String toString() {
      int var10000 = this.getEntityId();
      return "JoinGame(entityId=" + var10000 + ", hardcore=" + this.isHardcore() + ", gameMode=" + this.getGameMode() + ", previousGameMode=" + this.getPreviousGameMode() + ", worldNames=" + String.valueOf(this.getWorldNames()) + ", worldName=" + this.getWorldName() + ", dimensionId=" + this.getDimensionId() + ", seed=" + this.getSeed() + ", difficulty=" + this.getDifficulty() + ", maxPlayers=" + this.getMaxPlayers() + ", levelType=" + this.getLevelType() + ", viewDistance=" + this.getViewDistance() + ", reducedDebugInfo=" + this.isReducedDebugInfo() + ", normalRespawn=" + this.isNormalRespawn() + ", debug=" + this.isDebug() + ", flat=" + this.isFlat() + ", dimension=" + String.valueOf(this.getDimension()) + ")";
   }

   @Generated
   public JoinGame(int entityId) {
      this.hardcore = false;
      this.gameMode = 0;
      this.previousGameMode = 0;
      this.worldNames = new HashSet(Arrays.asList("minecraft:overworld"));
      this.worldName = "minecraft:overworld";
      this.dimensionId = 0;
      this.seed = 1L;
      this.difficulty = 0;
      this.maxPlayers = 1;
      this.levelType = "flat";
      this.viewDistance = 0;
      this.reducedDebugInfo = false;
      this.normalRespawn = true;
      this.debug = false;
      this.flat = true;
      this.entityId = entityId;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof JoinGame)) {
         return false;
      } else {
         JoinGame other = (JoinGame)o;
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
         } else if (this.getDimensionId() != other.getDimensionId()) {
            return false;
         } else if (this.getSeed() != other.getSeed()) {
            return false;
         } else if (this.getDifficulty() != other.getDifficulty()) {
            return false;
         } else if (this.getMaxPlayers() != other.getMaxPlayers()) {
            return false;
         } else if (this.getViewDistance() != other.getViewDistance()) {
            return false;
         } else if (this.isReducedDebugInfo() != other.isReducedDebugInfo()) {
            return false;
         } else if (this.isNormalRespawn() != other.isNormalRespawn()) {
            return false;
         } else if (this.isDebug() != other.isDebug()) {
            return false;
         } else if (this.isFlat() != other.isFlat()) {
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

            Object this$dimension = this.getDimension();
            Object other$dimension = other.getDimension();
            if (this$dimension == null) {
               if (other$dimension != null) {
                  return false;
               }
            } else if (!this$dimension.equals(other$dimension)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof JoinGame;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getEntityId();
      result = result * 59 + (this.isHardcore() ? 79 : 97);
      result = result * 59 + this.getGameMode();
      result = result * 59 + this.getPreviousGameMode();
      result = result * 59 + this.getDimensionId();
      long $seed = this.getSeed();
      result = result * 59 + (int)($seed >>> 32 ^ $seed);
      result = result * 59 + this.getDifficulty();
      result = result * 59 + this.getMaxPlayers();
      result = result * 59 + this.getViewDistance();
      result = result * 59 + (this.isReducedDebugInfo() ? 79 : 97);
      result = result * 59 + (this.isNormalRespawn() ? 79 : 97);
      result = result * 59 + (this.isDebug() ? 79 : 97);
      result = result * 59 + (this.isFlat() ? 79 : 97);
      Object $worldNames = this.getWorldNames();
      result = result * 59 + ($worldNames == null ? 43 : $worldNames.hashCode());
      Object $worldName = this.getWorldName();
      result = result * 59 + ($worldName == null ? 43 : $worldName.hashCode());
      Object $levelType = this.getLevelType();
      result = result * 59 + ($levelType == null ? 43 : $levelType.hashCode());
      Object $dimension = this.getDimension();
      result = result * 59 + ($dimension == null ? 43 : $dimension.hashCode());
      return result;
   }
}
