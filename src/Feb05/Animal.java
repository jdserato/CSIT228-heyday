package Feb05;

public abstract class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void birthday() {
        int oldAge = age;
        System.out.println("Happy birthday");
        age++;
        assert age > oldAge : "You cannot be younger in your birthday";
    }

    public void setAge(int age) throws NegativeAgeException { // propagator
        if (age < 0) {
            throw new NegativeAgeException(age);
        } // try catch or throws
        this.age = age;

    }
}
