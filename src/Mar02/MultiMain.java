package Mar02;

public class MultiMain {
    public static void main(String[] args) {
        int thr = 9;
        int n = 500_000;
        int div = n / thr;
        CompositeWorker[] workers = new CompositeWorker[thr];
        for (int i = 0; i < thr; i++) {
            workers[i] = new CompositeWorker(div*i+1, i==thr-1?n:div*(i+1));
        }
        Thread[] threads = new Thread[thr];
        for (int i = 0; i < thr; i++) {
            threads[i] = new Thread(workers[i]);
        }
        long begin = System.currentTimeMillis();
        for (Thread t : threads) {
            t.start();
        }
        int count = 0;
        for (int i = 0; i < thr; i++) {
            try {
                threads[i].join();
                count += workers[i].getCount();
            } catch (InterruptedException e) {

            }
        }
        long end = System.currentTimeMillis();
        System.out.println("TIME = " + (end-begin));
        System.out.println("COUNT = " + count);
    }
}
