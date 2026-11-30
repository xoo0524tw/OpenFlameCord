package net.md_5.bungee.api.connection;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.DefinedPacket;

public interface Connection {
   /** @deprecated */
   @Deprecated
   InetSocketAddress getAddress();

   SocketAddress getSocketAddress();

   /** @deprecated */
   @Deprecated
   void disconnect(String var1);

   void disconnect(BaseComponent... var1);

   void disconnect(BaseComponent var1);

   boolean isConnected();

   Unsafe unsafe();

   public interface Unsafe {
      void sendPacket(DefinedPacket var1);

      void sendPacketQueued(DefinedPacket var1);
   }
}
