package Mar02;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SingleWordCount {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("bigfile.txt"))) {
            String line;
            int count = 0;
            long begin = System.currentTimeMillis();
            while ((line = br.readLine()) != null) {
                count += line.trim().split("\\s+").length;
            }
            long end = System.currentTimeMillis();
            System.out.println("TIME = " + (end-begin));
            System.out.println("COUNT = " + count);
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }
}
