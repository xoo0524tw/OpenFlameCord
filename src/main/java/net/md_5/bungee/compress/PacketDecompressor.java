package net.md_5.bungee.compress;

import com.arkflame.flamecord.natives.MoreByteBufUtils;
import com.arkflame.flamecord.natives.Natives;
import com.arkflame.flamecord.natives.compress.Compressor;
import com.google.common.base.Preconditions;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.List;
import lombok.Generated;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.OverflowPacketException;

public class PacketDecompressor extends MessageToMessageDecoder<ByteBuf> {
   private static final int MAX_DECOMPRESSED_LEN = 8388608;
   private final int compressionThreshold;
   private final int compressionLevel;
   private final Compressor compressor;
   private boolean checking = false;

   public PacketDecompressor(int compressionThreshold, int compressionLevel) {
      this.compressionThreshold = compressionThreshold;
      this.compressionLevel = compressionLevel;
      this.compressor = Natives.getCompressorFactory().create(compressionLevel);
   }

   public void handlerRemoved(ChannelHandlerContext ctx) throws Exception {
      this.compressor.close();
   }

   protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
      int size = DefinedPacket.readVarInt(in);
      if (size == 0) {
         out.add(in.retain());
      } else {
         if (size > 8388608) {
            throw new OverflowPacketException("Packet may not be larger than 8388608 bytes");
         }

         ByteBuf compatibleIn = MoreByteBufUtils.ensureCompatible(ctx.alloc(), this.compressor, in);
         ByteBuf decompressed = ctx.alloc().directBuffer(size, 8388608);

         try {
            this.compressor.inflate(compatibleIn, decompressed, size);
            Preconditions.checkArgument(decompressed.readableBytes() == size, "Decompressed size %s is not equal to actual decompressed bytes", size, decompressed.readableBytes());
            out.add(decompressed);
            decompressed = null;
         } finally {
            if (decompressed != null) {
               decompressed.release();
            }

            compatibleIn.release();
         }
      }

   }

   @Generated
   public void setChecking(boolean checking) {
      this.checking = checking;
   }
}
