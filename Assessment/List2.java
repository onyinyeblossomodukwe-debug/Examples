package Assessment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class List2 {
    public static void main(String[] args) {
        // Exercise 1
        List <String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Mango");
        fruits.add("Pineapple");
        
    
    
        // Exercise 2
       // ListIterator it = fruits.IistIterator();
         fruits.remove("Banana");
      //Remove any fruit 
      Collections.sort(fruits);
      // Sort alphabetically
         System.out.println("Sorted Fruits (after removal): " + fruits);

         //Exercise 3
         String fruitsToCheck = "Mango";
         if 
         (fruits.contains(fruitsToCheck)) {
            System.out.println(fruitsToCheck + " is in the list. ");
         } else {
            System.out.println(fruitsToCheck + " is not in the list. ");
         }

         // Exercise 4
         Map<String, Integer>
         studentScores = new HashMap<>();
         studentScores.put("Alice", 85);
         studentScores.put("Bob", 90);
         studentScores.put("Charlie", 78);
         studentScores.put("Diana", 92);
         studentScores.put("Eve", 88);


         // Exercise 5
            System.out.println("Student Scores:");
            for (Map.Entry<String, Integer> entry : studentScores.entrySet()){
                System.out.println(entry.getKey() + " : " + entry.getValue()); 
            }


            // Exercise 6
            studentScores.put("Alice", 95); 
            // Update Score

            studentScores.remove("Charlie"); 
            // Remove a student
              System.out.println("Updated Student Scores: ");
               for (Map.Entry<String, Integer> entry : studentScores.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());


                System.out.println("Fruits List: " + fruits);
            }

            
        
        }
        
    
    
    } 


        

