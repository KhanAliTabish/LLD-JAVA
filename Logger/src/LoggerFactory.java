
import java.util.List;

public class LoggerFactory {
    public static LoggerService createLogger(LogTransport transport, String filepath,List<ILogDecorator> decorators, LogLevel minLogLevel){
        ILogTransport logTransport;

        switch(transport){
           

            case LogTransport.FILE:
            logTransport = new FileTransport(filepath);
            break;

             case LogTransport.CONSOLE:
             default:
            logTransport = new ConsoleTransport();
           

        }
        return LoggerService.getInstance(logTransport, decorators, minLogLevel);
    }
}
