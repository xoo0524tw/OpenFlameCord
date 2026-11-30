package net.md_5.bungee.protocol.packet;

import com.google.common.base.Preconditions;
import io.netty.buffer.ByteBuf;
import java.util.HashMap;
import java.util.Map;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class DisconnectReportDetails extends DefinedPacket {
   private Map<String, String> details;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      int len = readVarInt(buf);
      Preconditions.checkArgument(len <= 32, "Too many details");
      this.details = new HashMap();

      for(int i = 0; i < len; ++i) {
         this.details.put(readString(buf, 128), readString(buf, 4096));
      }

   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      Preconditions.checkArgument(this.details.size() <= 32, "Too many details");
      writeVarInt(this.details.size(), buf);

      for(Map.Entry<String, String> detail : this.details.entrySet()) {
         writeString((String)detail.getKey(), buf, 128);
         writeString((String)detail.getValue(), buf, 4096);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public Map<String, String> getDetails() {
      return this.details;
   }

   @Generated
   public void setDetails(Map<String, String> details) {
      this.details = details;
   }

   @Generated
   public String toString() {
      return "DisconnectReportDetails(details=" + String.valueOf(this.getDetails()) + ")";
   }

   @Generated
   public DisconnectReportDetails() {
   }

   @Generated
   public DisconnectReportDetails(Map<String, String> details) {
      this.details = details;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof DisconnectReportDetails)) {
         return false;
      } else {
         DisconnectReportDetails other = (DisconnectReportDetails)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$details = this.getDetails();
            Object other$details = other.getDetails();
            if (this$details == null) {
               if (other$details != null) {
                  return false;
               }
            } else if (!this$details.equals(other$details)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof DisconnectReportDetails;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $details = this.getDetails();
      result = result * 59 + ($details == null ? 43 : $details.hashCode());
      return result;
   }
}
