/**
 * Topic: Classes, Objects, and Constructors
 * Demonstrates object instantiation, default constructors, and parameterized constructors.
 */
class Car {
    String brand;
    int year;

    void display() {
        System.out.println("Brand " + brand + " Year " + year);
    }
}

class motorcycle {
    String brand;
    String model;

    // Explicit no-argument (default) constructor
    motorcycle() {
        System.out.println("Default constructor is called");
    }

    void display() {
        System.out.println("Brand:" + brand + " Model: " + model);
    }
}

class newMotorcycle {
    String model;
    String brand;

    // Parameterized constructor using 'this' to distinguish instance fields from parameters
    newMotorcycle(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    void display() {
        System.out.println("Brand:" + brand + " Model: " + model);
    }
}

public class ClassesAndObjects {
    public static void main(String[] args) {

        Car c1 = new Car();
        c1.brand = "Toyata";
        c1.year = 2;
        c1.display();

        motorcycle m1 = new motorcycle();
        m1.brand = "Pulsar";
        m1.model = "NS160";
        m1.display();

        newMotorcycle m2 = new newMotorcycle("Pulsar", "NS160");
        m2.display();
    }
}