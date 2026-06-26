package structural.facade;

import java.util.UUID;

public class PaymentGateway {
    public String chargeCard(String cardNumber, double amount, String currency) {
        return UUID.randomUUID().toString();
    }
}
