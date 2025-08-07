
import java.util.List;

public interface ISpotSearchStrategy {
    ParkingSpot findSpot(List<Floor> floors, VehicleType type);
}
