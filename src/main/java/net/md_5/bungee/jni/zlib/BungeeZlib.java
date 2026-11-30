package net.md_5.bungee.jni.zlib;

import io.netty.buffer.ByteBuf;
import java.util.zip.DataFormatException;

public interface BungeeZlib {
   int OUTPUT_BUFFER_SIZE = 8192;

   void init(boolean var1, int var2);

   void free();

   void process(ByteBuf var1, ByteBuf var2) throws DataFormatException;

   boolean allowComposite();
}
