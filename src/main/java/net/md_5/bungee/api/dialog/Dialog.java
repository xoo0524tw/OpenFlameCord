package net.md_5.bungee.api.dialog;

import org.jetbrains.annotations.ApiStatus.Internal;

public interface Dialog {
   DialogBase getBase();

   @Internal
   void setBase(DialogBase var1);
}
