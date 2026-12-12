package corejava_test;

class Shape {
    void calculateArea() {
        System.out.println("Calculating area");
    }
}

class Rectangle extends Shape {
    int length = 10;
    int breadth = 5;

    @Override
    void calculateArea() {
        System.out.println("Rectangle Area:"+ (length * breadth));
    }
}
class Circle extends Shape {
    double radius = 5;

    @Override
    void calculateArea() {
        System.out.println("Circle Area:"+ (3.14 * radius * radius));
    }
}

public class RuntimePolymorphism_7 {
    public static void main(String[] args) {

        Shape obj;

        obj = new Rectangle();
        obj.calculateArea();

        obj = new Circle();
        obj.calculateArea();
    }
}
