package creational.prototype;

import java.util.ArrayList;
import java.util.List;

public class Vehicle implements Cloneable{
    private String type;
    private List<String> components;

    public Vehicle(String type){
        this.type=type;
        this.components=new ArrayList<>();
    }

//    Simulating the heavy operation.
    public void loadHeavyData(){
        components.add("Engine");
        components.add("Wheel");
        components.add("Chassis");
        components.add("Default safety software patch v4.2");
    }

    public List<String> getComponents(){
        return components;
    }

    @Override
    protected Vehicle clone() throws CloneNotSupportedException {
        try {
            return (Vehicle)super.clone();
        }catch (CloneNotSupportedException e){
            throw new AssertionError();
        }
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "type='" + type + '\'' +
                ", components=" + components +
                '}';
    }
}
