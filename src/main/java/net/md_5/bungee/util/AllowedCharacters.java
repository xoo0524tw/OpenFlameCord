package net.md_5.bungee.util;

import lombok.Generated;

public final class AllowedCharacters {
   public static boolean isChatAllowedCharacter(char character) {
      return character != 167 && character >= ' ' && character != 127;
   }

   private static boolean isNameAllowedCharacter(char c, boolean onlineMode) {
      if (onlineMode) {
         return c >= 'a' && c <= 'z' || c >= '0' && c <= '9' || c >= 'A' && c <= 'Z' || c == '_';
      } else {
         return isChatAllowedCharacter(c) && c != ' ' && c != '.';
      }
   }

   public static boolean isValidName(String name, boolean onlineMode) {
      if (!name.isEmpty() && name.length() <= 16) {
         int index = 0;

         for(int len = name.length(); index < len; ++index) {
            if (!isNameAllowedCharacter(name.charAt(index), onlineMode)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Generated
   private AllowedCharacters() {
   }
}
