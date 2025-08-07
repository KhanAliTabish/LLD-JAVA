public class MessageQueue {
    public static void main(String[] args) throws Exception {
        Broker broker = new Broker();
        broker.createTopic("payment", 3);
        broker.createTopic("orders", 1);

        Topic topic = broker.getTopic("payment");

        ConsumerGroup group = new ConsumerGroup("Group-1");
        group.addConsumer(new Consumer("Consumer-A"));
        group.addConsumer(new Consumer("Consumer-B"));

        // Subscribe consumer group to each partition
        for (Partition partition : topic.getPartitions()) {
            partition.addObserver(group);
        }

        Producer producer = new Producer(new RoundRobinStrategy());

        producer.send("orders", "key1", "Order-1", broker);
        producer.send("orders", "key2", "Order-2", broker);
        producer.send("orders", "key3", "Order-3", broker);
        producer.send("payment", "key4", "payment-4", broker);
        producer.send("payment", "key5", "payment-5", broker);
        producer.send("payment", "key6", "payment-6", broker);
        
    }
}
