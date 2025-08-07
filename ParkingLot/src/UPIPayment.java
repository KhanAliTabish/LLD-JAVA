public class UPIPayment implements IPaymentStrategy {

    @Override
    public boolean process(double amount) {
        System.out.println("Rs. "+amount+" paid via UPI.");
        return true;
    }
    
}
