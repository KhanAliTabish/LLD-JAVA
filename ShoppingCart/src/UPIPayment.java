public class UPIPayment implements PaymentStrategy{
    @Override
    public void process(double amount){
        System.out.println("processing payment via UPI for amount"+ amount);
    }
}