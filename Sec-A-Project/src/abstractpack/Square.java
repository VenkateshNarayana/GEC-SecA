package abstractpack;

public class Square extends Shape {
    public void area(float length) {
        System.out.println("Area of Square =" + (length * length));
    }

    public void perimeter(float length) {
        System.out.println("Perimeter of Square =" + 4 * length);
    }

}
