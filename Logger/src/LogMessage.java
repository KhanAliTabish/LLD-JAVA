public class LogMessage {
    private final String message;
    private final LogLevel level;

    public LogMessage(LogLevel level, String message){
        this.level = level;
        this.message = message;
    }

    public String getMessage() {
      return this.message;
    }

    public LogLevel getLevel() {
      return this.level;
    }
}
