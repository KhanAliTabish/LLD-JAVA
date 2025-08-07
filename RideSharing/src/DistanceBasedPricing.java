public class DistanceBasedPricing implements IPricingStrategy {

    @Override
    public double calculatePrice(double distance) {
        return 10 * distance;
    }
    
}
