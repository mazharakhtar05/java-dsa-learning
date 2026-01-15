

/**
 * Topic: Inheritance in Java
 * Covers Single, Multi-Level, and Hierarchical inheritance patterns.
 */

// 1. Single Inheritance: singleInheritanceAnimal -> dog
class singleInheritanceAnimal {
    void eat() {
        System.out.println("Animal Is Eating...");
    }
}

class dog extends singleInheritanceAnimal {
    void bark() {
        System.out.println("Dog is barking..");
    }
}

// 2. Multi-Level Inheritance: multiLevelInheritanceAnimal -> Mammal -> otherDog
class multiLevelInheritanceAnimal {
    void eat() {
        System.out.println("Eatinggg....");
    }
}

class Mammal extends multiLevelInheritanceAnimal {
    void walk() {
        System.out.println("walkingggg...");
    }
}

class otherDog extends Mammal {
    void bark() {
        System.out.println("Barking...");
    }
}

// 3. Hierarchical Inheritance: hierarchicalInheritanceAnima -> cat & moreDog
class hierarchicalInheritanceAnima {
    void eat() {
        System.out.println("Animal Is Eating...");
    }
}

class cat extends hierarchicalInheritanceAnima {
    void Meow() {
        System.out.println("Meeeoowww");
    }
}

class moreDog extends hierarchicalInheritanceAnima {
    void bark() {
        System.out.println("Barkinggg...");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        dog d1 = new dog();
        System.out.println("Single Level Inheritance");
        d1.bark();
        d1.eat();
        System.out.println();

        otherDog d2 = new otherDog();
        System.out.println("Multi-Level Inheritance");
        d2.bark();
        d2.eat();
        d2.walk();
        System.out.println();

        moreDog d3 = new moreDog();
        System.out.println("Hierarchical Inheritance");
        d3.bark();
        d3.eat();

        cat c = new cat();
        c.Meow();
        c.eat();
    }
}