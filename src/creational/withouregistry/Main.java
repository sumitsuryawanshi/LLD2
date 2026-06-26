package creational.withouregistry;

public class Main {
    static void main() {
        CheckoutService checkoutService=new CheckoutService();
        checkoutService.completeOrder("stripe",145000);
    }
}
