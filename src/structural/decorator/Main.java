package structural.decorator;

public class Main {
    static void main() {
        Pizza pizza=new PlainPizza();
        System.out.println(pizza.getDescription()+" : "+pizza.getCost());

        pizza=new Chees(pizza);
        System.out.println(pizza.getDescription()+" : "+pizza.getCost());

        pizza=new Olives(pizza);
        System.out.println(pizza.getDescription()+" : "+pizza.getCost());

        pizza=new Mushroom(pizza);
        System.out.println(pizza.getDescription()+" : "+pizza.getCost());
    }
}
