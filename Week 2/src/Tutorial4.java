class Shape {
    String color;

    Shape(String c) {
        color = c;
    }

    void printArea() {
        System.out.println("Area of Shape");
    }
}

class Rectangle extends Shape {
    double length;
    double width;

    Rectangle(String c, double l, double w) {
        super(c);
        length = l;
        width = w;
    }

    void printArea() {
        System.out.println("Rectangle Color: " + color);
        System.out.println("Rectangle Area: " + (length * width));
    }
}

class Square extends Shape {
    double side;

    Square(String c, double s) {
        super(c);
        side = s;
    }

    void printArea() {
        System.out.println("Square Color: " + color);
        System.out.println("Square Area: " + (side * side));
    }
}

public class Tutorial4 {
    public static void main(String[] args) {

        Rectangle r = new Rectangle("Blue", 10, 5);
        Square s = new Square("Red", 4);

        r.printArea();
        s.printArea();
    }
}0