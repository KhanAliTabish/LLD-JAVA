public interface IPaymentGateway {
    boolean process(Payment payment);
}
