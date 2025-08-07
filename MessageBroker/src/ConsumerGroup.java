import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

public class ConsumerGroup implements IPartitionObserver{
    private final String id;
    private final String name;
    private final List<Consumer> consumers = new ArrayList<>();
    private final AtomicInteger counter = new AtomicInteger(0);

    public ConsumerGroup(String name){
        this.id = UUID.randomUUID().toString();
        this.name = name;
    }

    public String getId() {
      return this.id;
    }

    public void addConsumer(Consumer consumer) {
      consumers.add(consumer);
    }
    

    public String getName() {
      return this.name;
    }

    @Override
    public void onMessage(Message message){
        if (consumers.isEmpty()) {
            System.out.println("No consumer to consume message");
            return;
        }
        Consumer consumer = consumers.get(counter.getAndIncrement() % consumers.size());
        if(counter.get() == consumers.size()){
            counter.set(0);
        }
        consumer.consume(message);
    }
}
