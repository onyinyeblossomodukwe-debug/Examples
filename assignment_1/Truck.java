package assignment_1;

public class Truck extends Vehicle {
    

    public Truck(String brand, String model, int speed) {
        super(brand, model, speed);
    }


    @Override
    public void startEngine() {
   System.out.println("The truck engine is starting.");
    }


}
