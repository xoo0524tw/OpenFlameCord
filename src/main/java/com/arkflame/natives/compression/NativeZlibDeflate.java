package com.arkflame.natives.compression;

public class NativeZlibDeflate {
   public static native long init(int var0);

   public static native long free(long var0);

   public static native int process(long var0, long var2, int var4, long var5, int var7);

   public static native int processHeap(long var0, byte[] var2, int var3, int var4, byte[] var5, int var6, int var7);
}
