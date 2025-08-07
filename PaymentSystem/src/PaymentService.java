
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class PaymentService {
   private static PaymentService instance;
   private Map<String, Payment> payments = new ConcurrentHashMap<>();
   private List<IPaymentObserver> observers = new LinkedList<>();

    public static synchronized  PaymentService getInstance(){
        if(instance == null){
            instance = new PaymentService();
        }
        return instance;
    }

    public void addObserver(IPaymentObserver observer){
        observers.add(observer);
    }

    public void addPayment(Payment payment){
        payments.put(payment.getId(),payment);
    }

    public void notifyObservers(Payment payment, String message){
        for(IPaymentObserver ob: observers){
            ob.update(payment, message);
        }
    }

    public void processPayment(Payment payment){
        PaymentMethods method = payment.getMethod();
        IPaymentMethod paymentMethod = PaymentMethodFactory.getInstance().getPaymentMethod(method);
        IPaymentGateway paymentGateway = PaymentGatewayFactory.getInstance().getPaymentGateway(method);

        if(paymentMethod == null || paymentGateway == null){
            System.out.println("Payment method not supported");
            payment.setStatus(PaymentStatus.FAILED);
            addPayment(payment);
            notifyObservers(payment, "Failed due to unsupported method.");
        }

        //validate payment

        if(!paymentMethod.validate(payment)){
            System.out.println("Validation failed");
            payment.setStatus(PaymentStatus.FAILED);
            addPayment(payment);
            notifyObservers(payment, "Failed due to wrong validation details.");
        }

        boolean result = paymentGateway.process(payment);
        payment.setStatus(result ? PaymentStatus.SUCCESS:PaymentStatus.FAILED);
        addPayment(payment);
        notifyObservers(payment, "Payment status at gateway "+ payment.getStatus());




    }
}
