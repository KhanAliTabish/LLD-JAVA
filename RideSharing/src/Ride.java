public class Ride {
    private String rideId;
    private Rider rider;
    private Driver driver;
    private RideStatus status;
    private Location source;
    private Location destination;
    private double totalPrice;

    public Ride(String rideId,Rider rider,Driver driver, Location source,Location destination){
        this.rideId = rideId;
        this.driver = driver;
        this.rider = rider;
        this.status = RideStatus.REQUESTED;
        this.source = source;
        this.destination = destination;
    }

    

    public String getRideId() {
      return this.rideId;
    }
    

    public Rider getRider() {
      return this.rider;
    }
   

    public Driver getDriver() {
      return this.driver;
    }
    
    public RideStatus getStatus() {
      return this.status;
    }
    public void setStatus(RideStatus value) {
      this.status = value;
    }

    public Location getSource() {
      return this.source;
    }
    
    public Location getDestination() {
      return this.destination;
    }

    public double getTotalPrice() {
      return this.totalPrice;
    }
    public void setTotalPrice(double value) {
      this.totalPrice = value;
    }
}
