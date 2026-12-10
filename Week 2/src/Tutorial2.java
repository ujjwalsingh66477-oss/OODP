class GrandParent {
    void displayGrand() {
        System.out.println("I am grandparent");
    }
}

class Parent extends GrandParent {
    void displayParent() {
        System.out.println("I am parent");
    }
}

class Child extends Parent {
    void displayChild() {
        System.out.println("I am child");
    }
}

public class Tutorial2 {
    public static void main(String[] args) {
        Child c = new Child();
        c.displayGrand();
        c.displayParent();
        c.displayChild();
    }
}