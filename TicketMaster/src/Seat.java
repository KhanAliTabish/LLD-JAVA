public class Seat {
    private final int number;
    private boolean booked;
    private final SeatType type;

    public Seat(int number, SeatType type){
        this.number = number;
        this.booked = false;
        this.type = type;
    }

    public int getNumber() {
      return this.number;
    }
   
    public boolean isBooked() {
      return this.booked;
    }
    public boolean book() {
      if(this.isBooked()) return false;
      this.booked = true;
      return true;
    }
    public void cancel() {
      this.booked = false;
    }

    public SeatType getType() {
      return this.type;
    }
   
}
