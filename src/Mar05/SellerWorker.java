package Mar05;

import java.util.List;

public class SellerWorker implements Runnable{
    final List<String> pileOfBreads;
    int id;

    public SellerWorker(int id, List<String> pileOfBreads) {
        this.id = id;
        this.pileOfBreads = pileOfBreads;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (pileOfBreads) {
                if (pileOfBreads.isEmpty()) {
                    try {
                        pileOfBreads.wait();
                    } catch (InterruptedException e) {

                    }
                    pileOfBreads.removeFirst();
                }
            }
            System.out.println(id + " is SELLING a bread");
            System.out.println(pileOfBreads.size());
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {

            }
        }
    }
}
