public class JuspayPaymentGateway implements IPaymentGateway{

    @Override
    public boolean process(Payment payment) {
        System.out.println("Processing Payment " + payment.getId() + "via jsupay for amount" + payment.getAmount());
        return true;
    }
    
}
