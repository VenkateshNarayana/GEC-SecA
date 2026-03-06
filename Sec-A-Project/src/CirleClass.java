import java.lang.Math;

public class CirleClass {
    public static void main(String[] args) {
        float radius;
        double area, circumference;
        radius = 5;

        // using operators
        area = 22.0f / 7.0f * radius * radius;
        circumference = 2 * 22 / 7 * radius;

        System.out.println("Area=" + area);
        System.out.println("Circumference=" + circumference);
        // using Math class
        area = Math.PI * Math.pow(radius, 2);
        circumference = 2 * Math.PI * radius;
        System.out.println("Area=" + area);
        System.out.println("Circumference=" + circumference);
    }
}
