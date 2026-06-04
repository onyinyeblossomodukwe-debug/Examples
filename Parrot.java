public class Parrot extends Bird  {


    boolean canTalk;
    // Constructor
    public Parrot(String name, String color, int WingSpan, boolean canTalk) {
        super(name, color, WingSpan);
        this.canTalk = canTalk;
    }


    //Overriding the fly method
    @Override
    public void fly() {
        System.out.println(getName() + " is flying gracefully with the wingspan of " + getWingSpan() + " cm ");
    }


    // Overriding the sing method
    @Override
    public void sing() {
        if(canTalk){
            System.out.println(getName() + " is talking!");
        }else{
            System.out.println(getName() + " is chirpimg.");
        }
        }



     public static void main(String[] args) {
        // Create a Parrot object
        Parrot parrot = new Parrot("Parrot", "Green", 30, true);

     Bird genericBird = new Bird("Generic Bird", "Blue", 20);
     genericBird. fly();
     genericBird.sing();
     System.out.println("");
        // Call methods on the parrot object
        parrot.fly();
        parrot.sing();
        parrot.eat();

        }


    }
    

 