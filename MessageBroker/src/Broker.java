import java.util.HashMap;
import java.util.Map;

public class Broker {
    private final Map<String, Topic> topics = new HashMap<>();

    public void createTopic(String name, int partitionCount) {
        Topic topic =  new Topic(name, partitionCount);
        topics.put(name,topic);
    }

     public Topic getTopic(String name) {
        return topics.get(name);
    }
}
