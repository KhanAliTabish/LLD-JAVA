

import java.time.LocalDateTime;
import java.util.UUID;

public class ParkingTicket {
    private final String id;
    private final Vehicle vehicle;
    private final ParkingSpot spot;
    private final LocalDateTime entryTime;
    private final Gate entryGate;

    public ParkingTicket(Vehicle vehicle, ParkingSpot spot,Gate entryGate){
        this.id = UUID.randomUUID().toString();
        this.entryTime = LocalDateTime.now();
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryGate = entryGate;
    }

    public String getId() {
      return this.id;
    }
    

    public Vehicle getVehicle() {
      return this.vehicle;
    }
   

    public ParkingSpot getSpot() {
      return this.spot;
    }
    

    public LocalDateTime getEntryTime() {
      return this.entryTime;
    }
    

    public Gate getEntryGate() {
      return this.entryGate;
    }
    
    public void printTicket() {
        System.out.println("\n--- Parking Ticket ---");
        System.out.println("Ticket ID: " + id);
        System.out.println("Vehicle: " + vehicle.getNumber());
        System.out.println("Spot: " + spot.getId());
        System.out.println("Entry Gate: " + entryGate.getGateId());
        System.out.println("Entry Time: " + entryTime);
    }
}
