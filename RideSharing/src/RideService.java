import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class RideService {
    private IPricingStrategy pricingStrategy;
    private IMatchingStrategy matchingStrategy;
    private final Map<String, Ride> rideMap;

    public RideService(IPricingStrategy p, IMatchingStrategy m){
        pricingStrategy =p;
        matchingStrategy =m;
        rideMap = new ConcurrentHashMap<>(); 
    }

    public Ride requestRide(Rider rider, Location destination) throws Exception{
        Driver driver = matchingStrategy.matchDriver(rider);
        if(driver == null){
            throw new RuntimeException("No Driver found.");
        }
        Location riderLoc = rider.getCurrLocation();
        double distance = riderLoc.getDistance(destination);
        double totalPrice = pricingStrategy.calculatePrice(distance);

        Ride ride = new Ride(UUID.randomUUID().toString(), rider, driver, riderLoc, destination);
        ride.setTotalPrice(totalPrice);
        driver.setIsAvailable(false);
        rideMap.put(ride.getRideId(),ride);
        System.out.println("Ride requested. Driver " + driver.getName() + " matched.");
        return ride;
    }

    public void startRide(String rideId){
        Ride ride = rideMap.get(rideId);
        Rider rider = ride.getRider();
        ride.setStatus(RideStatus.ONGOING);
        System.out.println("Ride " + rideId + " started.");
    }

    public void cancelRide(String rideId){
        Ride ride = rideMap.get(rideId);
        ride.setStatus(RideStatus.CANCELLED);
        System.out.println("Ride " + rideId + " cancelled.");
    }

    public void endRide(String rideId){
        Ride ride = rideMap.get(rideId);
        ride.setStatus(RideStatus.COMPLETED);
        ride.getDriver().setIsAvailable(true);
        double totalPrice = pricingStrategy.calculatePrice(ride.getSource().getDistance(ride.getDestination()));
        ride.setTotalPrice(totalPrice);
        System.out.println("Ride " + rideId + " completed. Amount to pay = " + totalPrice);
    }
    
}
