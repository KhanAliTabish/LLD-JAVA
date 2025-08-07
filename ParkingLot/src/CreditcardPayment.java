public class CreditcardPayment implements IPaymentStrategy {

    @Override
    public boolean process(double amount) {
        System.out.println("Rs. "+amount+" paid via credit card.");
        return true;
    }
    
}
