package dev._2lstudios.flamecord.utils.iridiumcolorapi.patterns;

import dev._2lstudios.flamecord.utils.iridiumcolorapi.IridiumColorAPI;
import java.util.regex.Matcher;
import net.md_5.bungee.api.ChatColor;

public class SolidPattern implements Pattern {
   java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("<SOLID:([0-9A-Fa-f]{6})>|#\\{([0-9A-Fa-f]{6})}");

   public String process(String string, int protocol) {
      String var10001;
      ChatColor var10002;
      for(Matcher matcher = this.pattern.matcher(string); matcher.find(); string = string.replace(var10001, "" + String.valueOf(var10002))) {
         String color = matcher.group(1);
         if (color == null) {
            color = matcher.group(2);
         }

         var10001 = matcher.group();
         var10002 = IridiumColorAPI.getColor(color, protocol);
      }

      return string;
   }
}
