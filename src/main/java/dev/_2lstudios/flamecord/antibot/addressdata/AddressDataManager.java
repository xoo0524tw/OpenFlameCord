package dev._2lstudios.flamecord.antibot.addressdata;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.HashMap;
import java.util.Map;

public class AddressDataManager {
   private Map<String, AddressData> addressData = new HashMap();

   public String sanitizeAddress(String text) {
      return FirewallAddress.sanitize(text);
   }

   public AddressData getAddressData(String addressString) {
      addressString = this.sanitizeAddress(addressString);
      if (this.addressData.containsKey(addressString)) {
         return (AddressData)this.addressData.get(addressString);
      } else {
         AddressData data = new AddressData(addressString);
         this.addressData.put(addressString, data);
         return data;
      }
   }

   public AddressData getAddressData(SocketAddress address) {
      if (!(address instanceof InetSocketAddress inetAddress)) {
         return this.getAddressData(address.toString());
      } else {
         String addressString = inetAddress.isUnresolved() ? inetAddress.getHostString() : inetAddress.getAddress().getHostAddress();
         return this.getAddressData(addressString);
      }
   }

   public int getAddresCount() {
      return this.addressData.size();
   }
}
