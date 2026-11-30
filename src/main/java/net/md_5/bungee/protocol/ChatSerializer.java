package net.md_5.bungee.protocol;

import net.md_5.bungee.chat.ChatVersion;
import net.md_5.bungee.chat.VersionedComponentSerializer;

public class ChatSerializer {
   public static VersionedComponentSerializer forVersion(int protocolVersion) {
      return protocolVersion >= 770 ? VersionedComponentSerializer.forVersion(ChatVersion.V1_21_5) : VersionedComponentSerializer.forVersion(ChatVersion.V1_16);
   }
}
