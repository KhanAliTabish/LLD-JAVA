public class IdleState implements IVendingState {

    private final VendingMachine vm;

    public IdleState(VendingMachine vm){
        this.vm = vm;
    }
    
    @Override
    public void selectProduct(int slotId) {
        vm.setSelectedSlot(slotId);
        vm.setState(new MakePaymentState(vm));
    }

    @Override
    public void makePayment(IPaymentStrategy strategy) {
        System.out.println("Please select product first.");
    }

    @Override
    public void cancelTransaction() {
        System.out.println("Please select product first.");
        vm.setState(new IdleState(vm));
    }

    @Override
    public void dispense() {
        System.out.println("Please select product first.");
    }
    
}
