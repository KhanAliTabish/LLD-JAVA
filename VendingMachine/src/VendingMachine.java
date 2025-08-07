import java.util.*;

public class VendingMachine {
    private IVendingState state;
    private int selectedSlot;
    private final Map<Integer, Slot> slots = new HashMap<>();

    public VendingMachine(){
        this.state = new IdleState(this);
    }

    public IVendingState getState() {
      return this.state;
    }
    public void setState(IVendingState value) {
      this.state = value;
    }

    public void addProductToSlot(int slotId, Product product){
        slots.put(slotId, new Slot(slotId, product));
    }

    public int getSelectedSlot() {
      return this.selectedSlot;
    }
    public void setSelectedSlot(int value) {
      this.selectedSlot = value;
    }

    public Slot getSlot(int slotId){
        return slots.get(slotId);
    }

    
    public void selectProduct(int slotId) {
        state.selectProduct(slotId);
    }

    
    public void makePayment(IPaymentStrategy strategy) {
        state.makePayment(strategy);
    }

    
    public void cancelTransaction() {
        state.cancelTransaction();
    }

    public void dispense() {
        state.dispense();
    }
}
