
import java.util.*;

public class Hall {
    private final String id;
    private final List<Seat> seats;

    public Hall(){
        this.id = UUID.randomUUID().toString();
        this.seats = new ArrayList<>();
    }

    public Hall(int numSeats){
        this.id = UUID.randomUUID().toString();
        this.seats = new ArrayList<>();
        for (int i = 0; i < numSeats; i++) {
            seats.add(new Seat(i,SeatType.getRandomType()));
        }
    }

    public void addSeat(Seat seat){
        seats.add(seat);
    }

    public List<Integer> getAvailableSeats(){
        return seats.stream().filter(s -> !s.isBooked()).map(s -> s.getNumber()).toList();
    }

    public String getId() {
      return this.id;
    }

    public List<Seat> getSeats() {
      return this.seats;
    }

}
