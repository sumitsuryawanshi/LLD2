package structural.decorator.fee;

public class ServiceFee extends FeeDecorator{
    public ServiceFee(Transaction transaction){
        super(transaction);
    }

    @Override
    public double getAmount() {
        return transaction.getAmount()+10;
    }

    @Override
    public String getDescription() {
        return transaction.getDescription()+" Service Fee";
    }
}
