
import java.util.*;

public class Booking {
    private final String id;
    private final Show show;
    private final User user;
    private final List<Seat> seats;
    private final double totalAmount;

    public Booking(Show show, User user, List<Seat> seats, double totalAmount){
        this.id = UUID.randomUUID().toString();
        this.user = user;
        this.show = show;
        this.seats = seats;
        this.totalAmount = totalAmount;
    }

    public String getId() {
      return this.id;
    }
   

    public Show getShow() {
      return this.show;
    }
 

    public User getUser() {
      return this.user;
    }
    

    public List<Seat> getSeats() {
      return this.seats;
    }
   

    public double getTotalAmount() {
      return this.totalAmount;
    }
}
