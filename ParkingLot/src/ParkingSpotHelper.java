public class ParkingSpotHelper {
    public static ParkingSpot createSpot(int id,ParkingSpotType type, Floor floor) {
        return switch (type) {
            case COMPACT -> new CompactSpot(id,type, floor);
            case LARGE -> new LargeSpot(id,type, floor);
            case BIKE -> new BikeSpot(id,type, floor);
        };
    }

    public static ParkingSpotType findSpotTypeByVehicle(VehicleType type){
        return switch (type) {
            case CAR -> ParkingSpotType.COMPACT;
            case TRUCK -> ParkingSpotType.LARGE;
            case BIKE -> ParkingSpotType.BIKE;
        };
    }

}
