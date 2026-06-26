package creational.withouregistry;

public class StripeProcessor implements PaymentProcessor{
    @Override
    public void process(double amount) {
        System.out.println("Paid via Stripe");
    }
}
