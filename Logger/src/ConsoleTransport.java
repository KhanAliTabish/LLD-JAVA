public class ConsoleTransport implements ILogTransport {

    @Override
    public void output(String message) {
       System.out.println(message);
    }
    
}
