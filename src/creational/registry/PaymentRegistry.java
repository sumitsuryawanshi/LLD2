package creational.registry;

import java.util.HashMap;
import java.util.Map;

public class PaymentRegistry {
    private static final Map<String, PaymentProcessor> registry=new HashMap<>();

    static{
        registry.put("TerraPay",new TerraPayProcessor());
        registry.put("PayPal",new PayPalProcessor());
        registry.put("RazorPay", new RazorPayProcessor());
        registry.put("Stripe",new StripeProcessor());
    }

    public static void registerProcessor(String name, PaymentProcessor processor){
        if(name!=null && processor!=null){
            registry.put(name, processor);
        }
    }

    public static PaymentProcessor getProcessor(String name){
        PaymentProcessor processor=registry.get(name);
        if(processor==null){
            throw new IllegalArgumentException("No payment processor register for : "+name);
        }
        return processor;
    }
}
