public class StripePaymentGateway implements IPaymentGateway{

    @Override
    public boolean process(Payment payment) {
        System.out.println("Processing Payment " + payment.getId() + "via stripe for amount" + payment.getAmount());
        return true;
    }
    
}