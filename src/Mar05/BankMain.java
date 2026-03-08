package Mar05;

public class BankMain {
    public static void main(String[] args) {
        BankAccount vince = new BankAccount("Vince", 1000);
        BankAccount hana = new BankAccount("Hana", vince, 200);
        vince.setSecondary(hana);
        CostWorker veco = new CostWorker(vince, 600, "VECO");
        CostWorker mcwd = new CostWorker(hana, 300, "MCWD");
        CostWorker genshin = new CostWorker(vince, 280, "Genshin");
        CostWorker[] workers = {veco, mcwd, genshin};
        DebitWorker salary = new DebitWorker(hana, 2000);
        Thread[] threads = new Thread[workers.length+1];
        for (int i = 0; i < workers.length; i++) {
            threads[i] = new Thread(workers[i]);
        }
        threads[workers.length] = new Thread(salary);
        for (Thread t : threads) {
            t.start();
        }
        System.out.println(vince.getBalance());
    }
}
