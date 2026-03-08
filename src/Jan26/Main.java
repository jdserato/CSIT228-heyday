package Jan26;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class Main {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("hello.txt"));
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
    }
}
