package structural.without.adapter;

public class StripeGateway {
    public void charge(double amount, String cardToken){
        System.out.println("Charged : "+amount+" via Stripe");
    }
}
