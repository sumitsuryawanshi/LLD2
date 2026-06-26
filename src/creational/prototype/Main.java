package creational.prototype;

public class Main {
    static void main() throws CloneNotSupportedException {
        Vehicle baseCar=new Vehicle("Sedan");
        baseCar.loadHeavyData();

        System.out.println(baseCar);

        Vehicle car1=baseCar.clone();
        Vehicle car2=baseCar.clone();
        System.out.println(car1);
        System.out.println(car2);
        System.out.println(baseCar==car1);
        System.out.println(car1==car2);
        System.out.println(baseCar==car2);
    }
}
