/**
 * Topic: Polymorphism (Compile-Time & Runtime)
 * 1. Compile-Time (Method Overloading): Same method name, different parameter lists.
 * 2. Runtime (Method Overriding): Child class redefines parent method; resolved at runtime via dynamic dispatch.
 */
class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

class Payment {
    void pay(double amount) {
        System.out.println("Processing generic payment of Rs. " + amount);
    }
}

class UpiPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " via UPI.");
    }
}

class CardPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " via Credit/Debit Card.");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        // Compile-time polymorphism
        Calculator calc = new Calculator();
        System.out.println("Sum (2 ints): " + calc.add(10, 20));
        System.out.println("Sum (3 ints): " + calc.add(10, 20, 30));
        System.out.println("Sum (2 doubles): " + calc.add(5.5, 4.5));
        System.out.println();

        // Runtime polymorphism (Parent reference holding Child objects)
        Payment p1 = new UpiPayment();
        Payment p2 = new CardPayment();
        p1.pay(500);
        p2.pay(1200);
    }
}