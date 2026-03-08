package Feb26;

public class CompositeRunnable implements Runnable{
    private int start, end;
    public static int count;
    public CompositeRunnable(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        for (int i = start; i <= end; i++) {
            boolean flag = false;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    count = count + 1;
                    break;
                }
            }
        }
        System.out.println("COUNT FOR THREAD " + start + ": " + count);
    }
}
