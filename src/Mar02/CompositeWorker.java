package Mar02;

public class CompositeWorker implements Runnable {
    private int start, end;
    private int count;

    public CompositeWorker(int start, int end) {
        this.start = start;
        this.end = end;
        count = 0;
    }

    public int getCount() {
        return count;
    }

    @Override
    public void run() {
        for (int i = start; i <= end; i++) {
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    count++;
                    break;
                }
            }
        }
    }
}
