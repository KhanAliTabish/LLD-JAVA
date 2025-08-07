public class CartPayment implements PaymentStrategy{
    @Override
    public void process(double amount){
        System.out.println("processing payment via Card for amount"+ amount);
    }
}