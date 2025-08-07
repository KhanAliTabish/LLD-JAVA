
public abstract class ParkingSpot {
    private final int id;
    private final ParkingSpotType type;
    private boolean isOccupied;
    private final Floor floor;

    public ParkingSpot(int id,ParkingSpotType type, Floor floor){
        this.id =id;
        this.type = type;
        isOccupied = false;
        this.floor = floor;
    }

    public boolean IsOccupied() {
      return this.isOccupied;
    }
    public void occupy() {
      this.isOccupied = true;
    }
    public void release() {
      this.isOccupied = false;
    }

    public int getId() {
      return this.id;
    }

    public ParkingSpotType getType() {
      return this.type;
    }
    

    public Floor getFloor() {
      return this.floor;
    }

}
