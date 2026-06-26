package structural.adapter;


public class Main {
    static void main() {
        PaymentProcessor payPalAdapter=new PayPalAdapter(new PayPalGateway());
        PaymentProcessor stripeAdapter=new StripeAdapter(new StripeGateway(),"visa_token");
        PaymentProcessor terraPayAdapter=new TerraPayAdapter(new TerraPayGateway(),"USD","INR","123212321");

        CheckoutService checkoutService=new CheckoutService();
        checkoutService.checkout(payPalAdapter,123.1231);
        checkoutService.checkout(stripeAdapter,12312.121);
        checkoutService.checkout(terraPayAdapter,982911.123);
    }
}
