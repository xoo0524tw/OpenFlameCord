package se.llbit.nbt;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class ShortTag extends SpecificTag {
   public final short value;

   public static SpecificTag read(DataInputStream in) {
      try {
         return new ShortTag(in.readShort());
      } catch (IOException e) {
         return new ErrorTag("IOException while reading TAG_Short:\n" + e.getMessage());
      }
   }

   public void write(DataOutputStream out) throws IOException {
      out.writeShort(this.getData());
   }

   public ShortTag(short value) {
      this.value = value;
   }

   public short getData() {
      return this.value;
   }

   public String extraInfo() {
      return ": " + this.getData();
   }

   public String type() {
      return "TAG_Short";
   }

   public String tagName() {
      return "TAG_Short";
   }

   public int tagType() {
      return 2;
   }

   public boolean boolValue() {
      return this.getData() != 0;
   }

   public boolean boolValue(boolean defaultValue) {
      return this.getData() != 0;
   }

   public short shortValue() {
      return this.getData();
   }

   public short shortValue(short defaultValue) {
      return this.getData();
   }

   public boolean equals(Object obj) {
      return this == obj || obj instanceof ShortTag && ((ShortTag)obj).value == this.value;
   }

   public int hashCode() {
      return this.value;
   }
}
