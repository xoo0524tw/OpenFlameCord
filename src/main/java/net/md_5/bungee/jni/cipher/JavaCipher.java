package net.md_5.bungee.jni.cipher;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.FastThreadLocal;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;

public class JavaCipher implements BungeeCipher {
   private final Cipher cipher;
   private static final FastThreadLocal<byte[]> heapInLocal = new EmptyByteThreadLocal();
   private static final FastThreadLocal<byte[]> heapOutLocal = new EmptyByteThreadLocal();

   public JavaCipher() {
      try {
         this.cipher = Cipher.getInstance("AES/CFB8/NoPadding");
      } catch (GeneralSecurityException ex) {
         throw new RuntimeException(ex);
      }
   }

   public void init(boolean forEncryption, SecretKey key) throws GeneralSecurityException {
      int mode = forEncryption ? 1 : 2;
      this.cipher.init(mode, key, new IvParameterSpec(key.getEncoded()));
   }

   public void cipher(ByteBuf in, ByteBuf out) throws ShortBufferException {
      int readableBytes = in.readableBytes();
      byte[] heapIn = this.bufToByte(in);
      byte[] heapOut = (byte[])heapOutLocal.get();
      int outputSize = this.cipher.getOutputSize(readableBytes);
      if (heapOut.length < outputSize) {
         heapOut = new byte[outputSize];
         heapOutLocal.set(heapOut);
      }

      out.writeBytes(heapOut, 0, this.cipher.update(heapIn, 0, readableBytes, heapOut));
   }

   public ByteBuf cipher(ChannelHandlerContext ctx, ByteBuf in) throws ShortBufferException {
      int readableBytes = in.readableBytes();
      byte[] heapIn = this.bufToByte(in);
      int outputSize = this.cipher.getOutputSize(readableBytes);
      byte[] heapOut = (byte[])heapOutLocal.get();
      if (heapOut.length < outputSize) {
         heapOut = new byte[outputSize];
         heapOutLocal.set(heapOut);
      }

      ByteBuf out = ctx.alloc().directBuffer(outputSize);

      try {
         out.writeBytes(heapOut, 0, this.cipher.update(heapIn, 0, readableBytes, heapOut));
         return out;
      } catch (Throwable t) {
         out.release();
         throw t;
      }
   }

   public void free() {
   }

   private byte[] bufToByte(ByteBuf in) {
      byte[] heapIn = (byte[])heapInLocal.get();
      int readableBytes = in.readableBytes();
      if (heapIn.length < readableBytes) {
         heapIn = new byte[readableBytes];
         heapInLocal.set(heapIn);
      }

      in.readBytes(heapIn, 0, readableBytes);
      return heapIn;
   }

   public boolean allowComposite() {
      return true;
   }

   private static class EmptyByteThreadLocal extends FastThreadLocal<byte[]> {
      protected byte[] initialValue() {
         return new byte[0];
      }
   }
}
