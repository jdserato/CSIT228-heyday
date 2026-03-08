package Mar05;

import java.util.ArrayList;
import java.util.List;

public class BakeryMain {
    public static void main(String[] args) {
        List<String> pileOfBread = new ArrayList<>();
        BakerWorker bw1 = new BakerWorker(pileOfBread);
        BakerWorker bw2 = new BakerWorker(pileOfBread);
        SellerWorker sw1 = new SellerWorker(1, pileOfBread);
        SellerWorker sw2 = new SellerWorker(2, pileOfBread);
        Runnable[] runnables = {bw1, sw1, sw2};
        Thread[] threads = new Thread[runnables.length];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(runnables[i]);
        }
        for (Thread t : threads) {
            t.start();
            t.interrupt();
        }
    }
}
