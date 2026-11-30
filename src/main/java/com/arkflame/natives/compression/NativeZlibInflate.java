package com.arkflame.natives.compression;

import java.util.zip.DataFormatException;

public class NativeZlibInflate {
   public static native long init();

   public static native long free(long var0);

   public static native boolean process(long var0, long var2, int var4, long var5, int var7) throws DataFormatException;

   public static native boolean processHeap(long var0, byte[] var2, int var3, int var4, byte[] var5, int var6, int var7) throws DataFormatException;
}
