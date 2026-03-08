package Mar05;

import java.util.List;

public class BakerWorker implements Runnable{
    List<String> pileOfBread;

    public BakerWorker(List<String> pileOfBread) {
        this.pileOfBread = pileOfBread;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(5_000);
            } catch (InterruptedException e) {

            }
            synchronized (pileOfBread) {
                pileOfBread.add("Ensaymada");
                pileOfBread.add("Sliced Bread");
                System.out.println("GAVE 2 breads");
                System.out.println(pileOfBread.size());
                pileOfBread.notifyAll();
            }
        }
    }
}
