public class MakePaymentState implements IVendingState {
    private final VendingMachine vm;

    public MakePaymentState(VendingMachine vm){
        this.vm = vm;
    }

    @Override
    public void selectProduct(int slotId) {
        vm.setSelectedSlot(slotId);
    }

    @Override
    public void makePayment(IPaymentStrategy strategy) {
        Slot slot = vm.getSlot(vm.getSelectedSlot());
        Product product = slot.getProduct();
        if(!product.isAvailable()){
            System.out.println("Product out of Stock. Cancelling Transaction");
            vm.setState(new IdleState(vm));
        }
        double amount = product.getAmount();
        if(strategy.pay(amount)){
            if (strategy instanceof CashPayment) {
                CashPayment cash = (CashPayment) strategy;
                double change = cash.getChange(amount);
                if (change > 0) {
                    System.out.println("Returning change: " + change);
                }
                cash.reset();
            }
            vm.setState(new DispenseState(vm));
            vm.dispense();

        }else{
            System.out.println("Payment failed. Cancelling Transaction");
            vm.setState(new IdleState(vm));
        }
    }

    @Override
    public void cancelTransaction() {
        System.out.println("Transaction cancelled.");
        vm.setState(new IdleState(vm));
    }

    @Override
    public void dispense() {
        System.out.println("Please make payment first!");
    }
    
}
