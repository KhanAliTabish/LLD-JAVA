public class Product {
    private final int id;
    private final String name;
    private final double amount;
    private int quantity;

    public Product(int id, String name, double amount, int quantity){
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.quantity = quantity;
    }

    public int getId() {
      return this.id;
    }
    

    public String getName() {
      return this.name;
    }
   

    public double getAmount() {
      return this.amount;
    }

    public int getQuantity() {
      return this.quantity;
    }
    
    public boolean isAvailable(){
        return this.quantity > 0;
    }

    public void dispense(){
        
        if(isAvailable()){
            System.out.println("Dispensing Product -> "+ this.name);
            this.quantity--;
        }else{
            System.out.println("Out of Stock Product -> "+ this.name);
        }
        
    }
}
