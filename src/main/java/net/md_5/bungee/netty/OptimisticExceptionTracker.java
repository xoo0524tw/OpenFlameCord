package net.md_5.bungee.netty;

import java.util.HashMap;
import java.util.Map;
import java.util.function.LongSupplier;

final class OptimisticExceptionTracker {
   static final String DEFAULT_KEY = "default";
   static final String CLIENT_CHAT_ACKNOWLEDGEMENT_KEY = "client-chat-acknowledgement";
   private final Map<String, WindowState> states;
   private final LongSupplier timeSupplier;

   OptimisticExceptionTracker() {
      this(System::currentTimeMillis);
   }

   OptimisticExceptionTracker(LongSupplier timeSupplier) {
      this.states = new HashMap();
      this.timeSupplier = timeSupplier;
   }

   boolean allow(String key, int threshold, long period) {
      if (threshold > 0 && period > 0L) {
         long now = this.timeSupplier.getAsLong();
         WindowState state = (WindowState)this.states.computeIfAbsent(key, (ignored) -> new WindowState());
         if (now < state.windowStart || now - state.windowStart >= period) {
            state.windowStart = now;
            state.count = 0;
         }

         ++state.count;
         return state.count <= threshold;
      } else {
         return false;
      }
   }

   private static final class WindowState {
      private long windowStart;
      private int count;
   }
}
