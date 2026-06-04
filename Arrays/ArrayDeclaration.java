package Arrays;

public class ArrayDeclaration {
    

    public static void main(String[] args) {
        

        // Declare and initialize an array of strings
        String[] Fruits = {"Apple", "Banana", "Mango", "Orange", "Grapes"};
        // accessing elements
       System.out.println("Fruits:" + Fruits[1]);
       System.out.println("Fruits:" + Fruits[2]);
       System.out.println("Fruits: " + Fruits[4]);
       

       System.out.println("Length of arrays; " + Fruits.length);
       // Declare and initialize an array of integers
       // using for loop
       System.out.println();
       for(int i = 0; i < Fruits.length; i++) {
        System.out.println("Fruits:" + Fruits[i]);
       }
       System.out.println();
       // Using advanced for loop
       for(String Fruit : Fruits) {
        System.out.println("Fruits: " + Fruit);
           }
        }
    }

