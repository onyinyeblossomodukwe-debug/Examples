package Exceptions;

public class Main {
    
    public static void main(String[] args) {
        // Exceptions

        try{
          System.out.println(divide( 6, 0));
            int[] myNumbers = {1, 2, 3};
            System.out.println(myNumbers[5]);
            System.out.println("This line will not be executed occurs above.");
         }catch (MyException e) {
          System.out.println("Arithmetic Exception: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException a) {
            System.out.println("An error occured: " + a.getMessage());
        }catch(Exception e) {
          System.out.println("An unexpcted exception occured: " + e.getMessage());
        }
          finally {
            System.out.println("This block always executes, regardless of an exception");

            
          }
    }



    public static int divide(int a, int b) throws MyException {
      // Method to divide two integers and throws a custom exception if division by zero occurs
      // This method is intentionally left empty
if (b == 0) {
  throw new MyException("Division by zero is nor allowed.");
}
  return a / b;
    }



}
