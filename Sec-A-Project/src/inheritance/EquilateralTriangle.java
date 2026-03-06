package inheritance;

import abstractpack.Shape;

public class EquilateralTriangle extends Shape {
    EquilateralTriangle(float length) {
        this.length = length;
    }

    @Override
    public void area() {
        double area = ((java.lang.Math.sqrt(3.0f)) / 4.0f) * this.length * this.length;
        System.out.printf("\nArea of Equilateral Triangle =" + area);
    }

    @Override
    public void perimeter() {
        System.out.printf("\nPerimeter of Equilateral Triangle =" + 3 * this.length);
    }
    // @Override
    // public final void greetMessage() {
    // System.out.println("Welcome to the Shape Class!!!!");
    // }
}
