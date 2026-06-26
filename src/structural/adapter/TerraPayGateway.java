package structural.adapter;

public class TerraPayGateway {
    public void transfer(double amount, String sendingCurrency, String receivingCurrency,String accountNumber){
        System.out.println("Sending "+amount +" via TerraPay from "+sendingCurrency+" to "+ receivingCurrency);
    }
}
