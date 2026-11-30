package io.github.waterfallmc.waterfall.event;

import java.util.Map;
import lombok.Generated;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.event.TargetedEvent;
import net.md_5.bungee.api.plugin.Command;

public class ProxyDefineCommandsEvent extends TargetedEvent {
   private final Map<String, Command> commands;

   public ProxyDefineCommandsEvent(Connection sender, Connection receiver, Map<String, Command> commands) {
      super(sender, receiver);
      this.commands = commands;
   }

   @Generated
   public Map<String, Command> getCommands() {
      return this.commands;
   }

   @Generated
   public String toString() {
      String var10000 = super.toString();
      return "ProxyDefineCommandsEvent(super=" + var10000 + ", commands=" + String.valueOf(this.getCommands()) + ")";
   }

   @Generated
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ProxyDefineCommandsEvent)) {
         return false;
      } else {
         ProxyDefineCommandsEvent other = (ProxyDefineCommandsEvent)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (!super.equals(o)) {
            return false;
         } else {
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
      return other instanceof ProxyDefineCommandsEvent;
   }

   @Generated
   public int hashCode() {
      int PRIME = 59;
      int result = super.hashCode();
      Object $commands = this.getCommands();
      result = result * 59 + ($commands == null ? 43 : $commands.hashCode());
      return result;
   }
}
