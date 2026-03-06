package inheritance;

import abstractpack.Shape;

public class Circle extends Shape {
    Circle(float radius) {
        this.radius = radius;
    }

    @Override
    public void area() {
        System.out.println("\nArea of Circle= " + java.lang.Math.PI * (radius * radius));
    }

    @Override
    public void circumference() {
        System.out.println("Circumference of circle= " + 2 * java.lang.Math.PI * radius);
    }

}
