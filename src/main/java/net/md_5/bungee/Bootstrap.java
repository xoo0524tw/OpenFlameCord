package net.md_5.bungee;

public class Bootstrap {
   public static void main(String[] args) throws Exception {
      if ((double)Float.parseFloat(System.getProperty("java.class.version")) < (double)61.0F) {
         System.err.println("*** ERROR *** FlameCord requires Java 17 or above to function! Please download and install it!");
         System.out.println("You can check your Java version with the command: java -version");
      } else {
         BungeeCordLauncher.main(args);
      }
   }
}
