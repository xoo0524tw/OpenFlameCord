package dev._2lstudios.flamecord.antibot.check;

import com.maxmind.db.CHMCache;
import com.maxmind.db.MaxMindDbConstructor;
import com.maxmind.db.MaxMindDbParameter;
import com.maxmind.db.Reader;
import dev._2lstudios.flamecord.FlameCord;
import dev._2lstudios.flamecord.antibot.LoggerWrapper;
import dev._2lstudios.flamecord.antibot.addressdata.AddressData;
import dev._2lstudios.flamecord.antibot.addressdata.AddressDataManager;
import dev._2lstudios.flamecord.configuration.FlameCordConfiguration;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.URL;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.util.Collection;
import java.util.logging.Level;

public class CountryCheck {
   private FlameCordConfiguration config = FlameCord.getInstance().getFlameCordConfiguration();
   private LoggerWrapper logger = FlameCord.getInstance().getLoggerWrapper();
   private AddressDataManager addressDataManager;
   private Reader maxMindReader;

   public CountryCheck(AddressDataManager addressDataManager) {
      this.addressDataManager = addressDataManager;
   }

   public boolean isEnabled() {
      return this.config.isAntibotCountryEnabled();
   }

   public void download(URL url, File file) throws Exception {
      InputStream in = url.openStream();

      try {
         Files.copy(in, file.toPath(), new CopyOption[0]);
      } catch (Throwable var7) {
         if (in != null) {
            try {
               in.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (in != null) {
         in.close();
      }

   }

   public void load() {
      if (this.isEnabled()) {
         File file = new File("GeoLite2-Country.mmdb");

         try {
            if (!file.exists()) {
               System.out.println("Starting download of MaxMindDB (This will take some seconds...)");
               this.download(new URL("https://git.io/GeoLite2-Country.mmdb"), file);
            }

            this.maxMindReader = new Reader(file, new CHMCache());
         } catch (Exception var3) {
            System.out.println("MaxMindDB was not able to download!");
         }

      }
   }

   public void unload() {
      try {
         if (this.maxMindReader != null) {
            this.maxMindReader.close();
         }
      } catch (IOException var2) {
      }

   }

   private boolean isBlacklisted(FlameCordConfiguration config, String isoCode) {
      Collection<String> countryBlacklist = config.getAntibotCountryBlacklist();
      if (countryBlacklist != null && !countryBlacklist.isEmpty()) {
         for(String blacklisted : config.getAntibotCountryBlacklist()) {
            if (isoCode.contains(blacklisted)) {
               return true;
            }
         }
      }

      Collection<String> countryWhitelist = config.getAntibotCountryWhitelist();
      if (countryWhitelist != null && !countryWhitelist.isEmpty()) {
         return !countryWhitelist.contains(isoCode);
      } else {
         return false;
      }
   }

   public String getIsoCode(InetAddress address) {
      try {
         LookupResult lookupResult = (LookupResult)this.maxMindReader.get(address, LookupResult.class);
         if (lookupResult == null) {
            return "LOCAL";
         } else {
            Country country = lookupResult.getCountry();
            String isoCode = country.getIsoCode();
            return isoCode;
         }
      } catch (Exception var5) {
         return null;
      }
   }

   public boolean check(SocketAddress remoteAddress) {
      if (this.config.isAntibotCountryEnabled()) {
         AddressData addressData = this.addressDataManager.getAddressData(remoteAddress);
         if (addressData.isWhitelisted()) {
            return false;
         }

         String addressCountry = addressData.getCountry();
         String country;
         if (addressCountry != null) {
            country = addressCountry;
         } else {
            country = this.getIsoCode(((InetSocketAddress)remoteAddress).getAddress());
            addressData.setCountry(country);
         }

         if (country != null && this.isBlacklisted(this.config, country)) {
            if (this.config.isAntibotCountryLog()) {
               this.logger.log(Level.INFO, "[{0}] has his country blocked from the server", remoteAddress);
            }

            if (this.config.isAntibotCountryFirewall()) {
               addressData.firewall("Blacklisted country");
            }

            return true;
         }
      }

      return false;
   }

   public static class LookupResult {
      private final Country country;

      @MaxMindDbConstructor
      public LookupResult(@MaxMindDbParameter(name = "country") Country country) {
         this.country = country;
      }

      public Country getCountry() {
         return this.country;
      }
   }

   public static class Country {
      private final String isoCode;

      @MaxMindDbConstructor
      public Country(@MaxMindDbParameter(name = "iso_code") String isoCode) {
         this.isoCode = isoCode;
      }

      public String getIsoCode() {
         return this.isoCode;
      }
   }
}
