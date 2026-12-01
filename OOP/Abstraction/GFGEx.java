package OOP.Abstraction;

abstract class Shape {
    String color;

    Shape(String color) {
        this.color = color;
    }

    abstract double area();

    void getColor() {
        System.out.println("Color : "+color);
    }
}

class Circle extends Shape {
    int radius;

    Circle(String color, int radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    double area() {
        return 3.14 * radius * radius;
    }
}

public class GFGEx {
    public static void main(String[] args) {
        Shape circle = new Circle("Green", 6);
        circle.getColor();
        System.out.println("Area : "+circle.area());
    }
}
