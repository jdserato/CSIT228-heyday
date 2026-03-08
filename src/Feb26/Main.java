package Feb26;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static int count = 0;
    public static void main(String[] args) {
        List<Thread> threads = new ArrayList<>();
        long start = System.currentTimeMillis();
        int thr = 20;
        int division = 500_000 / thr;
        for (int i = 0; i < thr; i++) {
            threads.add(new Thread(new CompositeRunnable(division*i+1, division*(i+1))));
        }
        for (Thread t : threads) {
            t.start();
        }
        for (Thread t : threads) {
            try {
//                System.out.println(t.getState());
                t.join();
//                System.out.println(t.getState());
            } catch (InterruptedException e) {
            }
        }
        long end = System.currentTimeMillis();
        System.out.println("\nTOTAL TIME = " + (end - start));
//        System.out.println("COUNT MAIN = " + count);
        System.out.println("COUNT RUNNABLE = " + CompositeRunnable.count);
    }
}
