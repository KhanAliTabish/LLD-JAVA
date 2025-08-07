import java.util.*;

public class LoggerService {
    private static LoggerService instance;

    private final ILogTransport transport;
    private final List<ILogDecorator> decorators;
    private final LogLevel minLogLevel;

    private LoggerService(ILogTransport transport, List<ILogDecorator> decorators,LogLevel minLogLevel){
        this.decorators = decorators;
        this.transport = transport;
        this.minLogLevel = minLogLevel;
    }

    public static synchronized  LoggerService getInstance(ILogTransport transport, List<ILogDecorator> decorators,LogLevel minLogLevel){
        if(instance == null){
            instance = new LoggerService(transport, decorators, minLogLevel);
        }
        return instance;
    }

    public void log(String message, LogLevel level){
        if(level.ordinal() < minLogLevel.ordinal()){
            System.out.println("skipping this log = "+ message);
            return;
        }

        LogMessage logMessage = new LogMessage(level, message);
        String formattedMessage = message;
        for(ILogDecorator d: decorators){
            formattedMessage = d.decorate(new LogMessage(level, formattedMessage));
        }
        transport.output(formattedMessage);
    }
}
