import java.util.HashMap;
import java.util.Map;

public class Order {
    private String id;
    private User user;
    private OrderStatus status;
    private double totalAmount;
    private Map<Products, Integer> items = new HashMap<>();

    public Order(String id, User user, Map<Products,Integer> items){
        this.id = id;
        this.user= user;
        this.totalAmount = user.getCart().getTotalPrice();
        this.items =items;
    } 

    public double getTotalAmount() {
      return this.totalAmount;
    }
    public void setTotalAmount(double value) {
      this.totalAmount = user.getCart().getTotalPrice();
    }

    public OrderStatus getStatus() {
      return this.status;
    }

    public void setStatus(OrderStatus value) {
      this.status = value;
      String message = "Order status changes to " + value.toString();
      NotificationFactory.getInstance().sendNotification(user, message);
    }
    
}
