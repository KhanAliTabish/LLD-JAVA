public interface IPartitionStrategy {
    int getPartitionIndex(String key, int totalPartitions);
}
