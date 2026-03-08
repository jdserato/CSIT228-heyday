package Feb05;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int num;
        try {
            Animal a = new Cat("Vince", 3);
            a.birthday();
            System.out.println(a.getAge());
            System.out.println("Continues to run");
            num = sc.nextInt();
            if (num < 0) {
                throw new NegativeAgeException(num);
            }
            System.out.println("Your age is " + num);
        } catch (InputMismatchException e) {
            System.err.println(e.getMessage());
            System.out.println("Invalid input.");
        } catch (ArithmeticException | NegativeAgeException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Thank you for using my software");
        }
    }
}
