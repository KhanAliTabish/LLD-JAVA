import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class BookingService {
    private final Map<String, Booking> bookings = new ConcurrentHashMap<>();
    private final IPricingStrategy pricingStrategy;

    public BookingService(IPricingStrategy strategy) {
        this.pricingStrategy = strategy;
    }

    public Booking getBooking(String bookingId){
        return bookings.get(bookingId);
    }

    public synchronized Booking bookSeats(User user,String showId , List<Integer> seats){
        Show show = ShowManager.getInstance().getShow(showId);
        Hall hall = show.getHall();
        List<Seat> selectedSeats = new ArrayList<>();
        for(Integer num: seats){
            Seat seat = hall.getSeats().get(num);
            if(seat.isBooked()){
                throw new RuntimeException("Seat number -> "+ num + " already booked");
            }
            selectedSeats.add(seat);
        }

        for(Seat seat: selectedSeats){
            if(!seat.book()){
                //rollback all seats
                for(Seat bookedSeat: selectedSeats){
                    bookedSeat.cancel();
                }
                throw new RuntimeException("Booking cancelled as few seats are already booked");
            }
            
        }

        double totalAmount = selectedSeats.stream().mapToDouble(s -> pricingStrategy.calculatePrice(s)).sum();
        Booking booking = new Booking(show, user, selectedSeats, totalAmount);
        bookings.put(booking.getId(),booking);
        ShowManager.getInstance().notifyObservers(show);
        return booking;
    }

    public synchronized void cancelBooking(String bookingId){
        Booking booking = bookings.get(bookingId);
        if(booking != null){
            for(Seat seat: booking.getSeats()) seat.cancel();
            System.out.println("Booking cancelled.");
        }else{
            System.out.println("Invalid booking ID.");
        }
    }

    public void printTicket(String bookingId) {
        Booking booking = bookings.get(bookingId);
        System.out.println("\n--- Booking Ticket ---");
        System.out.println("Ticket ID: " + booking.getId());
        System.out.println("Show Name: " + booking.getShow().getName());
        System.out.println("Show Time: " + booking.getShow().getTime());
        System.out.println("User Name " + booking.getUser().getName());
        System.out.println("Seat Numbers " + booking.getSeats().stream().map(s -> String.valueOf(s.getNumber())).collect(Collectors.joining(", ")));
    }

    
}
