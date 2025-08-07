import java.util.*;

public class Cart {
    private Map<Products, Integer> items = new HashMap<>();
    private User user;

    public Cart(User user){
        this.user = user;
    }

    public void addItem(Products p,int quantity){
        if (p.getQuantity() < quantity) {
            System.out.println("Not enough stock for product: " +
            p.getName());
            return;
        }
        items.put(p, items.getOrDefault(p, 0) + quantity);
        
    }

    public void removeItem(Products product) {
        items.remove(product);
    }

    public void clearCart(){
        items.clear();
    }

    public double getTotalPrice(){
        return items.entrySet().stream().mapToDouble(item -> item.getKey().getPrice() * item.getValue()).sum();
    }

    public Map<Products, Integer> getAllItems() {
      return this.items;
    }
    
}
