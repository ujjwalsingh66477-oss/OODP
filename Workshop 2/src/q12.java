interface A{
    default void show() {
        System.out.println("Show from interface A");
    }
}

interface B {
    default void show() {
        System.out.println("Show from interface B");
    }
}

class C implements A, B {
    @Override
    public void show() {
        A.super.show();   
        B.super.show();   
        System.out.println("Show from class C");
    }
}

public class q12 {
    public static void main(String[] args) {
        C c = new C();
        c.show();
    }
}