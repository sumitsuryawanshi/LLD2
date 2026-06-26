package structural.without.facade;

public class EmailService {
    public void sendReceipt(String email, double amount, String transactionId){
        System.out.println("Email sent to : "+email+" having transaction : "+transactionId+" and amount : "+amount);
    }
}
