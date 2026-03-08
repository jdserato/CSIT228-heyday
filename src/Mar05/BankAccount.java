package Mar05;

public class BankAccount {
    private String name;
    public BankAccount secondary;
    private double balance;

    public void setSecondary(BankAccount secondary) {
        this.secondary = secondary;
    }

    public BankAccount(String name, BankAccount secondary, double balance) {
        this.name = name;
        this.secondary = secondary;
        this.balance = balance;
    }

    public BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    synchronized public boolean withdraw(double amount) {
        System.out.println("WITHDRAW");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {

        }
        synchronized (secondary) {
            System.out.println("WITHDRAWING");
            if (balance >= amount) {
                balance -= amount;
                System.out.println("BALANCE: " + getBalance());
                return true;
            }
            return false;
        }
    }

    synchronized public void deposit(double amount) {
        System.out.println("DEPOSITING");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {

        }
        synchronized (secondary) {
            balance += amount;
        }
    }
}
