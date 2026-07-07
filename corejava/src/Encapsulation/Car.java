package Encapsulation;

public class Car {
    String name;
    int cost;

    // Default constructor
    public Car() {
        System.out.println("inside default constructor");
    }

    // Constructor with cost
    public Car(int cost) {
        this();   // calls default constructor
        System.out.println("inside cost constructor");
        this.cost = cost;
    }

    // Constructor with name
    public Car(String name) {
        this(10000);   // calls cost constructor
        System.out.println("inside name constructor");
        this.name = name;
    }

    // main method to test
    public static void main(String[] args) {
        Car c = new Car("BMW");
        System.out.println("Name: " + c.name);
        System.out.println("Cost: " + c.cost);
    }
}
