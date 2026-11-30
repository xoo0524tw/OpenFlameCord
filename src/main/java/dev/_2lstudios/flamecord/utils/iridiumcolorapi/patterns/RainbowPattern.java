package dev._2lstudios.flamecord.utils.iridiumcolorapi.patterns;

import dev._2lstudios.flamecord.utils.iridiumcolorapi.IridiumColorAPI;
import java.util.regex.Matcher;

public class RainbowPattern implements Pattern {
   java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("<RAINBOW([0-9]{1,3})>(.*?)</RAINBOW>");

   public String process(String string, int protocol) {
      String saturation;
      String content;
      for(Matcher matcher = this.pattern.matcher(string); matcher.find(); string = string.replace(matcher.group(), IridiumColorAPI.rainbow(content, Float.parseFloat(saturation), protocol))) {
         saturation = matcher.group(1);
         content = matcher.group(2);
      }

      return string;
   }
}
