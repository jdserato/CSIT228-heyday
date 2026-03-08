package Feb26;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NamedRunnable implements Runnable {
    private String name;
    public NamedRunnable(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello " + name);
        int num = sc.nextInt();
        System.out.println("MANA SI THREAD " + name);
    }
}
