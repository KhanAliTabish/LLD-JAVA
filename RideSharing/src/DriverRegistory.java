import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class DriverRegistory {
    private static DriverRegistory instance;
    List<Driver> drivers = new LinkedList<>();

    public static DriverRegistory getInstance(){
        if(instance == null){
            instance = new DriverRegistory();
        }
        return instance;
    }

    public void addDriver(Driver driver){
        drivers.add(driver);
    }

     public List<Driver> getAllDrivers(){
        return drivers;
    }

    public List<Driver> getAvailableDrivers(){
        return drivers.stream().filter(driver -> driver.IsAvailable()).collect(Collectors.toList());
    }
}
