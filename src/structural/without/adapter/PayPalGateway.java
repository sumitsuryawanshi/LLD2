package structural.without.adapter;

public class PayPalGateway {
    public void sendPayment(double amountInUSD, String currency){
        System.out.println("Paid : "+amountInUSD+" USD via PayPal");
    }
}
