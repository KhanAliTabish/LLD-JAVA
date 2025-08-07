
import java.util.List;

public class FirstAvailableSpot implements ISpotSearchStrategy {
    
    @Override
    public ParkingSpot findSpot(List<Floor> floors, VehicleType type) {
        ParkingSpotType requiredType = ParkingSpotHelper.findSpotTypeByVehicle(type);
        for(Floor floor: floors){
            for(ParkingSpot spot: floor.getSpots()){
                if(spot.getType().equals(requiredType) && !spot.IsOccupied()){
                    return spot;
                }
            }
        }
        return null;
    }
    
}
