import java.time.LocalDateTime;

public class TimestampDecorator implements ILogDecorator {

    @Override
    public String decorate(LogMessage message) {
        String log = message.getMessage();
        return "[Time: "+ LocalDateTime.now()+ " ]  " + log; 
    }
    
}
