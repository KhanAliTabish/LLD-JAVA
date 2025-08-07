public class PaymentLogger implements IPaymentObserver {

    @Override
    public void update(Payment payment, String message) {
        String logMessage = "[Logging Payment :] -> " + payment.getId() + "for user" + payment.getUserId() + "of amount" + payment.getAmount() + " via " + payment.getMethod();
        
        System.out.println(logMessage);
        System.out.println(message);
    }
    
}
