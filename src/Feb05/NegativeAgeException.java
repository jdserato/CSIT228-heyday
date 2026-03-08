package Feb05;

public class NegativeAgeException extends Exception {
    public NegativeAgeException(int age) {
        super("A negative age, " + age + ", is not valid.");
    }
}
