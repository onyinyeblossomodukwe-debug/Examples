package java_expressions;

public class FinalConst {
    // Example on final and const in Java
    final float PI = 3.14f; // Final variable, cannot be changed 


    public double calculateCircleArea(double radius) {
        // Using the final variable PI to calculate the area of the circle
        return PI * radius * radius;
    }


    public static void main(String[] args) {
        FinalConst example = new FinalConst();
        double radius = 5.0;
        double area = example.calculateCircleArea(radius); 
        System.out.println("Area of the cirlce with radiu " + radius + "is: " + area);

        // Uncommenting the next line line will cause a compilation error brcause PI is final
        // example.PI = 3.14159f;
    }
}
