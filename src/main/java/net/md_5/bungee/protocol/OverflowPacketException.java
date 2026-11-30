package net.md_5.bungee.protocol;

public class OverflowPacketException extends RuntimeException {
   public OverflowPacketException(String message) {
      super(message);
   }

   public Throwable initCause(Throwable cause) {
      return (Throwable)(DefinedPacket.PROCESS_TRACES ? super.initCause(cause) : this);
   }

   public Throwable fillInStackTrace() {
      return (Throwable)(DefinedPacket.PROCESS_TRACES ? super.fillInStackTrace() : this);
   }
}
