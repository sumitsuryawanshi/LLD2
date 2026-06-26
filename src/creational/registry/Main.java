package creational.registry;

public class Main {
    static void main() {
        String paymentMethod="TerraPay";

        PaymentProcessor paymentProcessor=PaymentRegistry.getProcessor(paymentMethod);
        paymentProcessor.process(123);
    }
}
