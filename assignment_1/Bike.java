package assignment_1;

public class Bike extends Vehicle {



    public Bike(String brand, String model, int speed) {
            super(brand, model, speed);
            //TODO Auto-generated constructor stub
        }

    @Override
    public void startEngine() {
   System.out.println("The bike engine is starting");
    }


    
}
