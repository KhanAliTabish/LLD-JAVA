import java.util.*;

public class Floor {
    private final int id;
    private final List<ParkingSpot> spots;

    public Floor(int id){
        this.id = id;
        spots = new ArrayList<>();
    }
    
    public void addSpot(ParkingSpot spot){
        spots.add(spot);
    }

    public void addSpots(List<ParkingSpot> spots){
        spots.addAll(spots);
    }

    public int getId() {
      return this.id;
    }
   

    public List<ParkingSpot> getSpots() {
      return this.spots;
    }
   
}
