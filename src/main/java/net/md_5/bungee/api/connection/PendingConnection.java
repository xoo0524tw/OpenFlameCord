package net.md_5.bungee.api.connection;

import java.net.InetSocketAddress;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.md_5.bungee.api.config.ListenerInfo;

public interface PendingConnection extends Connection {
   String getName();

   int getVersion();

   InetSocketAddress getVirtualHost();

   ListenerInfo getListener();

   /** @deprecated */
   @Deprecated
   String getUUID();

   UUID getUniqueId();

   void setUniqueId(UUID var1);

   boolean isOnlineMode();

   void setOnlineMode(boolean var1);

   boolean isLegacy();

   boolean isTransferred();

   CompletableFuture<byte[]> retrieveCookie(String var1);

   CompletableFuture<byte[]> sendData(String var1, byte[] var2);
}
