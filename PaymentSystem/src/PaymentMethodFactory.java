public class PaymentMethodFactory {
    private static PaymentMethodFactory instance;

    public static synchronized  PaymentMethodFactory getInstance(){
        if(instance == null){
            instance = new PaymentMethodFactory();
        }
        return instance;
    }

    public IPaymentMethod getPaymentMethod(PaymentMethods method){
        switch (method){
            case PaymentMethods.CREDID_CARD -> {
                return new CreditCardPayment();
            }

             case PaymentMethods.PAYPAL -> {
                 return new PaypalPayment();
            }

             case PaymentMethods.UPI -> {
                 return (IPaymentMethod) new UPIPayment();
            }

            default -> {return (IPaymentMethod) null;}
        }
    }
}
