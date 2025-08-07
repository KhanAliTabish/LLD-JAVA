
import java.util.UUID;

public class Consumer {
    private final String id;
    private final String name;

    public Consumer(String name){
        this.id = UUID.randomUUID().toString();
        this.name = name;
    }

    public String getId() {
      return this.id;
    }
    

    public String getName() {
      return this.name;
    }
    
    public void consume(Message message){
        System.out.println(name + " received: [" + message.getKey() + "] " + message.getValue());
    }
}
