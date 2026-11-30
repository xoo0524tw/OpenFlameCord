package se.llbit.nbt;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;

public class DumpNBT {
   public static void main(String[] args) throws IOException {
      if (args.length > 0) {
         FileInputStream fin = new FileInputStream(args[0]);

         try {
            GZIPInputStream gzin = new GZIPInputStream(fin);

            try {
               DataInputStream in = new DataInputStream(gzin);

               try {
                  Tag root = NamedTag.read(in);
                  System.out.println(root.dumpTree());
               } catch (Throwable var9) {
                  try {
                     in.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }

                  throw var9;
               }

               in.close();
            } catch (Throwable var10) {
               try {
                  gzin.close();
               } catch (Throwable var7) {
                  var10.addSuppressed(var7);
               }

               throw var10;
            }

            gzin.close();
         } catch (Throwable var11) {
            try {
               fin.close();
            } catch (Throwable var6) {
               var11.addSuppressed(var6);
            }

            throw var11;
         }

         fin.close();
      } else {
         System.err.println("Missing filename argument.");
         System.err.println("Usage: DumpNBT <GZipped NBT file>");
      }

   }
}
