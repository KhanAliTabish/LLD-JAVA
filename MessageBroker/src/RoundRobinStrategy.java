
import java.util.concurrent.atomic.AtomicInteger;

public class RoundRobinStrategy implements IPartitionStrategy {
    private final AtomicInteger counter = new AtomicInteger(0);
    @Override
    public int getPartitionIndex(String key, int totalPartitions) {
        int count = counter.getAndIncrement() % totalPartitions;
        if(counter.get() == totalPartitions){
            counter.set(0);
        }
        return count;
    }
    
}
