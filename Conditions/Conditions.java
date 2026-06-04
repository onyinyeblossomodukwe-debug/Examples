package Conditions;

public class Conditions {
    

    public static void main(String[] args) {
        int age = 20;
            if(age >= 18) {
        System.out.println("You are eligible to vote.");
    }else {
        System.out.println("You are not eligible to vote.");
    }


    // nested elseif
    int marks = 85;
    if(marks >= 90) {
         System.out.println("Grade A");
             } else if(marks >= 80) {
        System.out.println("Grade B");
             } else if(marks >= 70) {
                System.out.println("Grade C");
             } else {
                System.out.println("Grade D");
             
             }
    }

}

