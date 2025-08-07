
import java.util.Arrays;
import java.util.Date;

public class TicketMaster {
    public static void main(String[] args) throws Exception {
        Venue venue = new Venue("Venue1");
        Hall hall1 = new Hall( 10);
        venue.addHall(hall1);

        Show show = new Show( "Oppenheimer", new Date(), hall1);
        ShowManager.getInstance().addShow(show);
        ShowManager.getInstance().addObserver(new AdminNotifier());

        User user1 = new User( "Ali");
        User user2 = new User( "Tabish");
        User user3 = new User( "Khan");

        BookingService service = new BookingService(new PriceBySeatType());

        //simulating simple booking
        try {
            Booking booking1 = service.bookSeats(user1, show.getId(), Arrays.asList(0,1,2));
            service.printTicket(booking1.getId());
        } catch (Exception e) {
            System.out.println("Failed: " + e.getMessage());
        }

        // //concurrent booking simulation
        Runnable task1 = () -> {
            try {
                Booking booking = service.bookSeats(user2, show.getId(), Arrays.asList(3,4,5));
                service.printTicket(booking.getId());
            } catch (Exception e) {
                System.out.println("Failed: " + e.getMessage());
            }
        };

        Runnable task2 = () -> {
            try {
                Booking booking = service.bookSeats(user3, show.getId(), Arrays.asList(4,7,8));
                service.printTicket(booking.getId());
            } catch (Exception e) {
                System.out.println("Failed: " + e.getMessage());
            }
        };

        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); 
        }


    }
}
