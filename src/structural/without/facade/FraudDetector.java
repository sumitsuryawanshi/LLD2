package structural.without.facade;

public class FraudDetector {
    public boolean isFraudulent(String cardNumber, double amount){
        return amount>1000000;
    }
}
