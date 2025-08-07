import java.time.LocalDateTime;

public class Receipt {
    private final String receiptId = "REC-" + System.nanoTime();
    private final ParkingTicket ticket;
    private final LocalDateTime exitTime = LocalDateTime.now();
    private final double amount;
    public Receipt(ParkingTicket ticket, double amount) {
        this.ticket = ticket;
        this.amount = amount;
    }
    public void printReceipt() {
        System.out.println("\n--- Payment Receipt ---");
        System.out.println("Receipt ID: " + receiptId);
        System.out.println("Ticket ID: " + ticket.getId());
        System.out.println("Vehicle: " +
        ticket.getVehicle().getNumber());
        System.out.println("Entry Time: " + ticket.getEntryTime());
        System.out.println("Exit Time: " + exitTime);
        System.out.println("Total Fee: Rs." + amount);
    }
}
