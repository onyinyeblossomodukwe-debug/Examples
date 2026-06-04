public class Bird  {

    private String name;
   private String color;
   private int WingSpan;


    public Bird(String name, String color, int WingSpan) {
            this.name = name;
            this.color= color;
            this.WingSpan = WingSpan;
 }
   

public void fly() {
    System.out.println(getName() + " is flying with a WingSpan of " + WingSpan + " cm. ");
 }

public void sing() {
      System.out.println(name + " is singing.");
 }


public void eat() {
    System.out.println(name + " is eating.");
 }

// Create getters and setters for the feilds
public String getName()  {
   return name;
 }


public void setName(String name) {
    this.name = name;
 }


 
public void setColor(String color)  {
    this.color = color;
 }


public int getWingSpan() {
    return WingSpan;
 }


public void setWingSpan(int WingSpan) {
    this.WingSpan = WingSpan;
  }


} 