interface Swimable {
    void swim();
}

interface Flyable {
    void fly();
}

class Duck10 implements Swimable, Flyable {
    @Override
    public void swim() {
        System.out.println("Duck is swimming.");
    }

    @Override
    public void fly() {
        System.out.println("Duck is flying.");
    }
}

public class q10 {
    public static void main(String[] args) {
        Duck10 d = new Duck10();
        d.swim();
        d.fly();
    }
}