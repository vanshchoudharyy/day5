package day5;

public class BankAccount {

    private double balance;

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
            return;
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance");
            return;
        }
        balance -= amount;
    }

    public static void main(String[] args) {
        BankAccount acc = new BankAccount();

        acc.deposit(1000);
        System.out.println(acc.getBalance());

        acc.withdraw(300);
        System.out.println(acc.getBalance());

        acc.withdraw(800);
        System.out.println(acc.getBalance());

        acc.deposit(-50);
        acc.withdraw(-20);
    }
}
