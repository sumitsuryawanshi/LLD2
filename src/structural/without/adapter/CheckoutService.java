package structural.without.adapter;

public class CheckoutService {
//    Direct dependency on PayPal.
    public void checkoutWithPayPal(double amount){
        PayPalGateway payPalGateway=new PayPalGateway();
        payPalGateway.sendPayment(amount,"USD");
    }

//    Direct dependency with Stripe.
    public void checkoutWithStripe(double amount, String cardToken){
        StripeGateway stripeGateway=new StripeGateway();
        stripeGateway.charge(amount,cardToken);
    }

//    What if we need to add TerraPay? Add another method violates OCP.

}
