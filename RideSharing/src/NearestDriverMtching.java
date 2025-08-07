import java.util.List;

public class NearestDriverMtching implements IMatchingStrategy {

    @Override
    public Driver matchDriver(Rider rider) {
       Location riderLoc = rider.getCurrLocation();
       List<Driver> availableDrivers = DriverRegistory.getInstance().getAvailableDrivers();
       double minDistance = Double.MAX_VALUE;
       Driver selectedDriver = null;
       for(Driver d: availableDrivers){
        double distance = riderLoc.getDistance(d.getCurrLocation());
        if(distance < minDistance){
            minDistance = distance;
            selectedDriver = d;
        }
       }
       if(selectedDriver == null){
        System.out.println("No Driver available at the moment.");
       }
       return selectedDriver;
    }
    
}
