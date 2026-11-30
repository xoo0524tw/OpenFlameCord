package net.md_5.bungee.protocol.packet;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import dev._2lstudios.flamecord.FlameCord;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.util.Arrays;
import java.util.Locale;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class PluginMessage extends DefinedPacket {
   public static final String BUNGEE_CHANNEL_LEGACY = "BungeeCord";
   public static final String BUNGEE_CHANNEL_MODERN = "bungeecord:main";
   public static final Function<String, String> MODERNISE = new Function<String, String>() {
      public String apply(String tag) {
         if (tag.equals("BungeeCord")) {
            return "bungeecord:main";
         } else if (tag.equals("bungeecord:main")) {
            return "BungeeCord";
         } else if (tag.indexOf(58) != -1) {
            return tag;
         } else {
            String var10000 = tag.toLowerCase(Locale.ROOT);
            return "legacy:" + var10000.replace("|", "");
         }
      }
   };
   private String tag;
   private byte[] data;
   private boolean allowExtendedPacket;

   public PluginMessage(String tag, ByteBuf data, boolean allowExtendedPacket) {
      this(tag, ByteBufUtil.getBytes(data), allowExtendedPacket);
   }

   public void setData(byte[] data) {
      this.data = (byte[])Preconditions.checkNotNull(data, "Null data");
   }

   public void setData(ByteBuf buf) {
      Preconditions.checkNotNull(buf, "Null buffer");
      this.setData(ByteBufUtil.getBytes(buf));
   }

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (ProtocolConstants.isBeforeOrEq(protocolVersion, 5)) {
         this.tag = readString(buf);
         this.data = v17readArray(buf);
      } else {
         this.tag = protocolVersion >= 393 ? (String)MODERNISE.apply(readString(buf)) : readString(buf, 20);
         int maxSize = direction == ProtocolConstants.Direction.TO_SERVER ? 32767 : 1048576;
         boolean largePayloads = FlameCord.getInstance().getFlameCordConfiguration().isLargePayloads();
         Preconditions.checkArgument(largePayloads || buf.readableBytes() <= maxSize, "Payload too large (" + buf.readableBytes() + " bytes)");
         this.data = new byte[buf.readableBytes()];
         buf.readBytes(this.data);
      }
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (ProtocolConstants.isBeforeOrEq(protocolVersion, 5)) {
         writeString(this.tag, buf);
         v17writeArray(this.data, buf, this.allowExtendedPacket);
      } else {
         writeString(protocolVersion >= 393 ? (String)MODERNISE.apply(this.tag) : this.tag, buf);
         buf.writeBytes(this.data);
      }
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   public DataInput getStream() {
      return new DataInputStream(new ByteArrayInputStream(this.data));
   }

   @Generated
   public String getTag() {
      return this.tag;
   }

   @Generated
   public byte[] getData() {
      return this.data;
   }

   @Generated
   public boolean isAllowExtendedPacket() {
      return this.allowExtendedPacket;
   }

   @Generated
   public void setTag(String tag) {
      this.tag = tag;
   }

   @Generated
   public void setAllowExtendedPacket(boolean allowExtendedPacket) {
      this.allowExtendedPacket = allowExtendedPacket;
   }

   @Generated
   public String toString() {
      String var10000 = this.getTag();
      return "PluginMessage(tag=" + var10000 + ", data=" + Arrays.toString(this.getData()) + ", allowExtendedPacket=" + this.isAllowExtendedPacket() + ")";
   }

   @Generated
   public PluginMessage() {
      this.allowExtendedPacket = false;
   }

   @Generated
   public PluginMessage(String tag, byte[] data, boolean allowExtendedPacket) {
      this.allowExtendedPacket = false;
      this.tag = tag;
      this.data = data;
      this.allowExtendedPacket = allowExtendedPacket;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PluginMessage)) {
         return false;
      } else {
         PluginMessage other = (PluginMessage)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.isAllowExtendedPacket() != other.isAllowExtendedPacket()) {
            return false;
         } else {
            Object this$tag = this.getTag();
            Object other$tag = other.getTag();
            if (this$tag == null) {
               if (other$tag != null) {
                  return false;
               }
            } else if (!this$tag.equals(other$tag)) {
               return false;
            }

            if (!Arrays.equals(this.getData(), other.getData())) {
               return false;
            } else {
               return true;
            }
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PluginMessage;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + (this.isAllowExtendedPacket() ? 79 : 97);
      Object $tag = this.getTag();
      result = result * 59 + ($tag == null ? 43 : $tag.hashCode());
      result = result * 59 + Arrays.hashCode(this.getData());
      return result;
   }
}
