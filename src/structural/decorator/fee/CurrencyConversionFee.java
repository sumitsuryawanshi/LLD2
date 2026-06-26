package structural.decorator.fee;

public class CurrencyConversionFee extends FeeDecorator{
    public CurrencyConversionFee(Transaction transaction) {
        super(transaction);
    }

    @Override
    public double getAmount() {
        return transaction.getAmount()+30;
    }

    @Override
    public String getDescription() {
        return transaction.getDescription()+" Currency Conversion Fee";
    }
}
