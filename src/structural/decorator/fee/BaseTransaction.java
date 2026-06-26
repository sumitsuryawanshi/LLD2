package structural.decorator.fee;

public class BaseTransaction implements Transaction{
    private final double amount;

    public BaseTransaction(double amount) {
        this.amount = amount;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public String getDescription() {
        return "Base Payment";
    }
}
