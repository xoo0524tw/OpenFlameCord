package net.md_5.bungee.protocol;

import io.netty.handler.codec.DecoderException;

public class FastDecoderException extends DecoderException {
   private static final boolean PROCESS_TRACES = Boolean.getBoolean("waterfall.decoder-traces");
   private final String packetClassName;

   public FastDecoderException(String message, Throwable cause) {
      this(message, cause, (String)null);
   }

   public FastDecoderException(String message, Throwable cause, String packetClassName) {
      super(message, cause);
      this.packetClassName = packetClassName;
   }

   public FastDecoderException(String message) {
      this(message, (String)null);
   }

   public FastDecoderException(String message, String packetClassName) {
      super(message);
      this.packetClassName = packetClassName;
   }

   public String getPacketClassName() {
      return this.packetClassName;
   }

   public Throwable initCause(Throwable cause) {
      return (Throwable)(PROCESS_TRACES ? super.initCause(cause) : this);
   }

   public Throwable fillInStackTrace() {
      return (Throwable)(PROCESS_TRACES ? super.fillInStackTrace() : this);
   }
}
