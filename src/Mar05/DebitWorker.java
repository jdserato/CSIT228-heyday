package Mar05;

public class DebitWorker implements Runnable {
    BankAccount account;
    double amount;

    public DebitWorker(BankAccount account, double amount) {
        this.account = account;
        this.amount = amount;
    }

    @Override
    public void run() {
            account.deposit(amount);
        System.out.println("SUCCESS " + account.getBalance());
    }
}
