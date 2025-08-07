
import java.util.*;

public class Show {
    private final String id;
    private final String name;
    private final Date time;
    private Hall hall;

    public Show(String name, Date time, Hall hall){
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.time = time;
        this.hall = hall;
    }

    public String getId() {
      return this.id;
    }
    

    public String getName() {
      return this.name;
    }
    

    public Date getTime() {
      return this.time;
    }
   
    public Hall getHall() {
      return this.hall;
    }
    public void setHall(Hall value) {
      this.hall = value;
    }
}
