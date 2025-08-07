public class App {
    public static void main(String[] args) throws Exception {
        VendingMachine vm = new VendingMachine();
        AdminLoader.loadProducts(vm);

        //using cash payment
        vm.selectProduct(1);
        CashPayment cash = new CashPayment();
        cash.insertCash(Denomination.HUNDRED);
        cash.insertCash(Denomination.FIFTY);
        vm.makePayment(cash);

        //using wallet
        vm.selectProduct(2);
        WalletPayment wallet = new WalletPayment(20);
        // wallet.addBalance(300);
        vm.makePayment(wallet);
    }
}
