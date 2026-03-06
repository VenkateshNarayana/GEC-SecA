package abstractpack;

public class Rectangle extends Shape {
    public Rectangle(float length, float breadth) {
        super(length, breadth);
    }

    @Override
    public void area() {
        greetMessage();
        float area = length * breadth;
        System.out.println("\nArea of Rectangle:" + area);
    }

    @Override
    public void perimeter() {
        greetMessage();
        float perimeter = 2 * (length + breadth);
        System.out.println("Perimeter of Rectangle:" + perimeter);
    }

}
