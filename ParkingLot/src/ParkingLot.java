import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private static ParkingLot instance;
    private final List<Gate> entryGates = new ArrayList<>();
    private final List<Gate> exitGates = new ArrayList<>();
    private final List<Floor> floors = new ArrayList<>();
    private ISpotSearchStrategy searchStrategy;

    private ParkingLot() {
        // Default strategy
        this.searchStrategy = new FirstAvailableSpot();
    }

    public static ParkingLot getInstance() {
        if (instance == null) instance = new ParkingLot();
        return instance;
    }

    public void addEntryGate(Gate gate) { entryGates.add(gate); }
    public void addExitGate(Gate gate) { exitGates.add(gate); }
    public void addFloor(Floor floor) { floors.add(floor); }

    public ParkingTicket parkVehicle(Vehicle vehicle, Gate entryGate) {
        ParkingSpot spot = searchStrategy.findSpot(floors, vehicle.getType());
        if (spot != null) {
            spot.occupy();
            return new ParkingTicket(vehicle, spot, entryGate);
        }
        return null;
    }


    public ISpotSearchStrategy getSearchStrategy() {
      return this.searchStrategy;
    }
    public void setSearchStrategy(ISpotSearchStrategy value) {
      this.searchStrategy = value;
    }

    public List<Gate> getEntryGates() {
      return this.entryGates;
    }
   

    public List<Gate> getExitGates() {
      return this.exitGates;
    }
   
}
