package se.llbit.nbt;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CompoundTag extends SpecificTag implements Iterable<NamedTag> {
   final Map<String, NamedTag> items = new LinkedHashMap();

   public void add(String name, SpecificTag tag) {
      this.items.put(name, new NamedTag(name, tag));
   }

   public static SpecificTag read(DataInputStream in) {
      CompoundTag tagThis = new CompoundTag();

      while(true) {
         Tag last = NamedTag.read(in);
         if (last.isEnd()) {
            return tagThis;
         }

         tagThis.add((NamedTag)last);
      }
   }

   public void write(DataOutputStream out) throws IOException {
      for(NamedTag tag : this.items.values()) {
         tag.write(out);
      }

      out.writeByte(0);
   }

   static Map<String, Tag> partialParse(DataInputStream in, String prefix, Map<String, Tag> result, Set<String> request, Set<String> prefixes) {
      try {
         while(true) {
            byte type = in.readByte();
            if (type != 0) {
               SpecificTag name = StringTag.read(in);
               String tag = prefix + "." + name.stringValue();
               boolean parsed = NamedTag.partiallyParseTag(in, result, request, prefixes, type, tag);
               if (parsed) {
                  if (!request.isEmpty()) {
                     continue;
                  }

                  return result;
               }

               SpecificTag.skip(type, in);
               continue;
            }
         }
      } catch (IOException var9) {
      }

      return result;
   }

   static void skip(DataInputStream in) {
      try {
         while(true) {
            byte itemType = in.readByte();
            if (itemType != 0) {
               StringTag.skip(in);
               SpecificTag.skip(itemType, in);
               continue;
            }
         }
      } catch (IOException var2) {
      }

   }

   public void printTag(StringBuilder buff, String indent) {
      buff.append(indent);
      this.printTagInfo(buff);

      for(NamedTag tag : this.items.values()) {
         buff.append(String.format("%s  %s:\n", indent, tag.name()));
         tag.tag.printTag(buff, indent + "    ");
      }

   }

   public CompoundTag() {
   }

   public CompoundTag(List<? extends NamedTag> items) {
      for(NamedTag tag : items) {
         this.items.put(tag.name, tag);
      }

   }

   public int size() {
      return this.items.size();
   }

   public void add(NamedTag node) {
      this.items.put(node.name, node);
   }

   public String toString() {
      return this.dumpTree();
   }

   public String type() {
      return "TAG_Compound";
   }

   public String tagName() {
      return "TAG_Compound";
   }

   public int tagType() {
      return 10;
   }

   public boolean isCompoundTag() {
      return true;
   }

   public Tag get(String name) {
      return (Tag)(this.items.containsKey(name) ? ((NamedTag)this.items.get(name)).unpack() : new ErrorTag("No item named \"" + name + "\" in this compound tag."));
   }

   public Iterator<NamedTag> iterator() {
      return this.items.values().iterator();
   }

   public CompoundTag asCompound() {
      return this;
   }

   public boolean isEmpty() {
      return this.items.isEmpty();
   }

   public boolean equals(Object obj) {
      if (obj == this) {
         return true;
      } else if (!(obj instanceof CompoundTag)) {
         return false;
      } else {
         CompoundTag other = (CompoundTag)obj;

         for(NamedTag tag : this.items.values()) {
            if (!other.get(tag.name()).equals(tag.tag)) {
               return false;
            }
         }

         for(NamedTag tag : other.items.values()) {
            if (!this.get(tag.name()).equals(tag.tag)) {
               return false;
            }
         }

         return true;
      }
   }

   public int hashCode() {
      return this.items.hashCode();
   }
}
