class Animal {
    String name;
    double weight;
    String color;
    int age;
}

class Dog extends Animal {
    String breed;
    boolean isIndoor;

    Dog(String n, double w, String c, int a, String b, boolean door) {
        name = n;
        weight = w;
        color = c;
        age = a;
        breed = b;
        isIndoor = door;
    }

    void display() {
        System.out.println("Dog Details:");
        System.out.println("Name: " + name + "\nWeight: " + weight + "\nColor: " + color + "\nAge: " + age + "\nBreed: " + breed + "\nIs Indoor: " + isIndoor);
    }
}

class Cat extends Animal {
    double height;

    Cat(String n, double w, String c, int a, double h) {
        name = n;
        weight = w;
        color = c;
        age = a;
        height = h;
    }

    void display() {
        System.out.println("Cat Details:");
        System.out.println("Name: " + name + "\nWeight: " + weight + "\nColor: " + color + "\nAge: " + age + "\nHeight: " + height);
    }
}

public class Tutorial3 {
    public static void main(String[] args) {

        Dog d = new Dog("Tommy", 15.5, "Brown", 3, "German Shepherd", true);

        Cat c = new Cat("Kitty", 4.5, "White", 2, 1.5);

        d.display();
        c.display();
    }
}