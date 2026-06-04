package Examples;

public class StaticExample {
    
// This example is to demonstrate the use of static methods and variables in Java.
private static int staticCounter = 0; // Static Counter
private int instanceCounter = 0; // Instance Counter 

// Static method to increment the static counter
public static void incrementStaticCounter() {
    staticCounter++;
    System.out.println("Static counter: " + staticCounter);
}

// Instance method to increment the instance earlier
public void incrementInstanceCounter() {
    instanceCounter++;
    System.out.println("Instance counter: " + instanceCounter);
}

public static void main(String[] args) {
    // Call the static method without an instance of a class
    StaticExample.incrementStaticCounter();

    // Create an instance of StaticExample to call the instance method
    StaticExample example = new StaticExample();
    example.incrementInstanceCounter();


    // Call the static method again
    StaticExample.incrementStaticCounter();

    // Call the instance method again
    example.incrementInstanceCounter();

    StaticExample example2 = new StaticExample();
    example2.incrementInstanceCounter();

    example2.incrementStaticCounter();


      }
}
