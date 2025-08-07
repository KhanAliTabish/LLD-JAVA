public class Producer {
    private final IPartitionStrategy strategy;

    public Producer(IPartitionStrategy strategy) {
        this.strategy = strategy;
    }

    public void send(String topicName, String key, String value, Broker broker) {
        Topic topic = broker.getTopic(topicName);
        int index = strategy.getPartitionIndex(key, topic.getPartitions().size());
        topic.getPartitions().get(index).addMessage(new Message(key, value));
    }
}
