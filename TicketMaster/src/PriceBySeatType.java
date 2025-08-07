public class PriceBySeatType implements IPricingStrategy {

    @Override
    public double calculatePrice(Seat seat) {
        SeatType type = seat.getType();
        return switch(type){
            case NORMAL -> 100.0;
            case BALCONY -> 200.0;
            case RECLINER -> 400.0;
        };
    }
    
}
