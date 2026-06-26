package structural.facade;

//Client must know everything and should perform all steps
public class CheckoutController {
    PaymentFacade paymentFacade=new PaymentFacade();
    public void checkout(String cardNumber, double amount, String promoCode, String userEmail){
        String transactionId=paymentFacade.processPayment(cardNumber,amount,promoCode,userEmail);
        System.out.println("Payment Successful! Transaction ID : "+transactionId);
    }
}
