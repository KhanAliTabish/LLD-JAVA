public class PaypalPaymentGateway implements IPaymentGateway{

    @Override
    public boolean process(Payment payment) {
        System.out.println("Processing Payment " + payment.getId() + "via paypal for amount" + payment.getAmount());
        return true;
    }
    
}