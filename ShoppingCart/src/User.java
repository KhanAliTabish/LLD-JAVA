import java.util.LinkedList;
import java.util.List;

public class User {
    private String email;
    private String userId;
    private String name;
    private Cart cart;
    List<Order> orderHistory = new LinkedList<>();

    public User(String name,String email,String userId){
        this.email=email;
        this.name = name;
        this.userId = userId;
        this.cart = new Cart(this);
    }

    public String getEmail() {
      return this.email;
    }
    public void setEmail(String value) {
      this.email = value;
    }

    public String getUserId() {
      return this.userId;
    }
    public void setUserId(String value) {
      this.userId = value;
    }

    public String getName() {
      return this.name;
    }
    public void setName(String value) {
      this.name = value;
    }
    public void addOrder(Order order){
        orderHistory.add(order);
    }

    public Cart getCart() {
      return this.cart;
    }
    
}
