public interface IVendingState {
    void selectProduct(int slotId);
    void makePayment(IPaymentStrategy strategy);
    void cancelTransaction();
    void dispense();

}
