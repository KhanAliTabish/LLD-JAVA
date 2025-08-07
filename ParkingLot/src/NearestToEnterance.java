
import java.util.Comparator;
import java.util.List;

public class NearestToEnterance implements  ISpotSearchStrategy {
    
    @Override
    public ParkingSpot findSpot(List<Floor> floors, VehicleType type) {
       ParkingSpotType requiredType = ParkingSpotHelper.findSpotTypeByVehicle(type);
        floors.sort(Comparator.comparing(Floor::getId));
        for(Floor floor: floors){
            List<ParkingSpot> spots = floor.getSpots();
            spots.sort(Comparator.comparing(ParkingSpot::getId));
            for(ParkingSpot spot: spots){
                if(spot.getType().equals(requiredType) && !spot.IsOccupied()){
                    return spot;
                }
            }
        }
        return null;
    }
    
}
