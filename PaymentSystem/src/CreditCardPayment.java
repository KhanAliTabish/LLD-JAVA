public class CreditCardPayment implements IPaymentMethod {
    
    @Override
    public boolean validate(Payment payment) {
        System.out.println("Validating Payment " + payment.getId() + "credit card details for amount" + payment.getAmount());
        return true;
    }
    
}
