package Generics;

public class Box<T> {
    private T value;



    public void set(T value) {
        this.value = value;
    }


    public T get() {
        return value;
    }





    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>();
        intBox.set(123);
        System.out.println("Integer value: " + intBox.get());


        Box<String> strBox = new Box<>();
        strBox.set("Hello");
        System.out.println("String value: " + strBox.get());



        Box<Boolean> boolBox = new Box<>();
        boolBox.set(true);
        System.out.println("Boolean value: " + boolBox.get());
    }
}

