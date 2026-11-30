package net.md_5.bungee.event;

import com.google.common.collect.ImmutableSet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

public class EventBus {
   private final Map<Class<?>, Map<Byte, Map<Object, Method[]>>> byListenerAndPriority;
   private final Map<Class<?>, EventHandlerMethod[]> byEventBaked;
   private final Lock lock;
   private final Logger logger;

   public EventBus() {
      this((Logger)null);
   }

   public EventBus(Logger logger) {
      this.byListenerAndPriority = new HashMap();
      this.byEventBaked = new ConcurrentHashMap();
      this.lock = new ReentrantLock();
      this.logger = logger == null ? Logger.getLogger("global") : logger;
   }

   public <T> void post(T event, EventExceptionHandler<T> exceptionHandler) {
      EventHandlerMethod[] handlers = (EventHandlerMethod[])this.byEventBaked.get(event.getClass());
      if (handlers != null) {
         for(EventHandlerMethod method : handlers) {
            long start = System.nanoTime();

            try {
               method.invoke(event);
            } catch (IllegalAccessException ex) {
               throw new Error("Method became inaccessible: " + String.valueOf(event), ex);
            } catch (IllegalArgumentException ex) {
               throw new Error("Method rejected target/argument: " + String.valueOf(event), ex);
            } catch (InvocationTargetException ex) {
               String msg = MessageFormat.format("Error dispatching event {0} to listener {1}", event, method.getListener());
               this.logger.log(Level.WARNING, msg, ex.getCause());
               if (exceptionHandler != null) {
                  exceptionHandler.handleEventException(msg, event, method, ex);
               }
            }

            long elapsed = System.nanoTime() - start;
            if (elapsed > 50000000L) {
               this.logger.log(Level.WARNING, "Plugin listener {0} took {1}ms to process event {2}!", new Object[]{method.getListener().getClass().getName(), elapsed / 1000000L, event});
            }
         }
      }

   }

   private Map<Class<?>, Map<Byte, Set<Method>>> findHandlers(Object listener) {
      Map<Class<?>, Map<Byte, Set<Method>>> handler = new HashMap();

      for(Method m : ImmutableSet.<Method>builder().add(listener.getClass().getMethods()).add(listener.getClass().getDeclaredMethods()).build()) {
         EventHandler annotation = (EventHandler)m.getAnnotation(EventHandler.class);
         if (annotation != null) {
            Class<?>[] params = m.getParameterTypes();
            if (params.length != 1) {
               this.logger.log(Level.INFO, "Method {0} in class {1} annotated with {2} does not have single argument", new Object[]{m, listener.getClass(), annotation});
            } else {
               Map<Byte, Set<Method>> prioritiesMap = (Map)handler.computeIfAbsent(params[0], (k) -> new HashMap());
               Set<Method> priority = (Set)prioritiesMap.computeIfAbsent(annotation.priority(), (k) -> new HashSet());
               priority.add(m);
            }
         }
      }

      return handler;
   }

   public void register(Object listener) {
      Map<Class<?>, Map<Byte, Set<Method>>> handler = this.findHandlers(listener);
      this.lock.lock();

      try {
         for(Map.Entry<Class<?>, Map<Byte, Set<Method>>> e : handler.entrySet()) {
            Map<Byte, Map<Object, Method[]>> prioritiesMap = (Map)this.byListenerAndPriority.computeIfAbsent((Class)e.getKey(), (k) -> new HashMap());

            for(Map.Entry<Byte, Set<Method>> entry : e.getValue().entrySet()) {
               Map<Object, Method[]> currentPriorityMap = (Map)prioritiesMap.computeIfAbsent((Byte)entry.getKey(), (k) -> new HashMap());
               currentPriorityMap.put(listener, (Method[])((Set)entry.getValue()).toArray(new Method[0]));
            }

            this.bakeHandlers((Class)e.getKey());
         }
      } finally {
         this.lock.unlock();
      }

   }

   public void unregister(Object listener) {
      Map<Class<?>, Map<Byte, Set<Method>>> handler = this.findHandlers(listener);
      this.lock.lock();

      try {
         for(Map.Entry<Class<?>, Map<Byte, Set<Method>>> e : handler.entrySet()) {
            Map<Byte, Map<Object, Method[]>> prioritiesMap = (Map)this.byListenerAndPriority.get(e.getKey());
            if (prioritiesMap != null) {
               for(Byte priority : e.getValue().keySet()) {
                  Map<Object, Method[]> currentPriority = (Map)prioritiesMap.get(priority);
                  if (currentPriority != null) {
                     currentPriority.remove(listener);
                     if (currentPriority.isEmpty()) {
                        prioritiesMap.remove(priority);
                     }
                  }
               }

               if (prioritiesMap.isEmpty()) {
                  this.byListenerAndPriority.remove(e.getKey());
               }
            }

            this.bakeHandlers((Class)e.getKey());
         }
      } finally {
         this.lock.unlock();
      }

   }

   private void bakeHandlers(Class<?> eventClass) {
      Map<Byte, Map<Object, Method[]>> handlersByPriority = (Map)this.byListenerAndPriority.get(eventClass);
      if (handlersByPriority != null) {
         List<EventHandlerMethod> handlersList = new ArrayList(handlersByPriority.size() * 2);
         byte value = -128;

         do {
            Map<Object, Method[]> handlersByListener = (Map)handlersByPriority.get(value);
            if (handlersByListener != null) {
               for(Map.Entry<Object, Method[]> listenerHandlers : handlersByListener.entrySet()) {
                  for(Method method : (Method[])listenerHandlers.getValue()) {
                     EventHandlerMethod ehm = new EventHandlerMethod(listenerHandlers.getKey(), method);
                     handlersList.add(ehm);
                  }
               }
            }
         } while(value++ < 127);

         this.byEventBaked.put(eventClass, (EventHandlerMethod[])handlersList.toArray(new EventHandlerMethod[0]));
      } else {
         this.byEventBaked.remove(eventClass);
      }

   }
}
