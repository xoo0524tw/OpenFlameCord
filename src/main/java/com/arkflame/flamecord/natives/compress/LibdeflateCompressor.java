package com.arkflame.flamecord.natives.compress;

import com.arkflame.natives.compression.NativeZlibDeflate;
import com.arkflame.natives.compression.NativeZlibInflate;
import com.google.common.base.Preconditions;
import io.netty.buffer.ByteBuf;
import java.util.zip.DataFormatException;

public class LibdeflateCompressor implements Compressor {
   private final long inflateCtx;
   private final long deflateCtx;
   private boolean disposed = false;

   public LibdeflateCompressor(int level) {
      int correctedLevel = level == -1 ? 6 : level;
      if (correctedLevel > 12 || correctedLevel < 1) {
         throw new IllegalArgumentException("Invalid compression level " + level);
      }
      this.inflateCtx = NativeZlibInflate.init();
      this.deflateCtx = NativeZlibDeflate.init(correctedLevel);
   }

   public void inflate(ByteBuf source, ByteBuf destination, int uncompressedSize) throws DataFormatException {
      this.ensureNotDisposed();
      destination.ensureWritable(uncompressedSize);
      if (source.hasMemoryAddress() && destination.hasMemoryAddress()) {
         long sourceAddress = source.memoryAddress() + (long)source.readerIndex();
         long destinationAddress = destination.memoryAddress() + (long)destination.writerIndex();
         boolean success = NativeZlibInflate.process(this.inflateCtx, sourceAddress, source.readableBytes(), destinationAddress, uncompressedSize);
         if (!success) {
            throw new DataFormatException("Failed to inflate data");
         }
         destination.writerIndex(destination.writerIndex() + uncompressedSize);
         source.readerIndex(source.writerIndex());
         return;
      }

      byte[] srcArray;
      int srcOffset;
      int srcLength = source.readableBytes();
      if (source.hasArray()) {
         srcArray = source.array();
         srcOffset = source.arrayOffset() + source.readerIndex();
      } else {
         srcArray = new byte[srcLength];
         source.readBytes(srcArray);
         srcOffset = 0;
      }

      byte[] dstArray;
      int dstOffset;
      if (destination.hasArray()) {
         dstArray = destination.array();
         dstOffset = destination.arrayOffset() + destination.writerIndex();
      } else {
         dstArray = new byte[uncompressedSize];
         dstOffset = 0;
      }

      boolean success = NativeZlibInflate.processHeap(this.inflateCtx, srcArray, srcOffset, srcLength, dstArray, dstOffset, uncompressedSize);
      if (!success) {
         throw new DataFormatException("Failed to inflate data on heap");
      }
      if (destination.hasArray()) {
         destination.writerIndex(destination.writerIndex() + uncompressedSize);
      } else {
         destination.writeBytes(dstArray, 0, uncompressedSize);
      }
      source.readerIndex(source.writerIndex());
   }

   public void deflate(ByteBuf source, ByteBuf destination) throws DataFormatException {
      this.ensureNotDisposed();
      if (source.hasMemoryAddress() && destination.hasMemoryAddress()) {
         long sourceAddress = source.memoryAddress() + (long)source.readerIndex();
         int sourceLength = source.readableBytes();

         while (true) {
            long destinationAddress = destination.memoryAddress() + (long)destination.writerIndex();
            int destinationLength = destination.writableBytes();
            int produced = NativeZlibDeflate.process(this.deflateCtx, sourceAddress, sourceLength, destinationAddress, destinationLength);
            if (produced > 0) {
               destination.writerIndex(destination.writerIndex() + produced);
               source.readerIndex(source.writerIndex());
               break;
            }

            if (produced == 0) {
               destination.ensureWritable(destination.capacity() * 2);
            } else {
               throw new DataFormatException("libdeflate returned error code " + produced);
            }
         }
         return;
      }

      byte[] srcArray;
      int srcOffset;
      int srcLength = source.readableBytes();
      if (source.hasArray()) {
         srcArray = source.array();
         srcOffset = source.arrayOffset() + source.readerIndex();
      } else {
         srcArray = new byte[srcLength];
         source.readBytes(srcArray);
         srcOffset = 0;
      }

      while (true) {
         byte[] dstArray;
         int dstOffset;
         int dstLength = destination.writableBytes();
         if (destination.hasArray()) {
            dstArray = destination.array();
            dstOffset = destination.arrayOffset() + destination.writerIndex();
         } else {
            dstArray = new byte[dstLength];
            dstOffset = 0;
         }

         int produced = NativeZlibDeflate.processHeap(this.deflateCtx, srcArray, srcOffset, srcLength, dstArray, dstOffset, dstLength);
         if (produced > 0) {
            if (destination.hasArray()) {
               destination.writerIndex(destination.writerIndex() + produced);
            } else {
               destination.writeBytes(dstArray, 0, produced);
            }
            source.readerIndex(source.writerIndex());
            break;
         }

         if (produced == 0) {
            destination.ensureWritable(destination.capacity() * 2);
         } else {
            throw new DataFormatException("libdeflate returned error code " + produced + " on heap");
         }
      }
   }

   private void ensureNotDisposed() {
      Preconditions.checkState(!this.disposed, "Object already disposed");
   }

   public void close() {
      if (!this.disposed) {
         NativeZlibInflate.free(this.inflateCtx);
         NativeZlibDeflate.free(this.deflateCtx);
      }

      this.disposed = true;
   }

   public boolean isNeedDirectBuffer() {
      return false;
   }
}
