
import java.time.Duration;
import java.time.LocalDateTime;

public class FeeCalculator {
    public long calculateFee(ParkingTicket ticket){
        long hours = Duration.between(ticket.getEntryTime(), LocalDateTime.now()).toHours();
        hours = Math.max(hours, 1);
        return switch (ticket.getVehicle().getType()) {
            case CAR -> hours * 20;
            case BIKE -> hours * 10;
            case TRUCK -> hours * 30;
        };
    }
}
