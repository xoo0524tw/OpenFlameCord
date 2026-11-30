package net.md_5.bungee.protocol;

public class BadPacketException extends RuntimeException {
   public BadPacketException(String message) {
      super(message);
   }

   public BadPacketException(String message, Throwable cause) {
      super(message, cause);
   }

   public Throwable initCause(Throwable cause) {
      return (Throwable)(DefinedPacket.PROCESS_TRACES ? super.initCause(cause) : this);
   }

   public Throwable fillInStackTrace() {
      return (Throwable)(DefinedPacket.PROCESS_TRACES ? super.fillInStackTrace() : this);
   }
}
