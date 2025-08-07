public class DispenseState implements IVendingState {
    private final VendingMachine vm;

    public DispenseState(VendingMachine vm){
        this.vm = vm;
    }

    @Override
    public void selectProduct(int slotId) {
        System.out.println("Dispensing product. Please wait.");
    }

    @Override
    public void makePayment(IPaymentStrategy strategy) {
        System.out.println("Already paid! Dispensing product. Please wait.");
    }

    @Override
    public void cancelTransaction() {
        System.out.println("Cannot cancel. Dispensing in progress.");
    }

    @Override
    public void dispense() {
        Slot slot = vm.getSlot(vm.getSelectedSlot());
        Product p = slot.getProduct();
        p.dispense();
        vm.setState(new IdleState(vm));
    }
    
}
