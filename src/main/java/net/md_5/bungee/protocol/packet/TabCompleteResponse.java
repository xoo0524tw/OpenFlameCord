package net.md_5.bungee.protocol.packet;

import com.mojang.brigadier.Message;
import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.Suggestions;
import io.netty.buffer.ByteBuf;
import java.util.LinkedList;
import java.util.List;
import lombok.Generated;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.protocol.AbstractPacketHandler;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;

public class TabCompleteResponse extends DefinedPacket {
   private int transactionId;
   private Suggestions suggestions;
   private List<String> commands;

   public TabCompleteResponse(int transactionId, Suggestions suggestions) {
      this.transactionId = transactionId;
      this.suggestions = suggestions;
   }

   public TabCompleteResponse(List<String> commands) {
      this.commands = commands;
   }

   public void read(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion >= 393) {
         this.transactionId = readVarInt(buf);
         int start = readVarInt(buf);
         int length = readVarInt(buf);
         StringRange range = StringRange.between(start, start + length);
         int cnt = readVarInt(buf);
         List<Suggestion> matches = new LinkedList();

         for(int i = 0; i < cnt; ++i) {
            String match = readString(buf);
            BaseComponent tooltip = buf.readBoolean() ? readBaseComponent(buf, protocolVersion) : null;
            matches.add(new Suggestion(range, match, tooltip != null ? new ComponentMessage(tooltip) : null));
         }

         this.suggestions = new Suggestions(range, matches);
      } else {
         this.commands = readStringArray(buf);
      }

   }

   public void write(ByteBuf buf, ProtocolConstants.Direction direction, int protocolVersion) {
      if (protocolVersion >= 393) {
         writeVarInt(this.transactionId, buf);
         writeVarInt(this.suggestions.getRange().getStart(), buf);
         writeVarInt(this.suggestions.getRange().getLength(), buf);
         writeVarInt(this.suggestions.getList().size(), buf);

         for(Suggestion suggestion : this.suggestions.getList()) {
            writeString(suggestion.getText(), buf);
            buf.writeBoolean(suggestion.getTooltip() != null);
            if (suggestion.getTooltip() != null) {
               writeBaseComponent(((ComponentMessage)suggestion.getTooltip()).getComponent(), buf, protocolVersion);
            }
         }
      } else {
         writeStringArray(this.commands, buf);
      }

   }

   public void handle(AbstractPacketHandler handler) throws Exception {
      handler.handle(this);
   }

   @Generated
   public int getTransactionId() {
      return this.transactionId;
   }

   @Generated
   public Suggestions getSuggestions() {
      return this.suggestions;
   }

   @Generated
   public List<String> getCommands() {
      return this.commands;
   }

   @Generated
   public void setTransactionId(int transactionId) {
      this.transactionId = transactionId;
   }

   @Generated
   public void setSuggestions(Suggestions suggestions) {
      this.suggestions = suggestions;
   }

   @Generated
   public void setCommands(List<String> commands) {
      this.commands = commands;
   }

   @Generated
   public String toString() {
      int var10000 = this.getTransactionId();
      return "TabCompleteResponse(transactionId=" + var10000 + ", suggestions=" + String.valueOf(this.getSuggestions()) + ", commands=" + String.valueOf(this.getCommands()) + ")";
   }

   @Generated
   public TabCompleteResponse() {
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof TabCompleteResponse)) {
         return false;
      } else {
         TabCompleteResponse other = (TabCompleteResponse)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getTransactionId() != other.getTransactionId()) {
            return false;
         } else {
            Object this$suggestions = this.getSuggestions();
            Object other$suggestions = other.getSuggestions();
            if (this$suggestions == null) {
               if (other$suggestions != null) {
                  return false;
               }
            } else if (!this$suggestions.equals(other$suggestions)) {
               return false;
            }

            Object this$commands = this.getCommands();
            Object other$commands = other.getCommands();
            if (this$commands == null) {
               if (other$commands != null) {
                  return false;
               }
            } else if (!this$commands.equals(other$commands)) {
               return false;
            }

            return true;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object other) {
      return other instanceof TabCompleteResponse;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getTransactionId();
      Object $suggestions = this.getSuggestions();
      result = result * 59 + ($suggestions == null ? 43 : $suggestions.hashCode());
      Object $commands = this.getCommands();
      result = result * 59 + ($commands == null ? 43 : $commands.hashCode());
      return result;
   }

   private static class ComponentMessage implements Message {
      private final BaseComponent component;

      public String getString() {
         return this.component.toPlainText();
      }

      @Generated
      public ComponentMessage(BaseComponent component) {
         this.component = component;
      }

      @Generated
      public BaseComponent getComponent() {
         return this.component;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof ComponentMessage)) {
            return false;
         } else {
            ComponentMessage other = (ComponentMessage)o;
            if (!other.canEqual(this)) {
               return false;
            } else {
               Object this$component = this.getComponent();
               Object other$component = other.getComponent();
               if (this$component == null) {
                  if (other$component != null) {
                     return false;
                  }
               } else if (!this$component.equals(other$component)) {
                  return false;
               }

               return true;
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof ComponentMessage;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         Object $component = this.getComponent();
         result = result * 59 + ($component == null ? 43 : $component.hashCode());
         return result;
      }

      @Generated
      public String toString() {
         return "TabCompleteResponse.ComponentMessage(component=" + String.valueOf(this.getComponent()) + ")";
      }
   }
}
