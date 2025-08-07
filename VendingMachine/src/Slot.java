public class Slot {
    private final int slotId;
    private final Product product;

    public Slot(int slotId, Product product){
        this.slotId = slotId;
        this.product = product;
    }

    public int getSlotId() {
      return this.slotId;
    }
    

    public Product getProduct() {
      return this.product;
    }
    
}
