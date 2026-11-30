package net.md_5.bungee.event;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import lombok.Generated;

public class EventHandlerMethod {
   private final Object listener;
   private final Method method;

   public void invoke(Object event) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
      this.method.invoke(this.listener, event);
   }

   @Generated
   public EventHandlerMethod(Object listener, Method method) {
      this.listener = listener;
      this.method = method;
   }

   @Generated
   public Object getListener() {
      return this.listener;
   }

   @Generated
   public Method getMethod() {
      return this.method;
   }
}
