package Exceptions;

public class MyException extends Exception {
    // custom exception class tthat extends Exception
    public MyException(String message) {
        super(message); // call the constructor of the superclass (Exception)
    }
    
}
