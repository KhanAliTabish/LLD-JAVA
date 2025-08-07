
import java.util.*;

public class Venue {
    private final String id;
    private final String name;
    private final Map<String, Hall> halls;

    public Venue(String name){
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.halls = new HashMap<>();
    }

    public String getId() {
      return this.id;
    }
   

    public String getName() {
      return this.name;
    }
    
    public Hall getHall(String hallId){
        return halls.get(hallId);
    }

    public void addHall(Hall hall){
        halls.put(hall.getId(),hall);
    }
}
