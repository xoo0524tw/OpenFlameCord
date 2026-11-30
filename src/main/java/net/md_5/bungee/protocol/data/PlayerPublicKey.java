package net.md_5.bungee.protocol.data;

import java.util.Arrays;
import lombok.Generated;

public class PlayerPublicKey {
   private final long expiry;
   private final byte[] key;
   private final byte[] signature;

   @Generated
   public PlayerPublicKey(long expiry, byte[] key, byte[] signature) {
      this.expiry = expiry;
      this.key = key;
      this.signature = signature;
   }

   @Generated
   public long getExpiry() {
      return this.expiry;
   }

   @Generated
   public byte[] getKey() {
      return this.key;
   }

   @Generated
   public byte[] getSignature() {
      return this.signature;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof PlayerPublicKey)) {
         return false;
      } else {
         PlayerPublicKey other = (PlayerPublicKey)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getExpiry() != other.getExpiry()) {
            return false;
         } else if (!Arrays.equals(this.getKey(), other.getKey())) {
            return false;
         } else {
            return Arrays.equals(this.getSignature(), other.getSignature());
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof PlayerPublicKey;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      long $expiry = this.getExpiry();
      result = result * 59 + (int)($expiry >>> 32 ^ $expiry);
      result = result * 59 + Arrays.hashCode(this.getKey());
      result = result * 59 + Arrays.hashCode(this.getSignature());
      return result;
   }

   @Generated
   public String toString() {
      long var10000 = this.getExpiry();
      return "PlayerPublicKey(expiry=" + var10000 + ", key=" + Arrays.toString(this.getKey()) + ", signature=" + Arrays.toString(this.getSignature()) + ")";
   }
}
