package structural.decorator.fee;

public class Main {
    static void main() {
        Transaction transaction=new BaseTransaction(1000);
        System.out.println(transaction.getAmount()+" : "+transaction.getDescription());

        transaction=new ServiceFee(transaction);
        System.out.println(transaction.getAmount()+" : "+transaction.getDescription());

        transaction=new ExpressFee(transaction);
        System.out.println(transaction.getAmount()+" : "+transaction.getDescription());

        transaction=new CurrencyConversionFee(transaction);
        System.out.println(transaction.getAmount()+" : "+transaction.getDescription());
    }
}
