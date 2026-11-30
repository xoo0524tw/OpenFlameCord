package dev._2lstudios.flamecord.antibot.addressdata;

import com.google.common.net.InetAddresses;

public final class FirewallAddress {
   public static final String IPV4_SET = "flamecord";
   public static final String IPV6_SET = "flamecord6";

   private FirewallAddress() {
   }

   public static String canonical(String address) {
      if (address == null) {
         return null;
      } else {
         String text = address.trim();
         if (text.startsWith("[") && text.endsWith("]")) {
            text = text.substring(1, text.length() - 1);
         }

         int scope = text.indexOf(37);
         if (scope != -1) {
            if (scope == text.length() - 1) {
               return null;
            }

            text = text.substring(0, scope);
         }

         if (!InetAddresses.isInetAddress(text)) {
            return null;
         } else {
            try {
               return InetAddresses.toAddrString(InetAddresses.forString(text));
            } catch (IllegalArgumentException var4) {
               return null;
            }
         }
      }
   }

   public static String ipset(String canonicalAddress) {
      if (canonicalAddress == null) {
         return null;
      } else {
         return canonicalAddress.indexOf(58) == -1 ? "flamecord" : "flamecord6";
      }
   }

   public static String sanitize(String text) {
      if (text == null) {
         return null;
      } else {
         text = text.trim();
         if (text.startsWith("/")) {
            text = text.substring(1);
         }

         if (text.startsWith("[")) {
            int end = text.indexOf(93);
            if (end != -1) {
               String inner = text.substring(1, end);
               String ip = canonical(inner);
               return ip != null ? ip : inner;
            }
         }

         String ip = canonical(text);
         if (ip != null) {
            return ip;
         } else {
            int colon = text.indexOf(58);
            return colon != -1 && colon == text.lastIndexOf(58) ? text.substring(0, colon) : text;
         }
      }
   }
}
