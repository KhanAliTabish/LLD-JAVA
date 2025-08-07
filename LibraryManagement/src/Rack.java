
import java.util.*;

public class Rack {
    private int id;
    private Map<Integer,Shelf> shelves = new HashMap<>();

    public Rack(int id){
        this.id = id;
    }

    

    public int getId() {
      return this.id;
    }
    public void setId(int value) {
      this.id = value;
    }

    public Collection<Shelf> getShelves() {
      return this.shelves.values();
    }
   
    public void addShelf(Shelf shelf){
        shelves.put(shelf.getId(),shelf);
    }
}
