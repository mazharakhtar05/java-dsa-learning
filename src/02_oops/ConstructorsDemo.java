package oop;

public class ConstructorsDemo {
    static class car {
        String brand;
        int year;

        void display() {
            System.out.println("Default Constructor Called");
            System.out.println("Brand: " + brand + " Year: " + year);
        }
    }

    static class carAdded {
        String brand;
        int year;

        carAdded(String Brand, int year) {
            this.brand = brand;
            this.year = year;
        }

        void newDisplay() {
            System.out.println("Parameterize Constructor Called");
            System.out.println("Brand: " + brand + " Year: " + year);
        }
    }

    public static void main(String[] args) {
        car c1 = new car();
        c1.brand = "BMW";
        c1.year = 2025;
        c1.display();

        carAdded c2 = new carAdded("Audi", 2024);
        c2.newDisplay();
    }
}
