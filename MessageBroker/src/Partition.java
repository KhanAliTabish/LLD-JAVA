
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.UUID;

public class Partition {
    private final String id;
    private final Queue<Message> messages;
    private final List<IPartitionObserver> observers;

    public Partition() {
        id = UUID.randomUUID().toString();
        messages = new LinkedList<>();
        observers = new ArrayList<>();
    }

    public void addObserver(IPartitionObserver observer) {
        observers.add(observer);
    }

    public void addMessage(Message message) {
        messages.add(message);
        notifyObservers(message);
    }

    private void notifyObservers(Message message) {
        if(observers.isEmpty()){
            System.out.println("No Consumer subscribed to this partition");
            System.out.println("Dropping message key -> "+ message.getKey()+" value -> "+ message.getValue());
            return;
        }
        for (IPartitionObserver observer : observers) {
            observer.onMessage(message);
        }
    }

    public String getId() {
      return this.id;
    }
    
}
