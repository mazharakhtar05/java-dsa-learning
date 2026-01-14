package oop;

/**
 * Topic: Encapsulation (Data Hiding & Controlled Access)
 * Keeps fields private and exposes public getter/setter methods with validation.
 */
class account {
    private double Balance;

    // Setter enforces validation rule before modifying private state
    public void setBalance(double Balance) {
        if (Balance >= 0) {
            this.Balance = Balance;
        } else {
            System.out.println("Error: Negative Balance not allowed");
        }
    }

    // Getter provides controlled read access
    public double getBalance() {
        return Balance;
    }
}

public class Encapsulation {
    public static void main(String[] args) {

        account acc = new account();
        acc.setBalance(20000);
        System.out.println("Balance : " + acc.getBalance());
    }
}