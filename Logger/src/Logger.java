
import java.util.Arrays;

public class Logger {
    public static void main(String[] args) throws Exception {
        LoggerService logger = LoggerFactory.createLogger(LogTransport.FILE, "./logFile.txt", Arrays.asList(new TimestampDecorator()), LogLevel.DEBUG);

        logger.log("Log this message 1", LogLevel.DEBUG);
        logger.log("Log this message 2", LogLevel.ERROR);
        logger.log("Log this message 3", LogLevel.FATAL);
        logger.log("Log this message 4", LogLevel.INFO);

    }
}
