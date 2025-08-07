
import java.util.*;
import java.util.UUID;

public class Topic {
    private final String id;
    private final String name;
    private final List<Partition> partitions;

    public Topic(String name, int partitionCount){
        id = UUID.randomUUID().toString();
        partitions = new ArrayList<>();
        this.name = name;
        for(int i =0;i<partitionCount;i++){
            partitions.add(new Partition());
        }
    }

    public String getId() {
      return this.id;
    }
    

    public String getName() {
      return this.name;
    }
   

    public List<Partition> getPartitions() {
      return this.partitions;
    }
    public void addPartition(Partition partition) {
      this.partitions.add(partition);
    }
}
