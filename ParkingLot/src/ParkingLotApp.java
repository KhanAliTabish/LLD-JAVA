
public class ParkingLotApp {
    public static void main(String[] args) throws Exception {
        ParkingLot parkingLot = ParkingLot.getInstance();

        parkingLot.setSearchStrategy(new NearestToEnterance());

        Gate entryGate = new Gate();
        Gate exitGate = new Gate();
        parkingLot.addEntryGate(entryGate);
        parkingLot.addExitGate(exitGate);

        Floor floor1 = new Floor(1);
        ParkingSpot spot1 = ParkingSpotHelper.createSpot(1, ParkingSpotType.COMPACT,floor1);
        ParkingSpot spot2 =ParkingSpotHelper.createSpot(2, ParkingSpotType.COMPACT,floor1);
        ParkingSpot spot3 = ParkingSpotHelper.createSpot(3, ParkingSpotType.BIKE,floor1);
        floor1.addSpot(spot1);
        floor1.addSpot(spot2);
        floor1.addSpot(spot3);
       

        Floor floor2 = new Floor(2);
        ParkingSpot spot4 =ParkingSpotHelper.createSpot(4, ParkingSpotType.LARGE,floor2);
        ParkingSpot spot5 = ParkingSpotHelper.createSpot(5, ParkingSpotType.COMPACT,floor2);
        floor2.addSpot(spot4);
        floor2.addSpot(spot5);
        

        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);

        Vehicle vehicle = new Vehicle("CAR123", VehicleType.BIKE);
        ParkingTicket ticket = parkingLot.parkVehicle(vehicle, entryGate);

        if (ticket != null) {
            ticket.printTicket();
            Thread.sleep(2000);
            ExitProcessor exitProcessor = new ExitProcessor();
            Receipt receipt = exitProcessor.processExit(ticket, new UPIPayment());
            receipt.printReceipt();
        } else {
            System.out.println("No spot available.");
        }
    }
}
