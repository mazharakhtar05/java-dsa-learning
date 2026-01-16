package oop;

/**
 * Topic: Abstraction via Abstract Classes and Interfaces
 * - Abstract Class: Partial abstraction (can have abstract methods + concrete methods/fields).
 * - Interface: Full contract abstraction; supports multiple inheritance in Java.
 */
abstract class Shape {
    String color;

    Shape(String color) {
        this.color = color;
    }

    // Abstract method (no body — subclasses must implement)
    abstract double area();

    // Concrete method shared by all subclasses
    void displayColor() {
        System.out.println("Shape color: " + color);
    }
}

interface Drawable {
    void draw();
}

class Circle extends Shape implements Drawable {
    double radius;

    Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Circle of radius " + radius);
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Circle c = new Circle("Blue", 5.0);
        c.displayColor();
        c.draw();
        System.out.printf("Area: %.2f%n", c.area());
    }
}