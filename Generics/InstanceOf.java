package Generics;

public class InstanceOf {


    public static void main(String[] args) {
        Object obj = "Hello, World";



        if (obj instanceof String)  {
            String str = (String) obj;
            System.out.println("The object is a String: " + str);
        } else {
            System.out.println("The object is not a String.");
        }


        // Examples with boolean
        Object boolobj = true;
        if (boolobj instanceof Boolean) {
            Boolean bool = (Boolean) boolobj;
           System.out.println("The object is a Boolean: " + bool);
        } else {
            System.out.println("The object is not a Boolean.");
        }
        }
    }
    

