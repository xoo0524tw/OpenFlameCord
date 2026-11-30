package net.md_5.bungee.protocol.packet;

import dev._2lstudios.flamecord.FlameCord;
import io.netty.buffer.ByteBuf;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Handshake extends DefinedPacket {
   private int protocolVersion;
   private String host;
   private int port;
   private int requestedProtocol;

   public void read(ByteBuf buf) {
      this.protocolVersion = readVarInt(buf);
      this.host = readString(buf, 2048);
      this.port = buf.readUnsignedShort();
      this.requestedProtocol = readVarInt(buf);
   }

   public void write(ByteBuf buf) {
      writeVarInt(this.protocolVersion, buf);
      writeString(this.host, buf);
      buf.writeShort(this.port);
      writeVarInt(this.requestedProtocol, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   public int expectedMaxLength(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      return 1036 + (FlameCord.getInstance().getFlameCordConfiguration().isChainedProxySupportEnabled() ? 2048 : 256);
   }

   public int expectedMinLength(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      return 5;
   }

   @Generated
   public int getProtocolVersion() {
      return this.protocolVersion;
   }

   @Generated
   public String getHost() {
      return this.host;
   }

   @Generated
   public int getPort() {
      return this.port;
   }

   @Generated
   public int getRequestedProtocol() {
      return this.requestedProtocol;
   }

   @Generated
   public void setProtocolVersion(int protocolVersion) {
      this.protocolVersion = protocolVersion;
   }

   @Generated
   public void setHost(String host) {
      this.host = host;
   }

   @Generated
   public void setPort(int port) {
      this.port = port;
   }

   @Generated
   public void setRequestedProtocol(int requestedProtocol) {
      this.requestedProtocol = requestedProtocol;
   }

   @Generated
   public String toString() {
      int var10000 = this.getProtocolVersion();
      return "Handshake(protocolVersion=" + var10000 + ", host=" + this.getHost() + ", port=" + this.getPort() + ", requestedProtocol=" + this.getRequestedProtocol() + ")";
   }

   @Generated
   public Handshake() {
   }

   @Generated
   public Handshake(int protocolVersion, String host, int port, int requestedProtocol) {
      this.protocolVersion = protocolVersion;
      this.host = host;
      this.port = port;
      this.requestedProtocol = requestedProtocol;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Handshake)) {
         return false;
      } else {
         Handshake other = (Handshake)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getProtocolVersion() != other.getProtocolVersion()) {
            return false;
         } else if (this.getPort() != other.getPort()) {
            return false;
         } else if (this.getRequestedProtocol() != other.getRequestedProtocol()) {
            return false;
         } else {
            Object this$host = this.getHost();
            Object other$host = other.getHost();
            if (this$host == null) {
               if (other$host != null) {
                  return false;
               }
            } else if (!this$host.equals(other$host)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Handshake;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getProtocolVersion();
      result = result * 59 + this.getPort();
      result = result * 59 + this.getRequestedProtocol();
      Object $host = this.getHost();
      result = result * 59 + ($host == null ? 43 : $host.hashCode());
      return result;
   }
}
