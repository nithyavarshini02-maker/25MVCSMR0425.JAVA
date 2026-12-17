package week1.basics;

class Bank {
    int balance;

    void deposit(int a) {
        balance = balance + a;
    }

    void checkbalance() {
        System.out.println(balance);
    }

    void withdraw(int a) {
        if (balance >= a) {
            balance = balance - a;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class BankExample {
    public static void main(String[] args) {
        Bank obj = new Bank();

        obj.deposit(1000);
        obj.checkbalance();

        obj.withdraw(500);
        obj.checkbalance();
    }
}