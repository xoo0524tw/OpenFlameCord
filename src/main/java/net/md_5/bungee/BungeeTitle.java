package net.md_5.bungee;

import lombok.Generated;
import net.md_5.bungee.api.Title;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.protocol.ProtocolConstants;
import net.md_5.bungee.protocol.packet.ClearTitles;
import net.md_5.bungee.protocol.packet.Subtitle;
import net.md_5.bungee.protocol.packet.TitleTimes;

public class BungeeTitle implements Title {
   private TitlePacketHolder<net.md_5.bungee.protocol.packet.Title> title;
   private TitlePacketHolder<Subtitle> subtitle;
   private TitlePacketHolder<TitleTimes> times;
   private TitlePacketHolder<ClearTitles> clear;
   private TitlePacketHolder<ClearTitles> reset;

   private static TitlePacketHolder<TitleTimes> createAnimationPacket() {
      TitlePacketHolder<TitleTimes> title = new TitlePacketHolder<TitleTimes>(new net.md_5.bungee.protocol.packet.Title(net.md_5.bungee.protocol.packet.Title.Action.TIMES), new TitleTimes());
      title.oldPacket.setFadeIn(20);
      title.oldPacket.setStay(60);
      title.oldPacket.setFadeOut(20);
      ((TitleTimes)title.newPacket).setFadeIn(20);
      ((TitleTimes)title.newPacket).setStay(60);
      ((TitleTimes)title.newPacket).setFadeOut(20);
      return title;
   }

   public Title title(BaseComponent text) {
      if (this.title == null) {
         net.md_5.bungee.protocol.packet.Title packet = new net.md_5.bungee.protocol.packet.Title(net.md_5.bungee.protocol.packet.Title.Action.TITLE);
         this.title = new TitlePacketHolder<net.md_5.bungee.protocol.packet.Title>(packet, packet);
      }

      this.title.oldPacket.setText(text);
      return this;
   }

   public Title title(BaseComponent... text) {
      return this.title(TextComponent.fromArray(text));
   }

   public Title subTitle(BaseComponent text) {
      if (this.subtitle == null) {
         this.subtitle = new TitlePacketHolder<Subtitle>(new net.md_5.bungee.protocol.packet.Title(net.md_5.bungee.protocol.packet.Title.Action.SUBTITLE), new Subtitle());
      }

      this.subtitle.oldPacket.setText(text);
      ((Subtitle)this.subtitle.newPacket).setText(text);
      return this;
   }

   public Title subTitle(BaseComponent... text) {
      return this.subTitle(TextComponent.fromArray(text));
   }

   public Title fadeIn(int ticks) {
      if (this.times == null) {
         this.times = createAnimationPacket();
      }

      this.times.oldPacket.setFadeIn(ticks);
      ((TitleTimes)this.times.newPacket).setFadeIn(ticks);
      return this;
   }

   public Title stay(int ticks) {
      if (this.times == null) {
         this.times = createAnimationPacket();
      }

      this.times.oldPacket.setStay(ticks);
      ((TitleTimes)this.times.newPacket).setStay(ticks);
      return this;
   }

   public Title fadeOut(int ticks) {
      if (this.times == null) {
         this.times = createAnimationPacket();
      }

      this.times.oldPacket.setFadeOut(ticks);
      ((TitleTimes)this.times.newPacket).setFadeOut(ticks);
      return this;
   }

   public Title clear() {
      if (this.clear == null) {
         this.clear = new TitlePacketHolder<ClearTitles>(new net.md_5.bungee.protocol.packet.Title(net.md_5.bungee.protocol.packet.Title.Action.CLEAR), new ClearTitles());
      }

      this.title = null;
      return this;
   }

   public Title reset() {
      if (this.reset == null) {
         this.reset = new TitlePacketHolder<ClearTitles>(new net.md_5.bungee.protocol.packet.Title(net.md_5.bungee.protocol.packet.Title.Action.RESET), new ClearTitles(true));
      }

      this.title = null;
      this.subtitle = null;
      this.times = null;
      return this;
   }

   private static void sendPacket(ProxiedPlayer player, TitlePacketHolder packet) {
      if (packet != null) {
         if (player.getPendingConnection().getVersion() >= 755) {
            player.unsafe().sendPacketQueued(packet.newPacket);
         } else {
            player.unsafe().sendPacket(packet.oldPacket);
         }
      }

   }

   public Title send(ProxiedPlayer player) {
      if (ProtocolConstants.isBeforeOrEq(player.getPendingConnection().getVersion(), 5)) {
         return this;
      } else {
         sendPacket(player, this.clear);
         sendPacket(player, this.reset);
         sendPacket(player, this.times);
         sendPacket(player, this.subtitle);
         sendPacket(player, this.title);
         return this;
      }
   }

   private static class TitlePacketHolder<T extends DefinedPacket> {
      private final net.md_5.bungee.protocol.packet.Title oldPacket;
      private final T newPacket;

      @Generated
      public TitlePacketHolder(net.md_5.bungee.protocol.packet.Title oldPacket, T newPacket) {
         this.oldPacket = oldPacket;
         this.newPacket = newPacket;
      }

      @Generated
      public net.md_5.bungee.protocol.packet.Title getOldPacket() {
         return this.oldPacket;
      }

      @Generated
      public T getNewPacket() {
         return this.newPacket;
      }

      @Generated
      public boolean equals(Object o) {
         if (o == this) {
            return true;
         } else if (!(o instanceof TitlePacketHolder)) {
            return false;
         } else {
            TitlePacketHolder<?> other = (TitlePacketHolder)o;
            if (!other.canEqual(this)) {
               return false;
            } else {
               Object this$oldPacket = this.getOldPacket();
               Object other$oldPacket = other.getOldPacket();
               if (this$oldPacket == null) {
                  if (other$oldPacket != null) {
                     return false;
                  }
               } else if (!this$oldPacket.equals(other$oldPacket)) {
                  return false;
               }

               Object this$newPacket = this.getNewPacket();
               Object other$newPacket = other.getNewPacket();
               if (this$newPacket == null) {
                  if (other$newPacket != null) {
                     return false;
                  }
               } else if (!this$newPacket.equals(other$newPacket)) {
                  return false;
               }

               return true;
            }
         }
      }

      @Generated
      protected boolean canEqual(Object other) {
         return other instanceof TitlePacketHolder;
      }

      @Generated
      public int hashCode() {
         int PRIME = 59;
         int result = 1;
         Object $oldPacket = this.getOldPacket();
         result = result * 59 + ($oldPacket == null ? 43 : $oldPacket.hashCode());
         Object $newPacket = this.getNewPacket();
         result = result * 59 + ($newPacket == null ? 43 : $newPacket.hashCode());
         return result;
      }

      @Generated
      public String toString() {
         String var10000 = String.valueOf(this.getOldPacket());
         return "BungeeTitle.TitlePacketHolder(oldPacket=" + var10000 + ", newPacket=" + String.valueOf(this.getNewPacket()) + ")";
      }
   }
}
