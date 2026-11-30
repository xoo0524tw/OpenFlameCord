package net.md_5.bungee.api;

import com.google.gson.JsonObject;
import io.github.waterfallmc.waterfall.utils.UUIDUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import lombok.Generated;
import net.md_5.bungee.Util;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;

public class ServerPing {
   private Protocol version;
   private Players players;
   private BaseComponent description;
   private Favicon favicon;
   private final ModInfo modinfo;
   private final JsonObject forgeData;

   /** @deprecated */
   @Deprecated
   public ServerPing(Protocol version, Players players, String description, String favicon) {
      this(version, players, TextComponent.fromLegacy(description), favicon == null ? null : Favicon.create(favicon));
   }

   /** @deprecated */
   @Deprecated
   public ServerPing(Protocol version, Players players, String description, Favicon favicon) {
      this(version, players, TextComponent.fromLegacy(description), favicon);
   }

   /** @deprecated */
   @Deprecated
   public String getFavicon() {
      return this.getFaviconObject() == null ? null : this.getFaviconObject().getEncoded();
   }

   public Favicon getFaviconObject() {
      return this.favicon;
   }

   /** @deprecated */
   @Deprecated
   public void setFavicon(String favicon) {
      this.setFavicon(favicon == null ? null : Favicon.create(favicon));
   }

   public void setFavicon(Favicon favicon) {
      this.favicon = favicon;
   }

   /** @deprecated */
   @Deprecated
   public void setDescription(String description) {
      this.description = TextComponent.fromLegacy(description);
   }

   /** @deprecated */
   @Deprecated
   public String getDescription() {
      return BaseComponent.toLegacyText(this.description);
   }

   public void setDescriptionComponent(BaseComponent description) {
      this.description = description;
   }

   public BaseComponent getDescriptionComponent() {
      return this.description;
   }

   @Generated
   public Protocol getVersion() {
      return this.version;
   }

   @Generated
   public Players getPlayers() {
      return this.players;
   }

   @Generated
   public ModInfo getModinfo() {
      return this.modinfo;
   }

   @Generated
   public JsonObject getForgeData() {
      return this.forgeData;
   }

   @Generated
   public void setVersion(Protocol version) {
      this.version = version;
   }

   @Generated
   public void setPlayers(Players players) {
      this.players = players;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ServerPing)) {
         return false;
      } else {
         ServerPing other = (ServerPing)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$version = this.getVersion();
            Object other$version = other.getVersion();
            if (this$version == null) {
               if (other$version != null) {
                  return false;
               }
            } else if (!this$version.equals(other$version)) {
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

            Object this$description = this.getDescription();
            Object other$description = other.getDescription();
            if (this$description == null) {
               if (other$description != null) {
                  return false;
               }
            } else if (!this$description.equals(other$description)) {
               return false;
            }

            Object this$favicon = this.getFavicon();
            Object other$favicon = other.getFavicon();
            if (this$favicon == null) {
               if (other$favicon != null) {
                  return false;
               }
            } else if (!this$favicon.equals(other$favicon)) {
               return false;
            }

            Object this$modinfo = this.getModinfo();
            Object other$modinfo = other.getModinfo();
            if (this$modinfo == null) {
               if (other$modinfo != null) {
                  return false;
               }
            } else if (!this$modinfo.equals(other$modinfo)) {
               return false;
            }

            Object this$forgeData = this.getForgeData();
            Object other$forgeData = other.getForgeData();
            if (this$forgeData == null) {
               if (other$forgeData != null) {
                  return false;
               }
            } else if (!this$forgeData.equals(other$forgeData)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ServerPing;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $version = this.getVersion();
      result = result * 59 + ($version == null ? 43 : $version.hashCode());
      Object $players = this.getPlayers();
      result = result * 59 + ($players == null ? 43 : $players.hashCode());
      Object $description = this.getDescription();
      result = result * 59 + ($description == null ? 43 : $description.hashCode());
      Object $favicon = this.getFavicon();
      result = result * 59 + ($favicon == null ? 43 : $favicon.hashCode());
      Object $modinfo = this.getModinfo();
      result = result * 59 + ($modinfo == null ? 43 : $modinfo.hashCode());
      Object $forgeData = this.getForgeData();
      result = result * 59 + ($forgeData == null ? 43 : $forgeData.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getVersion());
      return "ServerPing(version=" + var10000 + ", players=" + String.valueOf(this.getPlayers()) + ", description=" + this.getDescription() + ", modinfo=" + String.valueOf(this.getModinfo()) + ", forgeData=" + String.valueOf(this.getForgeData()) + ")";
   }

   @Generated
   public ServerPing() {
      this.modinfo = new ModInfo();
      this.forgeData = null;
   }

   @Generated
   public ServerPing(Protocol version, Players players, BaseComponent description, Favicon favicon) {
      this.modinfo = new ModInfo();
      this.forgeData = null;
      this.version = version;
      this.players = players;
      this.description = description;
      this.favicon = favicon;
   }

   public static class Protocol {
      private String name;
      private int protocol;

      @Generated
      public String getName() {
         return this.name;
      }

      @Generated
      public int getProtocol() {
         return this.protocol;
      }

      @Generated
      public void setName(String name) {
         this.name = name;
      }

      @Generated
      public void setProtocol(int protocol) {
         this.protocol = protocol;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof Protocol)) {
            return false;
         } else {
            Protocol other = (Protocol)o;
            if (!other.canEqual(this)) {
               return false;
            } else if (this.getProtocol() != other.getProtocol()) {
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

               return true;
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof Protocol;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         result = result * 59 + this.getProtocol();
         Object $name = this.getName();
         result = result * 59 + ($name == null ? 43 : $name.hashCode());
         return result;
      }

      @Generated
      public String toString() {
         String var10000 = this.getName();
         return "ServerPing.Protocol(name=" + var10000 + ", protocol=" + this.getProtocol() + ")";
      }

      @Generated
      public Protocol(String name, int protocol) {
         this.name = name;
         this.protocol = protocol;
      }
   }

   public static class Players {
      private int max;
      private int online;
      private PlayerInfo[] sample;

      @Generated
      public int getMax() {
         return this.max;
      }

      @Generated
      public int getOnline() {
         return this.online;
      }

      @Generated
      public PlayerInfo[] getSample() {
         return this.sample;
      }

      @Generated
      public void setMax(int max) {
         this.max = max;
      }

      @Generated
      public void setOnline(int online) {
         this.online = online;
      }

      @Generated
      public void setSample(PlayerInfo[] sample) {
         this.sample = sample;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof Players)) {
            return false;
         } else {
            Players other = (Players)o;
            if (!other.canEqual(this)) {
               return false;
            } else if (this.getMax() != other.getMax()) {
               return false;
            } else if (this.getOnline() != other.getOnline()) {
               return false;
            } else {
               return Arrays.deepEquals(this.getSample(), other.getSample());
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof Players;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         result = result * 59 + this.getMax();
         result = result * 59 + this.getOnline();
         result = result * 59 + Arrays.deepHashCode(this.getSample());
         return result;
      }

      @Generated
      public String toString() {
         int var10000 = this.getMax();
         return "ServerPing.Players(max=" + var10000 + ", online=" + this.getOnline() + ", sample=" + Arrays.deepToString(this.getSample()) + ")";
      }

      @Generated
      public Players(int max, int online, PlayerInfo[] sample) {
         this.max = max;
         this.online = online;
         this.sample = sample;
      }
   }

   public static class PlayerInfo {
      private String name;
      private UUID uniqueId;
      private static final UUID md5UUID = Util.getUUID("af74a02d19cb445bb07f6866a861f783");

      public PlayerInfo(String name, String id) {
         this.setName(name);
         this.setId(id);
      }

      public void setId(String id) {
         try {
            this.uniqueId = Util.getUUID(id);
         } catch (Exception var3) {
            this.uniqueId = md5UUID;
         }

      }

      public String getId() {
         return UUIDUtils.undash(this.uniqueId.toString());
      }

      @Generated
      public String getName() {
         return this.name;
      }

      @Generated
      public UUID getUniqueId() {
         return this.uniqueId;
      }

      @Generated
      public void setName(String name) {
         this.name = name;
      }

      @Generated
      public void setUniqueId(UUID uniqueId) {
         this.uniqueId = uniqueId;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof PlayerInfo)) {
            return false;
         } else {
            PlayerInfo other = (PlayerInfo)o;
            if (!other.canEqual(this)) {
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

               Object this$uniqueId = this.getUniqueId();
               Object other$uniqueId = other.getUniqueId();
               if (this$uniqueId == null) {
                  if (other$uniqueId != null) {
                     return false;
                  }
               } else if (!this$uniqueId.equals(other$uniqueId)) {
                  return false;
               }

               return true;
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof PlayerInfo;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         Object $name = this.getName();
         result = result * 59 + ($name == null ? 43 : $name.hashCode());
         Object $uniqueId = this.getUniqueId();
         result = result * 59 + ($uniqueId == null ? 43 : $uniqueId.hashCode());
         return result;
      }

      @Generated
      public String toString() {
         String var10000 = this.getName();
         return "ServerPing.PlayerInfo(name=" + var10000 + ", uniqueId=" + String.valueOf(this.getUniqueId()) + ")";
      }

      @Generated
      public PlayerInfo(String name, UUID uniqueId) {
         this.name = name;
         this.uniqueId = uniqueId;
      }
   }

   public static class ModInfo {
      private String type = "FML";
      private List<ModItem> modList = new ArrayList();

      @Generated
      public String getType() {
         return this.type;
      }

      @Generated
      public List<ModItem> getModList() {
         return this.modList;
      }

      @Generated
      public void setType(String type) {
         this.type = type;
      }

      @Generated
      public void setModList(List<ModItem> modList) {
         this.modList = modList;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof ModInfo)) {
            return false;
         } else {
            ModInfo other = (ModInfo)o;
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

               Object this$modList = this.getModList();
               Object other$modList = other.getModList();
               if (this$modList == null) {
                  if (other$modList != null) {
                     return false;
                  }
               } else if (!this$modList.equals(other$modList)) {
                  return false;
               }

               return true;
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof ModInfo;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         Object $type = this.getType();
         result = result * 59 + ($type == null ? 43 : $type.hashCode());
         Object $modList = this.getModList();
         result = result * 59 + ($modList == null ? 43 : $modList.hashCode());
         return result;
      }

      @Generated
      public String toString() {
         String var10000 = this.getType();
         return "ServerPing.ModInfo(type=" + var10000 + ", modList=" + String.valueOf(this.getModList()) + ")";
      }
   }

   public static class ModItem {
      private String modid;
      private String version;

      @Generated
      public String getModid() {
         return this.modid;
      }

      @Generated
      public String getVersion() {
         return this.version;
      }

      @Generated
      public void setModid(String modid) {
         this.modid = modid;
      }

      @Generated
      public void setVersion(String version) {
         this.version = version;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof ModItem)) {
            return false;
         } else {
            ModItem other = (ModItem)o;
            if (!other.canEqual(this)) {
               return false;
            } else {
               Object this$modid = this.getModid();
               Object other$modid = other.getModid();
               if (this$modid == null) {
                  if (other$modid != null) {
                     return false;
                  }
               } else if (!this$modid.equals(other$modid)) {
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
         return other instanceof ModItem;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         Object $modid = this.getModid();
         result = result * 59 + ($modid == null ? 43 : $modid.hashCode());
         Object $version = this.getVersion();
         result = result * 59 + ($version == null ? 43 : $version.hashCode());
         return result;
      }

      @Generated
      public String toString() {
         String var10000 = this.getModid();
         return "ServerPing.ModItem(modid=" + var10000 + ", version=" + this.getVersion() + ")";
      }

      @Generated
      public ModItem(String modid, String version) {
         this.modid = modid;
         this.version = version;
      }
   }
}
