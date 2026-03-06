package inheritance;

import abstractpack.Shape;

public class Trapazium extends Shape {
    public void area() {
        System.out.println("Area of Trapezium");
    }

    @Override
    public void perimeter() {
        System.out.println("Perimeter of Trapezium =" + 4 * length);
    }

}
