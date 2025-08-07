public class PaypalPayment implements IPaymentMethod {
    
    @Override
    public boolean validate(Payment payment) {
        System.out.println("Validating Payment " + payment.getId() + "paypal details for amount" + payment.getAmount());
        return true;
    }
    
}
