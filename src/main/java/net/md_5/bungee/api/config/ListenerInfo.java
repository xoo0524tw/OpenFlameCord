package net.md_5.bungee.api.config;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.List;
import java.util.Map;
import lombok.Generated;

public class ListenerInfo {
   private final SocketAddress socketAddress;
   private final String motd;
   private final int maxPlayers;
   private final int tabListSize;
   private final List<String> serverPriority;
   private final boolean forceDefault;
   private final Map<String, String> forcedHosts;
   private final String tabListType;
   private final boolean setLocalAddress;
   private final boolean pingPassthrough;
   private final int queryPort;
   private final boolean queryEnabled;
   private final boolean proxyProtocol;

   /** @deprecated */
   @Deprecated
   public ListenerInfo(InetSocketAddress host, String motd, int maxPlayers, int tabListSize, List<String> serverPriority, boolean forceDefault, Map<String, String> forcedHosts, String tabListType, boolean setLocalAddress, boolean pingPassthrough, int queryPort, boolean queryEnabled) {
      this(host, motd, maxPlayers, tabListSize, serverPriority, forceDefault, forcedHosts, tabListType, setLocalAddress, pingPassthrough, queryPort, queryEnabled, false);
   }

   /** @deprecated */
   @Deprecated
   public String getDefaultServer() {
      return (String)this.serverPriority.get(0);
   }

   /** @deprecated */
   @Deprecated
   public String getFallbackServer() {
      return this.serverPriority.size() > 1 ? (String)this.serverPriority.get(1) : this.getDefaultServer();
   }

   /** @deprecated */
   @Deprecated
   public InetSocketAddress getHost() {
      return (InetSocketAddress)this.socketAddress;
   }

   @Generated
   public SocketAddress getSocketAddress() {
      return this.socketAddress;
   }

   @Generated
   public String getMotd() {
      return this.motd;
   }

   @Generated
   public int getMaxPlayers() {
      return this.maxPlayers;
   }

   @Generated
   public int getTabListSize() {
      return this.tabListSize;
   }

   @Generated
   public List<String> getServerPriority() {
      return this.serverPriority;
   }

   @Generated
   public boolean isForceDefault() {
      return this.forceDefault;
   }

   @Generated
   public Map<String, String> getForcedHosts() {
      return this.forcedHosts;
   }

   @Generated
   public String getTabListType() {
      return this.tabListType;
   }

   @Generated
   public boolean isSetLocalAddress() {
      return this.setLocalAddress;
   }

   @Generated
   public boolean isPingPassthrough() {
      return this.pingPassthrough;
   }

   @Generated
   public int getQueryPort() {
      return this.queryPort;
   }

   @Generated
   public boolean isQueryEnabled() {
      return this.queryEnabled;
   }

   @Generated
   public boolean isProxyProtocol() {
      return this.proxyProtocol;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ListenerInfo)) {
         return false;
      } else {
         ListenerInfo other = (ListenerInfo)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getMaxPlayers() != other.getMaxPlayers()) {
            return false;
         } else if (this.getTabListSize() != other.getTabListSize()) {
            return false;
         } else if (this.isForceDefault() != other.isForceDefault()) {
            return false;
         } else if (this.isSetLocalAddress() != other.isSetLocalAddress()) {
            return false;
         } else if (this.isPingPassthrough() != other.isPingPassthrough()) {
            return false;
         } else if (this.getQueryPort() != other.getQueryPort()) {
            return false;
         } else if (this.isQueryEnabled() != other.isQueryEnabled()) {
            return false;
         } else if (this.isProxyProtocol() != other.isProxyProtocol()) {
            return false;
         } else {
            Object this$socketAddress = this.getSocketAddress();
            Object other$socketAddress = other.getSocketAddress();
            if (this$socketAddress == null) {
               if (other$socketAddress != null) {
                  return false;
               }
            } else if (!this$socketAddress.equals(other$socketAddress)) {
               return false;
            }

            Object this$motd = this.getMotd();
            Object other$motd = other.getMotd();
            if (this$motd == null) {
               if (other$motd != null) {
                  return false;
               }
            } else if (!this$motd.equals(other$motd)) {
               return false;
            }

            Object this$serverPriority = this.getServerPriority();
            Object other$serverPriority = other.getServerPriority();
            if (this$serverPriority == null) {
               if (other$serverPriority != null) {
                  return false;
               }
            } else if (!this$serverPriority.equals(other$serverPriority)) {
               return false;
            }

            Object this$forcedHosts = this.getForcedHosts();
            Object other$forcedHosts = other.getForcedHosts();
            if (this$forcedHosts == null) {
               if (other$forcedHosts != null) {
                  return false;
               }
            } else if (!this$forcedHosts.equals(other$forcedHosts)) {
               return false;
            }

            Object this$tabListType = this.getTabListType();
            Object other$tabListType = other.getTabListType();
            if (this$tabListType == null) {
               if (other$tabListType != null) {
                  return false;
               }
            } else if (!this$tabListType.equals(other$tabListType)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ListenerInfo;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getMaxPlayers();
      result = result * 59 + this.getTabListSize();
      result = result * 59 + (this.isForceDefault() ? 79 : 97);
      result = result * 59 + (this.isSetLocalAddress() ? 79 : 97);
      result = result * 59 + (this.isPingPassthrough() ? 79 : 97);
      result = result * 59 + this.getQueryPort();
      result = result * 59 + (this.isQueryEnabled() ? 79 : 97);
      result = result * 59 + (this.isProxyProtocol() ? 79 : 97);
      Object $socketAddress = this.getSocketAddress();
      result = result * 59 + ($socketAddress == null ? 43 : $socketAddress.hashCode());
      Object $motd = this.getMotd();
      result = result * 59 + ($motd == null ? 43 : $motd.hashCode());
      Object $serverPriority = this.getServerPriority();
      result = result * 59 + ($serverPriority == null ? 43 : $serverPriority.hashCode());
      Object $forcedHosts = this.getForcedHosts();
      result = result * 59 + ($forcedHosts == null ? 43 : $forcedHosts.hashCode());
      Object $tabListType = this.getTabListType();
      result = result * 59 + ($tabListType == null ? 43 : $tabListType.hashCode());
      return result;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getSocketAddress());
      return "ListenerInfo(socketAddress=" + var10000 + ", motd=" + this.getMotd() + ", maxPlayers=" + this.getMaxPlayers() + ", tabListSize=" + this.getTabListSize() + ", serverPriority=" + String.valueOf(this.getServerPriority()) + ", forceDefault=" + this.isForceDefault() + ", forcedHosts=" + String.valueOf(this.getForcedHosts()) + ", tabListType=" + this.getTabListType() + ", setLocalAddress=" + this.isSetLocalAddress() + ", pingPassthrough=" + this.isPingPassthrough() + ", queryPort=" + this.getQueryPort() + ", queryEnabled=" + this.isQueryEnabled() + ", proxyProtocol=" + this.isProxyProtocol() + ")";
   }

   @Generated
   public ListenerInfo(SocketAddress socketAddress, String motd, int maxPlayers, int tabListSize, List<String> serverPriority, boolean forceDefault, Map<String, String> forcedHosts, String tabListType, boolean setLocalAddress, boolean pingPassthrough, int queryPort, boolean queryEnabled, boolean proxyProtocol) {
      this.socketAddress = socketAddress;
      this.motd = motd;
      this.maxPlayers = maxPlayers;
      this.tabListSize = tabListSize;
      this.serverPriority = serverPriority;
      this.forceDefault = forceDefault;
      this.forcedHosts = forcedHosts;
      this.tabListType = tabListType;
      this.setLocalAddress = setLocalAddress;
      this.pingPassthrough = pingPassthrough;
      this.queryPort = queryPort;
      this.queryEnabled = queryEnabled;
      this.proxyProtocol = proxyProtocol;
   }
}
