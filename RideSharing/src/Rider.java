
public class Rider {
    private String riderId;
    private String name;
    private Location currLocation;
   
    public Rider(String riderId, String name, Location currLocation){
        this.riderId = riderId;
        this.name = name;
        this.currLocation = currLocation;
    }

    public String getRiderId() {
      return this.riderId;
    }
    public void setRiderId(String value) {
      this.riderId = value;
    }

    public String getName() {
      return this.name;
    }
    public void setName(String value) {
      this.name = value;
    }

    public Location getCurrLocation() {
      return this.currLocation;
    }
    public void setCurrLocation(Location value) {
      this.currLocation = value;
    }
}
