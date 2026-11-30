package net.md_5.bungee.protocol.packet;

import io.netty.buffer.ByteBuf;
import java.util.Locale;
import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.data.NumberFormat;
import net.md_5.bungee.protocol.util.Either;

public class ScoreboardObjective extends DefinedPacket {
   private String name;
   private Either<String, BaseComponent> value;
   private HealthDisplay type;
   private byte action;
   private NumberFormat numberFormat;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (ProtocolConstants.isBeforeOrEq(protocolVersion, 5)) {
         this.name = readString(buf);
         this.value = readEitherBaseComponent(buf, protocolVersion, true);
         this.action = buf.readByte();
      } else {
         this.name = readString(buf);
         this.action = buf.readByte();
         if (this.action == 0 || this.action == 2) {
            if (protocolVersion >= 393) {
               this.value = readEitherBaseComponent(buf, protocolVersion, false);
               this.type = ScoreboardObjective.HealthDisplay.values()[readVarInt(buf)];
            } else {
               this.value = readEitherBaseComponent(buf, protocolVersion, true);
               this.type = ScoreboardObjective.HealthDisplay.fromString(readString(buf));
            }

            if (protocolVersion >= 765) {
               this.numberFormat = (NumberFormat)readNullable((b) -> readNumberFormat(b, protocolVersion), buf);
            }
         }

      }
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (ProtocolConstants.isBeforeOrEq(protocolVersion, 5)) {
         writeString(this.name, buf);
         writeEitherBaseComponent(this.value, buf, protocolVersion);
         buf.writeByte(this.action);
      } else {
         writeString(this.name, buf);
         buf.writeByte(this.action);
         if (this.action == 0 || this.action == 2) {
            writeEitherBaseComponent(this.value, buf, protocolVersion);
            if (protocolVersion >= 393) {
               writeVarInt(this.type.ordinal(), buf);
            } else {
               writeString(this.type.toString(), buf);
            }

            if (protocolVersion >= 765) {
               writeNullable(this.numberFormat, (s, b) -> DefinedPacket.writeNumberFormat(s, b, protocolVersion), buf);
            }
         }

      }
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public String getName() {
      return this.name;
   }

   @Generated
   public Either<String, BaseComponent> getValue() {
      return this.value;
   }

   @Generated
   public HealthDisplay getType() {
      return this.type;
   }

   @Generated
   public byte getAction() {
      return this.action;
   }

   @Generated
   public NumberFormat getNumberFormat() {
      return this.numberFormat;
   }

   @Generated
   public void setName(String name) {
      this.name = name;
   }

   @Generated
   public void setValue(Either<String, BaseComponent> value) {
      this.value = value;
   }

   @Generated
   public void setType(HealthDisplay type) {
      this.type = type;
   }

   @Generated
   public void setAction(byte action) {
      this.action = action;
   }

   @Generated
   public void setNumberFormat(NumberFormat numberFormat) {
      this.numberFormat = numberFormat;
   }

   @Generated
   public String toString() {
      String var10000 = this.getName();
      return "ScoreboardObjective(name=" + var10000 + ", value=" + String.valueOf(this.getValue()) + ", type=" + String.valueOf(this.getType()) + ", action=" + this.getAction() + ", numberFormat=" + String.valueOf(this.getNumberFormat()) + ")";
   }

   @Generated
   public ScoreboardObjective() {
   }

   @Generated
   public ScoreboardObjective(String name, Either<String, BaseComponent> value, HealthDisplay type, byte action, NumberFormat numberFormat) {
      this.name = name;
      this.value = value;
      this.type = type;
      this.action = action;
      this.numberFormat = numberFormat;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ScoreboardObjective)) {
         return false;
      } else {
         ScoreboardObjective other = (ScoreboardObjective)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getAction() != other.getAction()) {
            return false;
         } else {
            Object this$name = this.getName();
            Object other$name = other.getName();
            if (this$name == null) {
               if (other$name != null) {
                  return false;
               }
            } else if (!this$name.equals(other$name)) {
               return false;
            }

            Object this$value = this.getValue();
            Object other$value = other.getValue();
            if (this$value == null) {
               if (other$value != null) {
                  return false;
               }
            } else if (!this$value.equals(other$value)) {
               return false;
            }

            Object this$type = this.getType();
            Object other$type = other.getType();
            if (this$type == null) {
               if (other$type != null) {
                  return false;
               }
            } else if (!this$type.equals(other$type)) {
               return false;
            }

            Object this$numberFormat = this.getNumberFormat();
            Object other$numberFormat = other.getNumberFormat();
            if (this$numberFormat == null) {
               if (other$numberFormat != null) {
                  return false;
               }
            } else if (!this$numberFormat.equals(other$numberFormat)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof ScoreboardObjective;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getAction();
      Object $name = this.getName();
      result = result * 59 + ($name == null ? 43 : $name.hashCode());
      Object $value = this.getValue();
      result = result * 59 + ($value == null ? 43 : $value.hashCode());
      Object $type = this.getType();
      result = result * 59 + ($type == null ? 43 : $type.hashCode());
      Object $numberFormat = this.getNumberFormat();
      result = result * 59 + ($numberFormat == null ? 43 : $numberFormat.hashCode());
      return result;
   }

   public static enum HealthDisplay {
      INTEGER,
      HEARTS;

      public String toString() {
         return super.toString().toLowerCase(Locale.ROOT);
      }

      public static HealthDisplay fromString(String s) {
         return valueOf(s.toUpperCase(Locale.ROOT));
      }
   }
}
