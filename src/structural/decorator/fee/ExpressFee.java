package structural.decorator.fee;

public class ExpressFee extends FeeDecorator{
    public ExpressFee(Transaction transaction){
        super(transaction);
    }

    @Override
    public double getAmount() {
        return transaction.getAmount()+20;
    }

    @Override
    public String getDescription() {
        return transaction.getDescription()+" Express Fee";
    }
}
