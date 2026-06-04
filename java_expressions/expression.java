package java_expressions;

public class expression {

     public static void main(String[] args) {
        int sum = 5+3;
        System.out.println(sum);
        double avg = (5+2)/2.0;
        System.out.println(avg);
        // Comparison in Java
        /****
         *  != stands for not equal to
         * == stands for equal to
         * > stands for greater than
         * < stands for less tnan
         * >= stands for greater than or equal to
         * <= stands for less than or eqaul to
         * && stands for logical AND
         * || stand for logical OR
         * ! stands for logical NOT
         * & stands for bitwise AND
         * | stands for botwise OR
         * ^ stands for bitwise XOR
         * ~ stands for bitwise NOT
         * << stands for left shift
         * >> stands for right shift 
         * >>> stands for unsigned right shift
         * % stands for modulus
        * / stands for division
        * * stands for multiplication
        + stands for addition
        - stands for subtraction
        ++ stands for increment
        -- stands for decrement
        += stands for addition assignment
        -= stands for subtraction assignment
        *= stands for multiplication assignment
        /= stands for division assignment
        %= stands for modulus assignment 
        &= stands for bitwise AND assignment 
        != stands for bitwise OR assignment
         * */
        int a = 5;
        int b = 10;
        System.out.println(a==b);
        System.out.println(a>b);
        System.out.println(a<b);
        System.out.println(a!=b);
        System.out.println((a>b)||(a<b));
        System.out.println((a>b)&&(a<b));
        a +=2; // a = a + 2
        ++a;
        System.out.println(a);
        a = 15;
        a %= 2; // a = a % 2
        System.out.println(a);
        int x = 30, y = 7;
        System.out.println(x%y);
        x = 6; // 110
        y = 3; // 011
        a = 10;
        b = 20;
        System.out.println("x & y=" +(x&y));
        System.out.println();


     }
    
}
