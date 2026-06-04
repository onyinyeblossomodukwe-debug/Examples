package assignment_1;

public class Car extends Vehicle {


    public Car(String brand, String model, int speed) {
            super(brand, model, speed);
        }
    
    @Override
    public void startEngine() {
   System.out.println("The car engine is starting.");
    }


    
}
