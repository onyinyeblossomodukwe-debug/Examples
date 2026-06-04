package File_input_output;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerialize {
    


    public static void main(String[] args) {
        try (ObjectInputStream ois = new ObjectInputStream
        (new FileInputStream("employee.ser"))) {
            Employee deserializedEmp = (Employee) ois.readObject();
            System.out.println("Deserialzed Object: " + deserializedEmp);
        } catch (IOException  |  ClassNotFoundException e) {
            e.printStackTrace();
        }
        
    }
}
