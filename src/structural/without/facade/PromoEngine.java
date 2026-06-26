package structural.without.facade;

public class PromoEngine {
    public double applyDiscount(String promoCode, double amount){
        return promoCode.startsWith("SMT")?amount*0.9:amount;
    }
}
