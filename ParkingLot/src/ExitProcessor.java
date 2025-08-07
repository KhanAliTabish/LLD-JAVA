public class ExitProcessor {
    private final FeeCalculator calculator = new FeeCalculator();
    public Receipt processExit(ParkingTicket ticket, IPaymentStrategy paymentMethod) {
        double fee = calculator.calculateFee(ticket);
        paymentMethod.process(fee);
        return new Receipt(ticket, fee);
    }
}
