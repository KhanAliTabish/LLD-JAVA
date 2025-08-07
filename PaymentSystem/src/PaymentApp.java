public class PaymentApp {
    public static void main(String[] args) throws Exception {
        Payment payment = new Payment("someId", PaymentMethods.CREDID_CARD, 500);

        PaymentService service = new PaymentService();
        IPaymentObserver observer = new PaymentLogger();

        service.addObserver(observer);

        service.processPayment(payment);

    }
}
