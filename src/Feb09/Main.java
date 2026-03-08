package Feb09;

public class Main {
    public static void main(String[] args) {
        display(5);
        display("Vince");
    }

    static <T> void display(T elem) {
        System.out.println(elem.getClass().getSimpleName() + " " + elem);
    }
}
