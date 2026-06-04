package java_expressions;

public class ReuturnBreak {
    

     public static void main(String[] args) {
        for(int i=0;i<10;i++) {
             if(i == 5) {
                System.out.println("Breaking the loop at i = " + i);
                continue; // Exists the loops when i equals 5
             }
             System.out.println("Count: " + i);


        }
     }
}
