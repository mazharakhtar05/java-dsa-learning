package oop;

/**
 * Topic: 'static' and 'final' Keywords
 * - static: Belongs to the class rather than individual instances (shared memory).
 * - final: Prevents reassignment (variables), overriding (methods), or inheritance (classes).
 */
class Student {
    String name;
    static String college = "PSIT Kanpur"; // Shared across all Student objects
    final int rollNumber;                   // Must be initialized once; cannot be modified later

    Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    static void changeCollege(String newCollege) {
        college = newCollege;
    }

    void display() {
        System.out.println("Roll No: " + rollNumber + " | Name: " + name + " | College: " + college);
    }
}

public class StaticAndFinalKeyword {
    public static void main(String[] args) {
        Student s1 = new Student("Aman", 101);
        Student s2 = new Student("Riya", 102);

        s1.display();
        s2.display();

        // Changing static variable updates it for all instances
        Student.changeCollege("AKTU");
        System.out.println("\nAfter updating static college:");
        s1.display();
        s2.display();
    }
}