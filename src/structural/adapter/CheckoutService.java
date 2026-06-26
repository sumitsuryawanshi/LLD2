package structural.adapter;


public class CheckoutService {
    public void checkout(PaymentProcessor processor, double amount){
        processor.processPayment(amount);
    }
}
