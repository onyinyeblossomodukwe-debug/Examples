package assignment_1;

public class Sychronized {
    
// This example demonstrates the use of synchronized methods in java.
private int count = 0;
// Synchronized method to increment the count
public synchronized void increment() {
    count++;
    System.out.println("Count after increment: " + count);
}

// Synchronized method to get the current count 
public synchronized int getcount() {
    return count;
}

// Main method to test the synchronized method
public static void main(String[] args) {
    Sychronized syncExample = new Sychronized();

    // Create multiple threads to demonstrate synchronization
    Thread thread1 = new Thread(() -> {
        for (int i = 0; i < 5; i++) {
            syncExample.increment();
        }
    });

    Thread thread2 = new Thread(() -> {
        for (int i = 0; i < 5; i++) {
            syncExample.increment();
        }
    });

    // Start the threads
    thread1.start();
    thread2.start();
    
    // Wait for both threads to finish 
    try {
        thread1.join();
        thread2.join();
    } catch (InterruptedException e) {
        e.printStackTrace();
    }

    // Print the final count 
    System.out.println("Final count " + syncExample.getcount());
            }


    }
