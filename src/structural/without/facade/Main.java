package structural.without.facade;

public class Main {
    static void main() {
        CheckoutController checkoutController=new CheckoutController();
        checkoutController.checkout("IN239293",10000,"SMT001","sumit@gmail.com");
    }
}
