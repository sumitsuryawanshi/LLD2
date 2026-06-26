package creational.registry;


public class RazorPayProcessor implements PaymentProcessor {
    @Override
    public void process(double amount) {
        System.out.println("Paid via RazorPay");
    }
}
