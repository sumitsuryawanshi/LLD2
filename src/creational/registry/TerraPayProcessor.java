package creational.registry;


public class TerraPayProcessor implements PaymentProcessor {
    @Override
    public void process(double amount) {
        System.out.println("Paid via TerraPay");
    }
}
