package structural.without.adapter;

public class Main {
    static void main() {
        CheckoutService checkoutService=new CheckoutService();
        checkoutService.checkoutWithPayPal(123.12);
        checkoutService.checkoutWithStripe(128371.21,"token_rupee");
    }
}
