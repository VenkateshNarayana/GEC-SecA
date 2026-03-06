package abstractpack;

public abstract class Shape {
    protected float length;
    protected float breadth;
    protected float radius;

    public Shape() {
        length = breadth = radius = 0;
    }

    public Shape(float length) {
        this.length = this.radius = length;
    }

    public Shape(float length, float breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public final void greetMessage() {
        System.out.println("Welcome to the Shape Class!!!!");
    }

    public abstract void area();
    // {
    // System.out.printf("\nGo find for yourself.");
    // }

    public void perimeter() {
        System.out.printf("\nI dont know how to do it");
    }

    public void circumference() {
        System.out.printf("\nThats too easy anybody can tell you");
    }
}
