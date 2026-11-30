package net.md_5.bungee.api.event;

import lombok.Generated;
import net.md_5.bungee.api.Callback;
import net.md_5.bungee.api.ServerPing;
import net.md_5.bungee.api.connection.PendingConnection;

public class ProxyPingEvent extends AsyncEvent<ProxyPingEvent> {
   private final PendingConnection connection;
   private ServerPing response;

   public ProxyPingEvent(PendingConnection connection, ServerPing response, Callback<ProxyPingEvent> done) {
      super(done);
      this.connection = connection;
      this.response = response;
   }

   @Generated
   public PendingConnection getConnection() {
      return this.connection;
   }

   @Generated
   public ServerPing getResponse() {
      return this.response;
   }

   @Generated
   public void setResponse(ServerPing response) {
      this.response = response;
   }

   @Generated
   public String toString() {
      String var10000 = String.valueOf(this.getConnection());
      return "ProxyPingEvent(connection=" + var10000 + ", response=" + String.valueOf(this.getResponse()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ProxyPingEvent)) {
         return false;
      } else {
         ProxyPingEvent other = (ProxyPingEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$connection = this.getConnection();
            Object other$connection = other.getConnection();
            if (this$connection == null) {
               if (other$connection != null) {
                  return false;
               }
            } else if (!this$connection.equals(other$connection)) {
               return false;
            }

            Object this$response = this.getResponse();
            Object other$response = other.getResponse();
            if (this$response == null) {
               if (other$response != null) {
                  return false;
               }
            } else if (!this$response.equals(other$response)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ProxyPingEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $connection = this.getConnection();
      result = result * 59 + ($connection == null ? 43 : $connection.hashCode());
      Object $response = this.getResponse();
      result = result * 59 + ($response == null ? 43 : $response.hashCode());
      return result;
   }
}
