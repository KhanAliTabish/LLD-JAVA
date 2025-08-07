public class PaymentGatewayFactory {
    private static PaymentGatewayFactory instance;

    public static synchronized  PaymentGatewayFactory getInstance(){
        if(instance == null){
            instance = new PaymentGatewayFactory();
        }
        return instance;
    }

    public IPaymentGateway getPaymentGateway(PaymentMethods method){
        switch(method){
            case PaymentMethods.CREDID_CARD:
            return new StripePaymentGateway();

             case PaymentMethods.PAYPAL:
            return new PaypalPaymentGateway();

             case PaymentMethods.UPI:
            return new JuspayPaymentGateway();

            default:
            return (IPaymentGateway) null;
        }
    }
}
