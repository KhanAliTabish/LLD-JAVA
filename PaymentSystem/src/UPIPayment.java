public class UPIPayment implements IPaymentMethod {
    
    @Override
    public boolean validate(Payment payment) {
        System.out.println("Validating Payment " + payment.getId() + "UPI details for amount" + payment.getAmount());
        return true;
    }
    
}
