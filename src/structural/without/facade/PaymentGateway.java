package structural.without.facade;

import java.util.RandomAccess;
import java.util.UUID;

public class PaymentGateway {
    public String chargeCard(String cardNumber, double amount, String currency) {
        return UUID.randomUUID().toString();
    }
}
