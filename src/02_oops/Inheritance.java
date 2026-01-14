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
    }
}
