package Conditions;

public class JCondtions {
    

     public static void main(String[] args) {
        // Example of a simple condition
        int age = 18;
        if(age == 18) {
            System.out.println("You are an adult.");
        } else {
            System.out.println("You are a minor.");
        }

        // 'int score = 45;
        // if(score >= 50) {
        //     System.out.println("You passed the exam.");
        // } else{
        //     System.out.println("You failed the exam.");
        // }'

        int marks = 75;
        if(marks >= 90) {
        System.out.println("Grade A.");
        } else if(marks >=80) {
            System.out.println("Grade B");
        } else if(marks >= 70) {
            System.out.println("Grade C.");
        } else if(marks >= 60) {
            System.out.println("Grade D.");
        } else {
            System.out.println("Grade F");
        }
     }
}
