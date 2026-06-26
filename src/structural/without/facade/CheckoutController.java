package structural.without.facade;
//Client must know everything and should perform all steps
public class CheckoutController {
    public void checkout(String cardNumber, double amount, String promoCode, String userEmail){
//        1. Apply discount.
        double finalAmount=new PromoEngine().applyDiscount(promoCode,amount);

//        2. Fraud check.
        FraudDetector fraud=new FraudDetector();
        if(fraud.isFraudulent(cardNumber,amount)){
            throw new RuntimeException("Card Blocked");
        }

//        3. Process payment.
        PaymentGateway gateway=new PaymentGateway();
        String txnId= gateway.chargeCard(cardNumber,amount,"INR");

//        4. Log Transaction
        TransactionLogger logger=new TransactionLogger();
        logger.log("Payment"+ txnId+" processed for : "+finalAmount);

//        5. Send Receipt.
        EmailService emailService=new EmailService();
        emailService.sendReceipt(userEmail,finalAmount,txnId);
    }
}
