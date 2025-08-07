
import java.util.UUID;

public class RideApp {
    public static void main(String[] args) throws Exception {
        Location l1 = new Location(1,2);
        Location l2 = new Location(2,3);
        Location l3 = new Location(4,5);
        Location l4 = new Location(3,1);

        Driver d1 = new Driver(UUID.randomUUID().toString(), "atul", l1);
        Driver d2 = new Driver(UUID.randomUUID().toString(), "akbar", l2);
        Driver d3 = new Driver(UUID.randomUUID().toString(), "somebody", l3);
        // d1.setIsAvailable(false);
        //  d2.setIsAvailable(false);

        //   d3.setIsAvailable(false);

        DriverRegistory registory = DriverRegistory.getInstance();
        registory.addDriver(d1); registory.addDriver(d2); registory.addDriver(d3);

        Rider rider = new Rider(UUID.randomUUID().toString(), "Myself", l4);
        Location destination = new Location(7,10);

        RideService service = new RideService(new DistanceBasedPricing(), new NearestDriverMtching());
        Ride ride = service.requestRide(rider, destination);
        service.startRide(ride.getRideId());
        service.endRide(ride.getRideId());

    }
}
