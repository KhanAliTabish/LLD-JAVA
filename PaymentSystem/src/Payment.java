
import java.util.UUID;

public class Payment {
    private final String id;
    private final String userId;
    private final double amount;
    private final PaymentMethods method;
    private PaymentStatus status;

    public Payment(String userId,PaymentMethods method,double amount){
        this.userId = userId;
        this.amount = amount;
        this.method = method;
        this.id = UUID.randomUUID().toString();
        this.status = PaymentStatus.PROCESSING;
    }

    public PaymentStatus getStatus() {
      return this.status;
    }
    public void setStatus(PaymentStatus value) {
      this.status = value;
    }

    public String getId() {
      return this.id;
    }
   
    public String getUserId() {
      return this.userId;
    }
    

    public double getAmount() {
      return this.amount;
    }
    

    public PaymentMethods getMethod() {
      return this.method;
    }
   
}
