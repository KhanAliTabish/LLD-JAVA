public class FixedPricing implements IPricingStrategy {
    private final double rate;

    public FixedPricing(double rate){
        this.rate = rate;
    }

    @Override
    public double calculatePrice(Seat seat) {
        return rate;
    }
    
}
