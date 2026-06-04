package java_expressions;

public class Converter {
    


    public static void main(String[] args) {
        int c = 100;
        double f;
        f = (c * 9/5) + 32;
         System.out.println("F =" + f);
        if(f <= 32) {
            System.out.println("Print below feezing point.");
        } else if(f >= 212)    {
            System.out.println("Print above boiling point.");
        } else if(f >= 60&&f <= 75)  {
            System.out.println("Print in a comfortable range.");
        }
    }


}
