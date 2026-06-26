package structural.adapter;

public class TerraPayAdapter implements PaymentProcessor{
    private final TerraPayGateway terraPay;
    private final String sendingCurrency;
    private final String receivingCurrency;
    private final String accountNumber;

    public TerraPayAdapter(TerraPayGateway terraPay, String sendingCurrency, String receivingCurrency, String accountNumber) {
        this.terraPay = terraPay;
        this.sendingCurrency = sendingCurrency;
        this.receivingCurrency = receivingCurrency;
        this.accountNumber=accountNumber;
    }

    @Override
    public void processPayment(double amount) {
        terraPay.transfer(amount,sendingCurrency,receivingCurrency,accountNumber);
    }
}
