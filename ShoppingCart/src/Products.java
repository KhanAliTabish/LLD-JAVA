public class Products {
  private String id;
    private String name;
    private Category category;
    private int quantity;
    private double price;

    public Products(String id,String name, Category categoryId, int quantity, double price){
        this.id = id;
        this.name = name;
        this.category = categoryId;
        this.quantity = quantity;
        this.price = price;
    }

    public int getQuantity() {
      return this.quantity;
    }

    public void setQuantity(int value) {
      this.quantity = value;
    }

    public boolean isInStock(int quantity){
        return this.quantity > quantity;
    }

    public void reduceStock(int quantity){
        this.quantity = this.quantity - quantity;
    }

    public String getName() {
      return this.name;
    }
    public void setName(String value) {
      this.name = value;
    }

    public Category getCategory() {
      return this.category;
    }
    public void setCategory(Category value) {
      this.category = value;
    }

    public double getPrice() {
      return this.price;
    }
    public void setPrice(double value) {
      this.price = value;
    }

    public String getId() {
      return this.id;
    }
    public void setId(String value) {
      this.id = value;
    }
}
