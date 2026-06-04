package File_input_output;

import java.io.*;

 class Employee implements Serializable {
 private String name;
 private int age;
 private /**transient **/ double salary; // Wont be serialzed   


 public Employee(String name, int age, double salary) {
    this.name = name;
    this.age = age;
    this.salary = salary;
 }

 @Override
 public String toString() {
        return "Employee [name=" + name + ", age=" + age + ", salary=" + salary + "]";
    }


    public static void main(String[] args) {
        Employee emp = new Employee("John", 30, 5000.0);


        // Serialization
        try (ObjectOutputStream oos=
        new ObjectOutputStream(new FileOutputStream("employee.ser"))) {
            oos.writeObject(emp);
            oos.close();
            System.out.println("Object serialized successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
 }

