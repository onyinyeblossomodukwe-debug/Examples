package assignment_1;

public class Vehicle {
    

    private String brand;
    private String model;
    private int speed;


    public Vehicle(String brand, String model, int speed) {
            this.brand = brand;
            this.model = model;
            this.speed = speed;
    }



    // Create getter and setter methods


    public void setBrand(String brand) {
        this.brand = brand;
    }


    public String getBrand() {
        return brand;
    }

    public void setModel(String model) {
            this.model = model;
    }


    public String getModel() {
        return model;
    }



    public void setSpeed(int speed) {
        this.speed = speed;
    }


    public int getSpeed() {
        return speed;
    }


    public void startEngine() {
        System.out.println("The vehicle's engine is starting.\n");
    }



    
}
