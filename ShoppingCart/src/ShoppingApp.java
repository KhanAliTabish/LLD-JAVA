public class ShoppingApp {
    public static void main(String[] args) throws Exception {
        Category c1 = new Category(1, "electronics");
        Category c2 = new Category(2,"toys");

        Products p1 = new Products("aaa","Earphone",c1,5,10.0);
        Products p2 = new Products("bbb","Speakers",c1,3,11.0);

        Products p3 = new Products("ccc","Baseball",c2,5,12.0);
        Products p4 = new Products("ddd","Bat",c2,5,100.0);

        Inventory.getInstance().addProduct(p1);
        Inventory.getInstance().addProduct(p2);
        Inventory.getInstance().addProduct(p3);
        Inventory.getInstance().addProduct(p4);

        User user = new User("ali","abc@email.com","userId");

        Cart cart = user.getCart();
        cart.addItem(p1, 3);
        cart.addItem(p4, 5);
        cart.addItem(p2,5);

        System.out.println("total Price ="+ cart.getTotalPrice());

        PaymentStrategy payment = new UPIPayment();
        payment.process(cart.getTotalPrice());

        Order order = new Order("orderId1", user, cart.getAllItems());
        order.setStatus(OrderStatus.PLACED);
        user.addOrder(order);
        order.setStatus(OrderStatus.SHIPPED);
        order.setStatus(OrderStatus.DELIVERED);
    }
}
