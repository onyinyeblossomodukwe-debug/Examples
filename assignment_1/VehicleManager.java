package assignment_1;

public class VehicleManager {
    

    public static void main(String[] args){
        Vehicle vCar = new Car("BMW", "2020", 120);
        Vehicle vBike = new Bike("Audi", "365au", 100);
        Vehicle vTruck = new Truck("Daff", "235daf", 60);
        vCar.startEngine();
        vBike.startEngine();
        vTruck.startEngine();
        System.out.print("");
        vCar.setBrand("Lexus");
        vCar.setModel("Model E63");
        vCar.setSpeed(150);
        System.out.println("Car Brand: "+vCar.getBrand()+", Model: "+vCar.getModel()+", Speed:  "+vCar.getSpeed());
        
    }
}
