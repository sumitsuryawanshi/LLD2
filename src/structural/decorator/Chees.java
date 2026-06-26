package structural.decorator;

public class Chees extends ToppingDecorator{
    public Chees(Pizza pizza){
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription()+" Cheese";
    }

    @Override
    public double getCost() {
        return pizza.getCost()+20;
    }
}
