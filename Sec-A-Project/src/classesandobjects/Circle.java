package classesandobjects;

public class Circle {
    public float radius;
    private double circumference;
    private double area;

    // with parameters
    Circle(float radius) {
        this.radius = radius;
    }

    // without parameter
    Circle() {
        radius = 0.0f;
    }

    public void computeArea() {
        area = java.lang.Math.PI * radius * radius;
        System.out.println("Area of Cirlce:" + area);
    }

    public void computeCircumference() {
        circumference = 2 * java.lang.Math.PI * radius;
        System.out.println("Circumference of cirlce:" + circumference);
    }

    public static void greetMessage() {
        System.out.println("WELCOME to JAVA programming");
    }
}
