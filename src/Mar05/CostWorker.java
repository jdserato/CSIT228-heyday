package Mar05;

public class CostWorker implements Runnable{
    BankAccount account;
    int amount;
    String merchant;

    public CostWorker(BankAccount account, int amount, String merchant) {
        this.account = account;
        this.amount = amount;
        this.merchant = merchant;
    }

    @Override
    public void run() {
        System.out.println(merchant + ": " + account.withdraw(amount));
    }
}
