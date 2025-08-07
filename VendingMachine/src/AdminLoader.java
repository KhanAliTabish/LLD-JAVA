public class AdminLoader {
    public static void loadProducts(VendingMachine vm) {
        vm.addProductToSlot(1, new Product(1,"Chips", 50, 10));
        vm.addProductToSlot(2, new Product(2,"Soda", 100, 10));
        vm.addProductToSlot(3, new Product(3,"Candy", 20, 15));
    }
}
