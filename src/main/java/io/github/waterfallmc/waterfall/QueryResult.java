package io.github.waterfallmc.waterfall;

import java.util.List;
import lombok.Generated;
import lombok.NonNull;

public class QueryResult {
   private @NonNull String motd;
   private @NonNull String gameType;
   private @NonNull String worldName;
   private int onlinePlayers;
   private int maxPlayers;
   private int port;
   private @NonNull String address;
   private @NonNull String gameId;
   private final @NonNull List<String> players;
   private @NonNull String version;

   @Generated
   public @NonNull String getMotd() {
      return this.motd;
   }

   @Generated
   public @NonNull String getGameType() {
      return this.gameType;
   }

   @Generated
   public @NonNull String getWorldName() {
      return this.worldName;
   }

   @Generated
   public int getOnlinePlayers() {
      return this.onlinePlayers;
   }

   @Generated
   public int getMaxPlayers() {
      return this.maxPlayers;
   }

   @Generated
   public int getPort() {
      return this.port;
   }

   @Generated
   public @NonNull String getAddress() {
      return this.address;
   }

   @Generated
   public @NonNull String getGameId() {
      return this.gameId;
   }

   @Generated
   public @NonNull List<String> getPlayers() {
      return this.players;
   }

   @Generated
   public @NonNull String getVersion() {
      return this.version;
   }

   @Generated
   public void setMotd(@NonNull String motd) {
      if (motd == null) {
         throw new NullPointerException("motd is marked non-null but is null");
      } else {
         this.motd = motd;
      }
   }

   @Generated
   public void setGameType(@NonNull String gameType) {
      if (gameType == null) {
         throw new NullPointerException("gameType is marked non-null but is null");
      } else {
         this.gameType = gameType;
      }
   }

   @Generated
   public void setWorldName(@NonNull String worldName) {
      if (worldName == null) {
         throw new NullPointerException("worldName is marked non-null but is null");
      } else {
         this.worldName = worldName;
      }
   }

   @Generated
   public void setOnlinePlayers(int onlinePlayers) {
      this.onlinePlayers = onlinePlayers;
   }

   @Generated
   public void setMaxPlayers(int maxPlayers) {
      this.maxPlayers = maxPlayers;
   }

   @Generated
   public void setPort(int port) {
      this.port = port;
   }

   @Generated
   public void setAddress(@NonNull String address) {
      if (address == null) {
         throw new NullPointerException("address is marked non-null but is null");
      } else {
         this.address = address;
      }
   }

   @Generated
   public void setGameId(@NonNull String gameId) {
      if (gameId == null) {
         throw new NullPointerException("gameId is marked non-null but is null");
      } else {
         this.gameId = gameId;
      }
   }

   @Generated
   public void setVersion(@NonNull String version) {
      if (version == null) {
         throw new NullPointerException("version is marked non-null but is null");
      } else {
         this.version = version;
      }
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof QueryResult)) {
         return false;
      } else {
         QueryResult other = (QueryResult)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getOnlinePlayers() != other.getOnlinePlayers()) {
            return false;
         } else if (this.getMaxPlayers() != other.getMaxPlayers()) {
            return false;
         } else if (this.getPort() != other.getPort()) {
            return false;
         } else {
            Object this$motd = this.getMotd();
            Object other$motd = other.getMotd();
            if (this$motd == null) {
               if (other$motd != null) {
                  return false;
               }
            } else if (!this$motd.equals(other$motd)) {
               return false;
            }

            Object this$gameType = this.getGameType();
            Object other$gameType = other.getGameType();
            if (this$gameType == null) {
               if (other$gameType != null) {
                  return false;
               }
            } else if (!this$gameType.equals(other$gameType)) {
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

            Object this$address = this.getAddress();
            Object other$address = other.getAddress();
            if (this$address == null) {
               if (other$address != null) {
                  return false;
               }
            } else if (!this$address.equals(other$address)) {
               return false;
            }

            Object this$gameId = this.getGameId();
            Object other$gameId = other.getGameId();
            if (this$gameId == null) {
               if (other$gameId != null) {
                  return false;
               }
            } else if (!this$gameId.equals(other$gameId)) {
               return false;
            }

            Object this$players = this.getPlayers();
            Object other$players = other.getPlayers();
            if (this$players == null) {
               if (other$players != null) {
                  return false;
               }
            } else if (!this$players.equals(other$players)) {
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
      return other instanceof QueryResult;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getOnlinePlayers();
      result = result * 59 + this.getMaxPlayers();
      result = result * 59 + this.getPort();
      Object $motd = this.getMotd();
      result = result * 59 + ($motd == null ? 43 : $motd.hashCode());
      Object $gameType = this.getGameType();
      result = result * 59 + ($gameType == null ? 43 : $gameType.hashCode());
      Object $worldName = this.getWorldName();
      result = result * 59 + ($worldName == null ? 43 : $worldName.hashCode());
      Object $address = this.getAddress();
      result = result * 59 + ($address == null ? 43 : $address.hashCode());
      Object $gameId = this.getGameId();
      result = result * 59 + ($gameId == null ? 43 : $gameId.hashCode());
      Object $players = this.getPlayers();
      result = result * 59 + ($players == null ? 43 : $players.hashCode());
      Object $version = this.getVersion();
      result = result * 59 + ($version == null ? 43 : $version.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = this.getMotd();
      return "QueryResult(motd=" + var10000 + ", gameType=" + this.getGameType() + ", worldName=" + this.getWorldName() + ", onlinePlayers=" + this.getOnlinePlayers() + ", maxPlayers=" + this.getMaxPlayers() + ", port=" + this.getPort() + ", address=" + this.getAddress() + ", gameId=" + this.getGameId() + ", players=" + String.valueOf(this.getPlayers()) + ", version=" + this.getVersion() + ")";
   }

   @Generated
   public QueryResult(@NonNull String motd, @NonNull String gameType, @NonNull String worldName, int onlinePlayers, int maxPlayers, int port, @NonNull String address, @NonNull String gameId, @NonNull List<String> players, @NonNull String version) {
      if (motd == null) {
         throw new NullPointerException("motd is marked non-null but is null");
      } else if (gameType == null) {
         throw new NullPointerException("gameType is marked non-null but is null");
      } else if (worldName == null) {
         throw new NullPointerException("worldName is marked non-null but is null");
      } else if (address == null) {
         throw new NullPointerException("address is marked non-null but is null");
      } else if (gameId == null) {
         throw new NullPointerException("gameId is marked non-null but is null");
      } else if (players == null) {
         throw new NullPointerException("players is marked non-null but is null");
      } else if (version == null) {
         throw new NullPointerException("version is marked non-null but is null");
      } else {
         this.motd = motd;
         this.gameType = gameType;
         this.worldName = worldName;
         this.onlinePlayers = onlinePlayers;
         this.maxPlayers = maxPlayers;
         this.port = port;
         this.address = address;
         this.gameId = gameId;
         this.players = players;
         this.version = version;
      }
   }
}
