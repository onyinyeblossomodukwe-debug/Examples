package Utils;

import java.util.*;

public class HashMap5 {


    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();    
    
    
    
        // Adding key-value pairs to the mashup
        map.put("Apple,", 1);
        map.put("Banana,", 2);
        map.put("Orange,",  3);


        // Retreiving a value using a key
        System.out.println("Value for 'Apple': " + map.get("Apple"));



        // Checking if a key exists
        if (map.containsKey("Banana")) {
            System.out.println("'Banana' is in the map.");
        }


        // Iterating over the keys and values
        for(Map.Entry<String, Integer> entry : map.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());



               }      
    
        }


}

