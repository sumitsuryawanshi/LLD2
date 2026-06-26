package structural.decorator.fee;

public abstract class FeeDecorator implements Transaction{
    protected Transaction transaction;

    public FeeDecorator(Transaction transaction) {
        this.transaction = transaction;
    }
}
