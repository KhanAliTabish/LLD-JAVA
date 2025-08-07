public class Driver {
    private String driverId;
    private String name;
    private Location currLocation;
    private boolean isAvailable;

    public Driver(String driverId, String name, Location currLocation){
        this.driverId = driverId;
        this.name = name;
        this.currLocation = currLocation;
        this.isAvailable = true;
    }

    

    public String getRiderId() {
      return this.driverId;
    }
    public void setRiderId(String value) {
      this.driverId = value;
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

    public boolean IsAvailable() {
      return this.isAvailable;
    }

    public void setIsAvailable(boolean value) {
      this.isAvailable = value;
    }
}
