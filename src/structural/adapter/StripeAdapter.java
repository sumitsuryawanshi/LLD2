package structural.adapter;

public class StripeAdapter implements PaymentProcessor {
    private final StripeGateway stripe;
    private final String defaultCardToken;

    public StripeAdapter(StripeGateway stripe, String defaultCardToken) {
        this.stripe = stripe;
        this.defaultCardToken = defaultCardToken;
    }

    @Override
    public void processPayment(double amount) {
        stripe.charge(amount,defaultCardToken);
    }
}
