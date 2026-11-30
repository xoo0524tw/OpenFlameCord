package net.md_5.bungee.protocol.packet;

import com.google.common.base.Preconditions;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import dev._2lstudios.flamecord.WrappedArgumentType;
import io.netty.buffer.ByteBuf;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import lombok.Generated;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class Commands extends DefinedPacket {
   private static final int FLAG_TYPE = 3;
   private static final int FLAG_EXECUTABLE = 4;
   private static final int FLAG_REDIRECT = 8;
   private static final int FLAG_SUGGESTIONS = 16;
   private static final int NODE_ROOT = 0;
   private static final int NODE_LITERAL = 1;
   private static final int NODE_ARGUMENT = 2;
   private RootCommandNode root;

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      int nodeCount = readVarInt(buf);
      NetworkNode[] nodes = new NetworkNode[nodeCount];
      Deque<NetworkNode> nodeQueue = new ArrayDeque(nodes.length);

      for(int i = 0; i < nodeCount; ++i) {
         byte flags = buf.readByte();
         int[] children = readVarIntArray(buf);
         int redirectNode = (flags & 8) != 0 ? readVarInt(buf) : 0;
         ArgumentBuilder argumentBuilder;
         switch (flags & 3) {
            case 0:
               argumentBuilder = null;
               break;
            case 1:
               argumentBuilder = LiteralArgumentBuilder.literal(readString(buf));
               break;
            case 2:
               String name = readString(buf);
               argumentBuilder = RequiredArgumentBuilder.argument(name, Commands.ArgumentRegistry.read(buf, protocolVersion));
               if ((flags & 16) != 0) {
                  String suggster = readString(buf);
                  ((RequiredArgumentBuilder)argumentBuilder).suggests(Commands.SuggestionRegistry.getProvider(suggster));
               }
               break;
            default:
               throw new IllegalArgumentException("Unhandled node type " + flags);
         }

         NetworkNode node = new NetworkNode(argumentBuilder, flags, redirectNode, children);
         nodes[i] = node;
         nodeQueue.add(node);
      }

      while(!nodeQueue.isEmpty()) {
         boolean mustCycle = false;
         Iterator<NetworkNode> iter = nodeQueue.iterator();

         while(iter.hasNext()) {
            NetworkNode node = (NetworkNode)iter.next();
            if (node.buildSelf(nodes)) {
               iter.remove();
               mustCycle = true;
            }
         }

         if (!mustCycle) {
            throw new IllegalStateException("Did not finish building root node");
         }
      }

      int rootIndex = readVarInt(buf);
      this.root = (RootCommandNode)nodes[rootIndex].command;
   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      Map<CommandNode, Integer> indexMap = new LinkedHashMap();
      Deque<CommandNode> nodeQueue = new ArrayDeque();
      nodeQueue.add(this.root);

      while(!nodeQueue.isEmpty()) {
         CommandNode command = (CommandNode)nodeQueue.pollFirst();
         if (!indexMap.containsKey(command)) {
            int currentIndex = indexMap.size();
            indexMap.put(command, currentIndex);
            nodeQueue.addAll(command.getChildren());
            if (command.getRedirect() != null) {
               nodeQueue.add(command.getRedirect());
            }
         }
      }

      writeVarInt(indexMap.size(), buf);
      int currentIndex = 0;

      for(Map.Entry<CommandNode, Integer> entry : indexMap.entrySet()) {
         Preconditions.checkState((Integer)entry.getValue() == currentIndex++, "Iteration out of order!");
         CommandNode<?> node = entry.getKey();
         byte flags = 0;
         if (node.getRedirect() != null) {
            flags = (byte)(flags | 8);
         }

         if (node.getCommand() != null) {
            flags = (byte)(flags | 4);
         }

         if (node instanceof RootCommandNode) {
            flags = (byte)(flags | 0);
         } else if (node instanceof LiteralCommandNode) {
            flags = (byte)(flags | 1);
         } else {
            if (!(node instanceof ArgumentCommandNode)) {
               throw new IllegalArgumentException("Unhandled node type " + String.valueOf(node));
            }

            flags = (byte)(flags | 2);
            if (((ArgumentCommandNode)node).getCustomSuggestions() != null) {
               flags = (byte)(flags | 16);
            }
         }

         buf.writeByte(flags);
         writeVarInt(node.getChildren().size(), buf);

         for(CommandNode<?> child : node.getChildren()) {
            writeVarInt((Integer)indexMap.get(child), buf);
         }

         if (node.getRedirect() != null) {
            writeVarInt((Integer)indexMap.get(node.getRedirect()), buf);
         }

         if (node instanceof LiteralCommandNode) {
            writeString(((LiteralCommandNode)node).getLiteral(), buf);
         } else if (node instanceof ArgumentCommandNode) {
            ArgumentCommandNode argumentNode = (ArgumentCommandNode)node;
            writeString(argumentNode.getName(), buf);
            Commands.ArgumentRegistry.write(argumentNode.getType(), buf, protocolVersion);
            if (argumentNode.getCustomSuggestions() != null) {
               writeString(Commands.SuggestionRegistry.getKey(argumentNode.getCustomSuggestions()), buf);
            }
         }
      }

      int rootIndex = (Integer)indexMap.get(this.root);
      Preconditions.checkState(rootIndex == 0, "How did root not land up at index 0?!?");
      writeVarInt(rootIndex, buf);
   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   private static byte binaryFlag(boolean first, boolean second) {
      byte ret = 0;
      if (first) {
         ret = (byte)(ret | 1);
      }

      if (second) {
         ret = (byte)(ret | 2);
      }

      return ret;
   }

   @Generated
   public RootCommandNode getRoot() {
      return this.root;
   }

   @Generated
   public void setRoot(RootCommandNode root) {
      this.root = root;
   }

   @Generated
   public String toString() {
      return "Commands(root=" + String.valueOf(this.getRoot()) + ")";
   }

   @Generated
   public Commands() {
   }

   @Generated
   public Commands(RootCommandNode root) {
      this.root = root;
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof Commands)) {
         return false;
      } else {
         Commands other = (Commands)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$root = this.getRoot();
            Object other$root = other.getRoot();
            if (this$root == null) {
               if (other$root != null) {
                  return false;
               }
            } else if (!this$root.equals(other$root)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof Commands;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $root = this.getRoot();
      result = result * 59 + ($root == null ? 43 : $root.hashCode());
      return result;
   }

   private static class NetworkNode {
      private final ArgumentBuilder argumentBuilder;
      private final byte flags;
      private final int redirectNode;
      private final int[] children;
      private CommandNode command;

      private boolean buildSelf(NetworkNode[] otherNodes) {
         if (this.command == null) {
            if (this.argumentBuilder == null) {
               this.command = new RootCommandNode();
            } else {
               if ((this.flags & 8) != 0) {
                  if (otherNodes[this.redirectNode].command == null) {
                     return false;
                  }

                  this.argumentBuilder.redirect(otherNodes[this.redirectNode].command);
               }

               if ((this.flags & 4) != 0) {
                  this.argumentBuilder.executes(new Command() {
                     public int run(CommandContext context) throws CommandSyntaxException {
                        return 0;
                     }
                  });
               }

               this.command = this.argumentBuilder.build();
            }
         }

         for(int childIndex : this.children) {
            if (otherNodes[childIndex].command == null) {
               return false;
            }
         }

         for(int childIndex : this.children) {
            CommandNode<?> child = otherNodes[childIndex].command;
            Preconditions.checkArgument(!(child instanceof RootCommandNode), "Cannot have RootCommandNode as child");
            this.command.addChild(child);
         }

         return true;
      }

      @Generated
      public NetworkNode(ArgumentBuilder argumentBuilder, byte flags, int redirectNode, int[] children) {
         this.argumentBuilder = argumentBuilder;
         this.flags = flags;
         this.redirectNode = redirectNode;
         this.children = children;
      }

      @Generated
      public ArgumentBuilder getArgumentBuilder() {
         return this.argumentBuilder;
      }

      @Generated
      public byte getFlags() {
         return this.flags;
      }

      @Generated
      public int getRedirectNode() {
         return this.redirectNode;
      }

      @Generated
      public int[] getChildren() {
         return this.children;
      }

      @Generated
      public CommandNode getCommand() {
         return this.command;
      }

      @Generated
      public void setCommand(CommandNode command) {
         this.command = command;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof NetworkNode)) {
            return false;
         } else {
            NetworkNode other = (NetworkNode)o;
            if (!other.canEqual(this)) {
               return false;
            } else if (this.getFlags() != other.getFlags()) {
               return false;
            } else if (this.getRedirectNode() != other.getRedirectNode()) {
               return false;
            } else {
               Object this$argumentBuilder = this.getArgumentBuilder();
               Object other$argumentBuilder = other.getArgumentBuilder();
               if (this$argumentBuilder == null) {
                  if (other$argumentBuilder != null) {
                     return false;
                  }
               } else if (!this$argumentBuilder.equals(other$argumentBuilder)) {
                  return false;
               }

               if (!Arrays.equals(this.getChildren(), other.getChildren())) {
                  return false;
               } else {
                  Object this$command = this.getCommand();
                  Object other$command = other.getCommand();
                  if (this$command == null) {
                     if (other$command != null) {
                        return false;
                     }
                  } else if (!this$command.equals(other$command)) {
                     return false;
                  }

                  return true;
               }
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof NetworkNode;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         result = result * 59 + this.getFlags();
         result = result * 59 + this.getRedirectNode();
         Object $argumentBuilder = this.getArgumentBuilder();
         result = result * 59 + ($argumentBuilder == null ? 43 : $argumentBuilder.hashCode());
         result = result * 59 + Arrays.hashCode(this.getChildren());
         Object $command = this.getCommand();
         result = result * 59 + ($command == null ? 43 : $command.hashCode());
         return result;
      }

      @Generated
      public String toString() {
         String var10000 = String.valueOf(this.getArgumentBuilder());
         return "Commands.NetworkNode(argumentBuilder=" + var10000 + ", flags=" + this.getFlags() + ", redirectNode=" + this.getRedirectNode() + ", children=" + Arrays.toString(this.getChildren()) + ", command=" + String.valueOf(this.getCommand()) + ")";
      }
   }

   private static class ArgumentRegistry {
      private static final Map<String, ArgumentSerializer> PROVIDERS = new HashMap();
      private static final ArgumentSerializer[] IDS_1_19;
      private static final ArgumentSerializer[] IDS_1_19_3;
      private static final ArgumentSerializer[] IDS_1_19_4;
      private static final ArgumentSerializer[] IDS_1_20_3;
      private static final ArgumentSerializer[] IDS_1_20_5;
      private static final ArgumentSerializer[] IDS_1_21_5;
      private static final ArgumentSerializer[] IDS_1_21_6;
      private static final ArgumentSerializer[] IDS_26_3;
      private static final Map<Class<?>, ProperArgumentSerializer<?>> PROPER_PROVIDERS = new HashMap();
      private static final ArgumentSerializer<Void> VOID = new ArgumentSerializer<Void>() {
         protected Void read(ByteBuf buf) {
            return null;
         }

         protected void write(ByteBuf buf, Void t) {
         }
      };
      private static final ArgumentSerializer<Boolean> BOOLEAN = new ArgumentSerializer<Boolean>() {
         protected Boolean read(ByteBuf buf) {
            return buf.readBoolean();
         }

         protected void write(ByteBuf buf, Boolean t) {
            buf.writeBoolean(t);
         }
      };
      private static final ArgumentSerializer<Byte> BYTE = new ArgumentSerializer<Byte>() {
         protected Byte read(ByteBuf buf) {
            return buf.readByte();
         }

         protected void write(ByteBuf buf, Byte t) {
            buf.writeByte(t);
         }
      };
      private static final ArgumentSerializer<FloatArgumentType> FLOAT_RANGE = new ArgumentSerializer<FloatArgumentType>() {
         protected FloatArgumentType read(ByteBuf buf) {
            byte flags = buf.readByte();
            float min = (flags & 1) != 0 ? buf.readFloat() : -Float.MAX_VALUE;
            float max = (flags & 2) != 0 ? buf.readFloat() : Float.MAX_VALUE;
            return FloatArgumentType.floatArg(min, max);
         }

         protected void write(ByteBuf buf, FloatArgumentType t) {
            boolean hasMin = t.getMinimum() != -Float.MAX_VALUE;
            boolean hasMax = t.getMaximum() != Float.MAX_VALUE;
            buf.writeByte(Commands.binaryFlag(hasMin, hasMax));
            if (hasMin) {
               buf.writeFloat(t.getMinimum());
            }

            if (hasMax) {
               buf.writeFloat(t.getMaximum());
            }

         }
      };
      private static final ArgumentSerializer<DoubleArgumentType> DOUBLE_RANGE = new ArgumentSerializer<DoubleArgumentType>() {
         protected DoubleArgumentType read(ByteBuf buf) {
            byte flags = buf.readByte();
            double min = (flags & 1) != 0 ? buf.readDouble() : -Double.MAX_VALUE;
            double max = (flags & 2) != 0 ? buf.readDouble() : Double.MAX_VALUE;
            return DoubleArgumentType.doubleArg(min, max);
         }

         protected void write(ByteBuf buf, DoubleArgumentType t) {
            boolean hasMin = t.getMinimum() != -Double.MAX_VALUE;
            boolean hasMax = t.getMaximum() != Double.MAX_VALUE;
            buf.writeByte(Commands.binaryFlag(hasMin, hasMax));
            if (hasMin) {
               buf.writeDouble(t.getMinimum());
            }

            if (hasMax) {
               buf.writeDouble(t.getMaximum());
            }

         }
      };
      private static final ArgumentSerializer<IntegerArgumentType> INTEGER_RANGE = new ArgumentSerializer<IntegerArgumentType>() {
         protected IntegerArgumentType read(ByteBuf buf) {
            byte flags = buf.readByte();
            int min = (flags & 1) != 0 ? buf.readInt() : Integer.MIN_VALUE;
            int max = (flags & 2) != 0 ? buf.readInt() : Integer.MAX_VALUE;
            return IntegerArgumentType.integer(min, max);
         }

         protected void write(ByteBuf buf, IntegerArgumentType t) {
            boolean hasMin = t.getMinimum() != Integer.MIN_VALUE;
            boolean hasMax = t.getMaximum() != Integer.MAX_VALUE;
            buf.writeByte(Commands.binaryFlag(hasMin, hasMax));
            if (hasMin) {
               buf.writeInt(t.getMinimum());
            }

            if (hasMax) {
               buf.writeInt(t.getMaximum());
            }

         }
      };
      private static final ArgumentSerializer<Integer> INTEGER = new ArgumentSerializer<Integer>() {
         protected Integer read(ByteBuf buf) {
            return buf.readInt();
         }

         protected void write(ByteBuf buf, Integer t) {
            buf.writeInt(t);
         }
      };
      private static final ArgumentSerializer<LongArgumentType> LONG_RANGE = new ArgumentSerializer<LongArgumentType>() {
         protected LongArgumentType read(ByteBuf buf) {
            byte flags = buf.readByte();
            long min = (flags & 1) != 0 ? buf.readLong() : Long.MIN_VALUE;
            long max = (flags & 2) != 0 ? buf.readLong() : Long.MAX_VALUE;
            return LongArgumentType.longArg(min, max);
         }

         protected void write(ByteBuf buf, LongArgumentType t) {
            boolean hasMin = t.getMinimum() != Long.MIN_VALUE;
            boolean hasMax = t.getMaximum() != Long.MAX_VALUE;
            buf.writeByte(Commands.binaryFlag(hasMin, hasMax));
            if (hasMin) {
               buf.writeLong(t.getMinimum());
            }

            if (hasMax) {
               buf.writeLong(t.getMaximum());
            }

         }
      };
      private static final ProperArgumentSerializer<StringArgumentType> STRING = new ProperArgumentSerializer<StringArgumentType>() {
         protected StringArgumentType read(ByteBuf buf) {
            int val = DefinedPacket.readVarInt(buf);
            switch (val) {
               case 0 -> {
                  return StringArgumentType.word();
               }
               case 1 -> {
                  return StringArgumentType.string();
               }
               case 2 -> {
                  return StringArgumentType.greedyString();
               }
               default -> throw new IllegalArgumentException("Unknown string type " + val);
            }
         }

         protected void write(ByteBuf buf, StringArgumentType t) {
            DefinedPacket.writeVarInt(t.getType().ordinal(), buf);
         }

         protected int getIntKey() {
            return 5;
         }

         protected String getKey() {
            return "brigadier:string";
         }
      };
      private static final ArgumentSerializer<String> RAW_STRING = new ArgumentSerializer<String>() {
         protected String read(ByteBuf buf) {
            return DefinedPacket.readString(buf);
         }

         protected void write(ByteBuf buf, String t) {
            DefinedPacket.writeString(t, buf);
         }
      };
      private static final ArgumentSerializer<String> FORGE_ENUM = new ArgumentSerializer<String>() {
         protected String read(ByteBuf buf) {
            return DefinedPacket.readString(buf);
         }

         protected void write(ByteBuf buf, String enumClass) {
            DefinedPacket.writeString(enumClass, buf);
         }
      };
      private static final int ARCLIGHT_WRAP_INDEX = -256;
      private static final ProperArgumentSerializer<WrappedArgumentType> ARCLIGHT_WRAP = new ProperArgumentSerializer<WrappedArgumentType>() {
         protected String getKey() {
            throw new IllegalStateException();
         }

         protected String getKey(WrappedArgumentType t) {
            return t.actualKey;
         }

         protected int getIntKey() {
            throw new UnsupportedOperationException("getIntKey");
         }

         protected int getIntKey(WrappedArgumentType t) {
            return t.actualIntKey;
         }

         protected WrappedArgumentType read(ByteBuf buf) {
            throw new UnsupportedOperationException("read");
         }

         protected WrappedArgumentType read(ByteBuf buf, int protocolVersion) {
            if (protocolVersion >= 759) {
               int actualKey = DefinedPacket.readVarInt(buf);
               byte[] bytes = DefinedPacket.readArray(buf);
               return new WrappedArgumentType((String)null, actualKey, bytes);
            } else {
               String actualKey = DefinedPacket.readString(buf);
               byte[] bytes = DefinedPacket.readArray(buf);
               return new WrappedArgumentType(actualKey, -1, bytes);
            }
         }

         protected void write(ByteBuf buf, WrappedArgumentType t) {
            buf.writeBytes(t.actualPayload);
         }
      };

      private static void register(String name, ArgumentSerializer serializer) {
         PROVIDERS.put(name, serializer);
      }

      private static ArgumentSerializer get(String name, ArgumentSerializer serializer) {
         return serializer;
      }

      private static ArgumentSerializer resolveNumericReader(int argumentTypeId, int protocolVersion) {
         if (argumentTypeId == -256) {
            return ARCLIGHT_WRAP;
         } else {
            ArgumentSerializer[] serializers;
            if (protocolVersion >= 777) {
               serializers = IDS_26_3;
            } else if (protocolVersion >= 771) {
               serializers = IDS_1_21_6;
            } else if (protocolVersion >= 770) {
               serializers = IDS_1_21_5;
            } else if (protocolVersion >= 766) {
               serializers = IDS_1_20_5;
            } else if (protocolVersion >= 765) {
               serializers = IDS_1_20_3;
            } else if (protocolVersion >= 762) {
               serializers = IDS_1_19_4;
            } else if (protocolVersion >= 761) {
               serializers = IDS_1_19_3;
            } else {
               serializers = IDS_1_19;
            }

            Preconditions.checkArgument(argumentTypeId >= 0 && argumentTypeId < serializers.length, "Invalid argument type " + argumentTypeId + " for protocol " + protocolVersion);
            return serializers[argumentTypeId];
         }
      }

      private static ArgumentType<?> read(ByteBuf buf, int protocolVersion) {
         Object key;
         ArgumentSerializer reader;
         if (protocolVersion >= 759) {
            int argumentTypeId = DefinedPacket.readVarInt(buf);
            key = argumentTypeId;
            reader = resolveNumericReader(argumentTypeId, protocolVersion);
         } else {
            key = DefinedPacket.readString(buf);
            reader = (ArgumentSerializer)PROVIDERS.get((String)key);
         }

         Preconditions.checkArgument(reader != null, "No provider for argument " + String.valueOf(key));
         Object val = reader.read(buf, protocolVersion);
         return (ArgumentType<?>)(val != null && PROPER_PROVIDERS.containsKey(val.getClass()) ? (ArgumentType)val : new DummyType(key, reader, val));
      }

      private static void write(ArgumentType<?> arg, ByteBuf buf, int protocolVersion) {
         ProperArgumentSerializer proper = (ProperArgumentSerializer)PROPER_PROVIDERS.get(arg.getClass());
         if (proper != null) {
            if (protocolVersion >= 759) {
               DefinedPacket.writeVarInt(proper.getIntKey(arg), buf);
            } else {
               DefinedPacket.writeString(proper.getKey(arg), buf);
            }

            proper.write(buf, arg);
         } else {
            Preconditions.checkArgument(arg instanceof DummyType, "Non dummy arg " + String.valueOf(arg.getClass()));
            DummyType dummy = (DummyType)arg;
            if (dummy.key instanceof Integer) {
               DefinedPacket.writeVarInt((Integer)dummy.key, buf);
            } else {
               DefinedPacket.writeString((String)dummy.key, buf);
            }

            dummy.serializer.write(buf, dummy.value);
         }

      }

      @Generated
      public ArgumentRegistry() {
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof ArgumentRegistry)) {
            return false;
         } else {
            ArgumentRegistry other = (ArgumentRegistry)o;
            return other.canEqual(this);
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof ArgumentRegistry;
      }

      @Generated
      public int hashCode() {
         int result = 1;
         return 1;
      }

      @Generated
      public String toString() {
         return "Commands.ArgumentRegistry()";
      }

      static {
         register("brigadier:bool", VOID);
         register("brigadier:float", FLOAT_RANGE);
         register("brigadier:double", DOUBLE_RANGE);
         register("brigadier:integer", INTEGER_RANGE);
         register("brigadier:long", LONG_RANGE);
         register("brigadier:string", STRING);
         PROPER_PROVIDERS.put(StringArgumentType.class, STRING);
         register("minecraft:entity", BYTE);
         register("minecraft:game_profile", VOID);
         register("minecraft:block_pos", VOID);
         register("minecraft:column_pos", VOID);
         register("minecraft:vec3", VOID);
         register("minecraft:vec2", VOID);
         register("minecraft:block_state", VOID);
         register("minecraft:block_predicate", VOID);
         register("minecraft:item_stack", VOID);
         register("minecraft:item_predicate", VOID);
         register("minecraft:color", VOID);
         register("minecraft:component", VOID);
         register("minecraft:message", VOID);
         register("minecraft:nbt_compound_tag", VOID);
         register("minecraft:nbt_tag", VOID);
         register("minecraft:nbt_path", VOID);
         register("minecraft:objective", VOID);
         register("minecraft:objective_criteria", VOID);
         register("minecraft:operation", VOID);
         register("minecraft:particle", VOID);
         register("minecraft:angle", VOID);
         register("minecraft:rotation", VOID);
         register("minecraft:scoreboard_slot", VOID);
         register("minecraft:score_holder", BYTE);
         register("minecraft:swizzle", VOID);
         register("minecraft:team", VOID);
         register("minecraft:item_slot", VOID);
         register("minecraft:resource_location", VOID);
         register("minecraft:mob_effect", VOID);
         register("minecraft:function", VOID);
         register("minecraft:entity_anchor", VOID);
         register("minecraft:int_range", VOID);
         register("minecraft:float_range", VOID);
         register("minecraft:item_enchantment", VOID);
         register("minecraft:entity_summon", VOID);
         register("minecraft:dimension", VOID);
         register("minecraft:time", VOID);
         register("minecraft:resource_or_tag", RAW_STRING);
         register("minecraft:resource", RAW_STRING);
         register("minecraft:uuid", VOID);
         register("minecraft:nbt", VOID);
         IDS_1_19 = new ArgumentSerializer[]{get("brigadier:bool", VOID), get("brigadier:float", FLOAT_RANGE), get("brigadier:double", DOUBLE_RANGE), get("brigadier:integer", INTEGER_RANGE), get("brigadier:long", LONG_RANGE), get("brigadier:string", STRING), get("minecraft:entity", BYTE), get("minecraft:game_profile", VOID), get("minecraft:block_pos", VOID), get("minecraft:column_pos", VOID), get("minecraft:vec3", VOID), get("minecraft:vec2", VOID), get("minecraft:block_state", VOID), get("minecraft:block_predicate", VOID), get("minecraft:item_stack", VOID), get("minecraft:item_predicate", VOID), get("minecraft:color", VOID), get("minecraft:component", VOID), get("minecraft:message", VOID), get("minecraft:nbt_compound_tag", VOID), get("minecraft:nbt_tag", VOID), get("minecraft:nbt_path", VOID), get("minecraft:objective", VOID), get("minecraft:objective_criteria", VOID), get("minecraft:operation", VOID), get("minecraft:particle", VOID), get("minecraft:angle", VOID), get("minecraft:rotation", VOID), get("minecraft:scoreboard_slot", VOID), get("minecraft:score_holder", BYTE), get("minecraft:swizzle", VOID), get("minecraft:team", VOID), get("minecraft:item_slot", VOID), get("minecraft:resource_location", VOID), get("minecraft:mob_effect", VOID), get("minecraft:function", VOID), get("minecraft:entity_anchor", VOID), get("minecraft:int_range", VOID), get("minecraft:float_range", VOID), get("minecraft:item_enchantment", VOID), get("minecraft:entity_summon", VOID), get("minecraft:dimension", VOID), get("minecraft:time", VOID), get("minecraft:resource_or_tag", RAW_STRING), get("minecraft:resource", RAW_STRING), get("minecraft:template_mirror", VOID), get("minecraft:template_rotation", VOID), get("minecraft:uuid", VOID)};
         IDS_1_19_3 = new ArgumentSerializer[]{get("brigadier:bool", VOID), get("brigadier:float", FLOAT_RANGE), get("brigadier:double", DOUBLE_RANGE), get("brigadier:integer", INTEGER_RANGE), get("brigadier:long", LONG_RANGE), get("brigadier:string", STRING), get("minecraft:entity", BYTE), get("minecraft:game_profile", VOID), get("minecraft:block_pos", VOID), get("minecraft:column_pos", VOID), get("minecraft:vec3", VOID), get("minecraft:vec2", VOID), get("minecraft:block_state", VOID), get("minecraft:block_predicate", VOID), get("minecraft:item_stack", VOID), get("minecraft:item_predicate", VOID), get("minecraft:color", VOID), get("minecraft:component", VOID), get("minecraft:message", VOID), get("minecraft:nbt_compound_tag", VOID), get("minecraft:nbt_tag", VOID), get("minecraft:nbt_path", VOID), get("minecraft:objective", VOID), get("minecraft:objective_criteria", VOID), get("minecraft:operation", VOID), get("minecraft:particle", VOID), get("minecraft:angle", VOID), get("minecraft:rotation", VOID), get("minecraft:scoreboard_slot", VOID), get("minecraft:score_holder", BYTE), get("minecraft:swizzle", VOID), get("minecraft:team", VOID), get("minecraft:item_slot", VOID), get("minecraft:resource_location", VOID), get("minecraft:function", VOID), get("minecraft:entity_anchor", VOID), get("minecraft:int_range", VOID), get("minecraft:float_range", VOID), get("minecraft:dimension", VOID), get("minecraft:gamemode", VOID), get("minecraft:time", VOID), get("minecraft:resource_or_tag", RAW_STRING), get("minecraft:resource_or_tag_key", RAW_STRING), get("minecraft:resource", RAW_STRING), get("minecraft:resource_key", RAW_STRING), get("minecraft:template_mirror", VOID), get("minecraft:template_rotation", VOID), get("minecraft:uuid", VOID)};
         IDS_1_19_4 = new ArgumentSerializer[]{get("brigadier:bool", VOID), get("brigadier:float", FLOAT_RANGE), get("brigadier:double", DOUBLE_RANGE), get("brigadier:integer", INTEGER_RANGE), get("brigadier:long", LONG_RANGE), get("brigadier:string", STRING), get("minecraft:entity", BYTE), get("minecraft:game_profile", VOID), get("minecraft:block_pos", VOID), get("minecraft:column_pos", VOID), get("minecraft:vec3", VOID), get("minecraft:vec2", VOID), get("minecraft:block_state", VOID), get("minecraft:block_predicate", VOID), get("minecraft:item_stack", VOID), get("minecraft:item_predicate", VOID), get("minecraft:color", VOID), get("minecraft:component", VOID), get("minecraft:message", VOID), get("minecraft:nbt_compound_tag", VOID), get("minecraft:nbt_tag", VOID), get("minecraft:nbt_path", VOID), get("minecraft:objective", VOID), get("minecraft:objective_criteria", VOID), get("minecraft:operation", VOID), get("minecraft:particle", VOID), get("minecraft:angle", VOID), get("minecraft:rotation", VOID), get("minecraft:scoreboard_slot", VOID), get("minecraft:score_holder", BYTE), get("minecraft:swizzle", VOID), get("minecraft:team", VOID), get("minecraft:item_slot", VOID), get("minecraft:resource_location", VOID), get("minecraft:function", VOID), get("minecraft:entity_anchor", VOID), get("minecraft:int_range", VOID), get("minecraft:float_range", VOID), get("minecraft:dimension", VOID), get("minecraft:gamemode", VOID), get("minecraft:time", INTEGER), get("minecraft:resource_or_tag", RAW_STRING), get("minecraft:resource_or_tag_key", RAW_STRING), get("minecraft:resource", RAW_STRING), get("minecraft:resource_key", RAW_STRING), get("minecraft:template_mirror", VOID), get("minecraft:template_rotation", VOID), get("minecraft:heightmap", VOID), get("minecraft:uuid", VOID)};
         IDS_1_20_3 = new ArgumentSerializer[]{get("brigadier:bool", VOID), get("brigadier:float", FLOAT_RANGE), get("brigadier:double", DOUBLE_RANGE), get("brigadier:integer", INTEGER_RANGE), get("brigadier:long", LONG_RANGE), get("brigadier:string", STRING), get("minecraft:entity", BYTE), get("minecraft:game_profile", VOID), get("minecraft:block_pos", VOID), get("minecraft:column_pos", VOID), get("minecraft:vec3", VOID), get("minecraft:vec2", VOID), get("minecraft:block_state", VOID), get("minecraft:block_predicate", VOID), get("minecraft:item_stack", VOID), get("minecraft:item_predicate", VOID), get("minecraft:color", VOID), get("minecraft:component", VOID), get("minecraft:style", VOID), get("minecraft:message", VOID), get("minecraft:nbt_compound_tag", VOID), get("minecraft:nbt_tag", VOID), get("minecraft:nbt_path", VOID), get("minecraft:objective", VOID), get("minecraft:objective_criteria", VOID), get("minecraft:operation", VOID), get("minecraft:particle", VOID), get("minecraft:angle", VOID), get("minecraft:rotation", VOID), get("minecraft:scoreboard_slot", VOID), get("minecraft:score_holder", BYTE), get("minecraft:swizzle", VOID), get("minecraft:team", VOID), get("minecraft:item_slot", VOID), get("minecraft:resource_location", VOID), get("minecraft:function", VOID), get("minecraft:entity_anchor", VOID), get("minecraft:int_range", VOID), get("minecraft:float_range", VOID), get("minecraft:dimension", VOID), get("minecraft:gamemode", VOID), get("minecraft:time", INTEGER), get("minecraft:resource_or_tag", RAW_STRING), get("minecraft:resource_or_tag_key", RAW_STRING), get("minecraft:resource", RAW_STRING), get("minecraft:resource_key", RAW_STRING), get("minecraft:template_mirror", VOID), get("minecraft:template_rotation", VOID), get("minecraft:heightmap", VOID), get("minecraft:uuid", VOID)};
         IDS_1_20_5 = new ArgumentSerializer[]{get("brigadier:bool", VOID), get("brigadier:float", FLOAT_RANGE), get("brigadier:double", DOUBLE_RANGE), get("brigadier:integer", INTEGER_RANGE), get("brigadier:long", LONG_RANGE), get("brigadier:string", STRING), get("minecraft:entity", BYTE), get("minecraft:game_profile", VOID), get("minecraft:block_pos", VOID), get("minecraft:column_pos", VOID), get("minecraft:vec3", VOID), get("minecraft:vec2", VOID), get("minecraft:block_state", VOID), get("minecraft:block_predicate", VOID), get("minecraft:item_stack", VOID), get("minecraft:item_predicate", VOID), get("minecraft:color", VOID), get("minecraft:component", VOID), get("minecraft:style", VOID), get("minecraft:message", VOID), get("minecraft:nbt_compound_tag", VOID), get("minecraft:nbt_tag", VOID), get("minecraft:nbt_path", VOID), get("minecraft:objective", VOID), get("minecraft:objective_criteria", VOID), get("minecraft:operation", VOID), get("minecraft:particle", VOID), get("minecraft:angle", VOID), get("minecraft:rotation", VOID), get("minecraft:scoreboard_slot", VOID), get("minecraft:score_holder", BYTE), get("minecraft:swizzle", VOID), get("minecraft:team", VOID), get("minecraft:item_slot", VOID), get("minecraft:item_slots", VOID), get("minecraft:resource_location", VOID), get("minecraft:function", VOID), get("minecraft:entity_anchor", VOID), get("minecraft:int_range", VOID), get("minecraft:float_range", VOID), get("minecraft:dimension", VOID), get("minecraft:gamemode", VOID), get("minecraft:time", INTEGER), get("minecraft:resource_or_tag", RAW_STRING), get("minecraft:resource_or_tag_key", RAW_STRING), get("minecraft:resource", RAW_STRING), get("minecraft:resource_key", RAW_STRING), get("minecraft:template_mirror", VOID), get("minecraft:template_rotation", VOID), get("minecraft:heightmap", VOID), get("minecraft:loot_table", VOID), get("minecraft:loot_predicate", VOID), get("minecraft:loot_modifier", VOID), get("minecraft:uuid", VOID)};
         IDS_1_21_5 = new ArgumentSerializer[]{get("brigadier:bool", VOID), get("brigadier:float", FLOAT_RANGE), get("brigadier:double", DOUBLE_RANGE), get("brigadier:integer", INTEGER_RANGE), get("brigadier:long", LONG_RANGE), get("brigadier:string", STRING), get("minecraft:entity", BYTE), get("minecraft:game_profile", VOID), get("minecraft:block_pos", VOID), get("minecraft:column_pos", VOID), get("minecraft:vec3", VOID), get("minecraft:vec2", VOID), get("minecraft:block_state", VOID), get("minecraft:block_predicate", VOID), get("minecraft:item_stack", VOID), get("minecraft:item_predicate", VOID), get("minecraft:color", VOID), get("minecraft:component", VOID), get("minecraft:style", VOID), get("minecraft:message", VOID), get("minecraft:nbt_compound_tag", VOID), get("minecraft:nbt_tag", VOID), get("minecraft:nbt_path", VOID), get("minecraft:objective", VOID), get("minecraft:objective_criteria", VOID), get("minecraft:operation", VOID), get("minecraft:particle", VOID), get("minecraft:angle", VOID), get("minecraft:rotation", VOID), get("minecraft:scoreboard_slot", VOID), get("minecraft:score_holder", BYTE), get("minecraft:swizzle", VOID), get("minecraft:team", VOID), get("minecraft:item_slot", VOID), get("minecraft:item_slots", VOID), get("minecraft:resource_location", VOID), get("minecraft:function", VOID), get("minecraft:entity_anchor", VOID), get("minecraft:int_range", VOID), get("minecraft:float_range", VOID), get("minecraft:dimension", VOID), get("minecraft:gamemode", VOID), get("minecraft:time", INTEGER), get("minecraft:resource_or_tag", RAW_STRING), get("minecraft:resource_or_tag_key", RAW_STRING), get("minecraft:resource", RAW_STRING), get("minecraft:resource_key", RAW_STRING), get("minecraft:resource_selector", RAW_STRING), get("minecraft:template_mirror", VOID), get("minecraft:template_rotation", VOID), get("minecraft:heightmap", VOID), get("minecraft:loot_table", VOID), get("minecraft:loot_predicate", VOID), get("minecraft:loot_modifier", VOID), get("minecraft:uuid", VOID)};
         IDS_1_21_6 = new ArgumentSerializer[]{get("brigadier:bool", VOID), get("brigadier:float", FLOAT_RANGE), get("brigadier:double", DOUBLE_RANGE), get("brigadier:integer", INTEGER_RANGE), get("brigadier:long", LONG_RANGE), get("brigadier:string", STRING), get("minecraft:entity", BYTE), get("minecraft:game_profile", VOID), get("minecraft:block_pos", VOID), get("minecraft:column_pos", VOID), get("minecraft:vec3", VOID), get("minecraft:vec2", VOID), get("minecraft:block_state", VOID), get("minecraft:block_predicate", VOID), get("minecraft:item_stack", VOID), get("minecraft:item_predicate", VOID), get("minecraft:color", VOID), get("minecraft:hex_color", VOID), get("minecraft:component", VOID), get("minecraft:style", VOID), get("minecraft:message", VOID), get("minecraft:nbt_compound_tag", VOID), get("minecraft:nbt_tag", VOID), get("minecraft:nbt_path", VOID), get("minecraft:objective", VOID), get("minecraft:objective_criteria", VOID), get("minecraft:operation", VOID), get("minecraft:particle", VOID), get("minecraft:angle", VOID), get("minecraft:rotation", VOID), get("minecraft:scoreboard_slot", VOID), get("minecraft:score_holder", BYTE), get("minecraft:swizzle", VOID), get("minecraft:team", VOID), get("minecraft:item_slot", VOID), get("minecraft:item_slots", VOID), get("minecraft:resource_location", VOID), get("minecraft:function", VOID), get("minecraft:entity_anchor", VOID), get("minecraft:int_range", VOID), get("minecraft:float_range", VOID), get("minecraft:dimension", VOID), get("minecraft:gamemode", VOID), get("minecraft:time", INTEGER), get("minecraft:resource_or_tag", RAW_STRING), get("minecraft:resource_or_tag_key", RAW_STRING), get("minecraft:resource", RAW_STRING), get("minecraft:resource_key", RAW_STRING), get("minecraft:resource_selector", RAW_STRING), get("minecraft:template_mirror", VOID), get("minecraft:template_rotation", VOID), get("minecraft:heightmap", VOID), get("minecraft:loot_table", VOID), get("minecraft:loot_predicate", VOID), get("minecraft:loot_modifier", VOID), get("minecraft:dialog", VOID), get("minecraft:uuid", VOID)};
         IDS_26_3 = new ArgumentSerializer[]{get("brigadier:bool", VOID), get("brigadier:float", FLOAT_RANGE), get("brigadier:double", DOUBLE_RANGE), get("brigadier:integer", INTEGER_RANGE), get("brigadier:long", LONG_RANGE), get("brigadier:string", STRING), get("minecraft:entity", BYTE), get("minecraft:game_profile", VOID), get("minecraft:block_pos", VOID), get("minecraft:column_pos", VOID), get("minecraft:vec3", VOID), get("minecraft:vec2", VOID), get("minecraft:block_state", VOID), get("minecraft:block_predicate", VOID), get("minecraft:item_stack", VOID), get("minecraft:item_predicate", VOID), get("minecraft:color", VOID), get("minecraft:hex_color", VOID), get("minecraft:component", VOID), get("minecraft:style", VOID), get("minecraft:message", VOID), get("minecraft:nbt_compound_tag", VOID), get("minecraft:nbt_tag", VOID), get("minecraft:nbt_path", VOID), get("minecraft:objective", VOID), get("minecraft:objective_criteria", VOID), get("minecraft:operation", VOID), get("minecraft:particle", VOID), get("minecraft:angle", VOID), get("minecraft:rotation", VOID), get("minecraft:scoreboard_slot", VOID), get("minecraft:score_holder", BYTE), get("minecraft:swizzle", VOID), get("minecraft:team", VOID), get("minecraft:item_slot", VOID), get("minecraft:item_slots", VOID), get("minecraft:resource_location", VOID), get("minecraft:function", VOID), get("minecraft:entity_anchor", VOID), get("minecraft:int_range", VOID), get("minecraft:float_range", VOID), get("minecraft:dimension", VOID), get("minecraft:gamemode", VOID), get("minecraft:time", INTEGER), get("minecraft:resource_or_tag", RAW_STRING), get("minecraft:resource_or_tag_key", RAW_STRING), get("minecraft:resource", RAW_STRING), get("minecraft:resource_key", RAW_STRING), get("minecraft:resource_selector", RAW_STRING), get("minecraft:template_mirror", VOID), get("minecraft:template_rotation", VOID), get("minecraft:heightmap", VOID), get("minecraft:loot_table", VOID), get("minecraft:loot_predicate", VOID), get("minecraft:loot_modifier", VOID), get("minecraft:context_float_provider", VOID), get("minecraft:context_int_provider", VOID), get("minecraft:slot_source", VOID), get("minecraft:dialog", VOID), get("minecraft:feature", VOID), get("minecraft:swing_animation", VOID), get("minecraft:uuid", VOID)};
         PROVIDERS.put("forge:enum", FORGE_ENUM);
         PROVIDERS.put("forge:modid", VOID);
         PROVIDERS.put("minecraft:", VOID);
         PROVIDERS.put("arclight:wrapped", ARCLIGHT_WRAP);
         PROPER_PROVIDERS.put(WrappedArgumentType.class, ARCLIGHT_WRAP);
      }

      private static class DummyType<T> implements ArgumentType<T> {
         private final Object key;
         private final ArgumentSerializer<T> serializer;
         private final T value;

         public T parse(StringReader reader) throws CommandSyntaxException {
            throw new UnsupportedOperationException("Not supported.");
         }

         @Generated
         public DummyType(Object key, ArgumentSerializer<T> serializer, T value) {
            this.key = key;
            this.serializer = serializer;
            this.value = value;
         }

         @Generated
         public Object getKey() {
            return this.key;
         }

         @Generated
         public ArgumentSerializer<T> getSerializer() {
            return this.serializer;
         }

         @Generated
         public T getValue() {
            return this.value;
         }

         @Generated
         public boolean equals(Object o) {
            if (o == this) {
               return true;
            } else if (!(o instanceof DummyType)) {
               return false;
            } else {
               DummyType<?> other = (DummyType)o;
               if (!other.canEqual(this)) {
                  return false;
               } else {
                  Object this$key = this.getKey();
                  Object other$key = other.getKey();
                  if (this$key == null) {
                     if (other$key != null) {
                        return false;
                     }
                  } else if (!this$key.equals(other$key)) {
                     return false;
                  }

                  Object this$serializer = this.getSerializer();
                  Object other$serializer = other.getSerializer();
                  if (this$serializer == null) {
                     if (other$serializer != null) {
                        return false;
                     }
                  } else if (!this$serializer.equals(other$serializer)) {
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

                  return true;
               }
            }
         }

         @Generated
         protected boolean canEqual(Object other) {
            return other instanceof DummyType;
         }

         @Generated
         public int hashCode() {
            int PRIME = 59;
            int result = 1;
            Object $key = this.getKey();
            result = result * 59 + ($key == null ? 43 : $key.hashCode());
            Object $serializer = this.getSerializer();
            result = result * 59 + ($serializer == null ? 43 : $serializer.hashCode());
            Object $value = this.getValue();
            result = result * 59 + ($value == null ? 43 : $value.hashCode());
            return result;
         }

         @Generated
         public String toString() {
            String var10000 = String.valueOf(this.getKey());
            return "Commands.ArgumentRegistry.DummyType(key=" + var10000 + ", serializer=" + String.valueOf(this.getSerializer()) + ", value=" + String.valueOf(this.getValue()) + ")";
         }
      }

      private abstract static class ArgumentSerializer<T> {
         protected abstract T read(ByteBuf var1);

         protected T read(ByteBuf buf, int protocolVersion) {
            return (T)this.read(buf);
         }

         protected abstract void write(ByteBuf var1, T var2);
      }

      private abstract static class ProperArgumentSerializer<T> extends ArgumentSerializer<T> {
         protected abstract int getIntKey();

         protected abstract String getKey();

         protected String getKey(T t) {
            return this.getKey();
         }

         protected int getIntKey(T t) {
            return this.getIntKey();
         }
      }
   }

   public static class SuggestionRegistry {
      public static final SuggestionProvider ASK_SERVER = new DummyProvider("minecraft:ask_server");
      private static final Map<String, SuggestionProvider<DummyProvider>> PROVIDERS = new HashMap();

      private static void registerDummy(String name) {
         PROVIDERS.put(name, new DummyProvider(name));
      }

      private static SuggestionProvider<DummyProvider> getProvider(String key) {
         SuggestionProvider<DummyProvider> provider = (SuggestionProvider)PROVIDERS.computeIfAbsent(key, DummyProvider::new);
         Preconditions.checkArgument(provider != null, "Unknown completion provider " + key);
         return provider;
      }

      private static String getKey(SuggestionProvider<DummyProvider> provider) {
         Preconditions.checkArgument(provider instanceof DummyProvider, "Non dummy provider " + String.valueOf(provider));
         return ((DummyProvider)provider).key;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof SuggestionRegistry)) {
            return false;
         } else {
            SuggestionRegistry other = (SuggestionRegistry)o;
            return other.canEqual(this);
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof SuggestionRegistry;
      }

      @Generated
      public int hashCode() {
         int result = 1;
         return 1;
      }

      @Generated
      public String toString() {
         return "Commands.SuggestionRegistry()";
      }

      static {
         PROVIDERS.put("minecraft:ask_server", ASK_SERVER);
         registerDummy("minecraft:all_recipes");
         registerDummy("minecraft:available_sounds");
         registerDummy("minecraft:available_biomes");
         registerDummy("minecraft:summonable_entities");
         registerDummy("minecraft:post_effects");
      }

      private static final class DummyProvider implements SuggestionProvider<DummyProvider> {
         private final String key;

         public CompletableFuture<Suggestions> getSuggestions(CommandContext<DummyProvider> context, SuggestionsBuilder builder) throws CommandSyntaxException {
            return builder.buildFuture();
         }

         @Generated
         public DummyProvider(String key) {
            this.key = key;
         }

         @Generated
         public String getKey() {
            return this.key;
         }

         @Generated
         public boolean equals(Object o) {
            if (o == this) {
               return true;
            } else if (!(o instanceof DummyProvider)) {
               return false;
            } else {
               DummyProvider other = (DummyProvider)o;
               Object this$key = this.getKey();
               Object other$key = other.getKey();
               if (this$key == null) {
                  if (other$key != null) {
                     return false;
                  }
               } else if (!this$key.equals(other$key)) {
                  return false;
               }

               return true;
            }
         }

         @Generated
         public int hashCode() {
            int PRIME = 59;
            int result = 1;
            Object $key = this.getKey();
            result = result * 59 + ($key == null ? 43 : $key.hashCode());
            return result;
         }

         @Generated
         public String toString() {
            return "Commands.SuggestionRegistry.DummyProvider(key=" + this.getKey() + ")";
         }
      }
   }
}
