package Mar02;

public class Main {
    public static void main(String[] args) {
        int n = 500_000;
        int count = 0;
        long begin = System.currentTimeMillis();
        for (int i = 2; i <= n; i++) {
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    count++;
                    break;
                }
            }
        }
        long end = System.currentTimeMillis();
        System.out.println("TIME = " + (end-begin));
        System.out.println("COUNT = " + count);
    }
}
