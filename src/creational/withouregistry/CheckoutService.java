package creational.withouregistry;

public class CheckoutService {
    public void completeOrder(String paymentMethod, double amount){
        PaymentProcessor paymentProcessor=null;
        if(paymentMethod.equalsIgnoreCase("TerraPay")){
            paymentProcessor=new TerraPayProcessor();
        }else if (paymentMethod.equalsIgnoreCase("PayPal")){
            paymentProcessor=new PayPalProcessor();
        }else if(paymentMethod.equalsIgnoreCase("Stripe")){
            paymentProcessor=new StripeProcessor();
        }else if(paymentMethod.equalsIgnoreCase("RazorPay")){
            paymentProcessor=new RazorPayProcessor();
        }

        if(paymentProcessor!=null){
            paymentProcessor.process(amount);
        }else{
            throw new IllegalArgumentException("Unsupported payment method");
        }
    }
}
