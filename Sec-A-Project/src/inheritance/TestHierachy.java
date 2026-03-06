package inheritance;

public class TestHierachy {
    public static void main(String[] args) {

        EquilateralTriangle eqObj1 = new EquilateralTriangle(10.0f);
        // eqObj1.length = 10.0f;
        eqObj1.area();
        eqObj1.perimeter();
        eqObj1.circumference();

        // Rectangle rectObj1 = new Rectangle(10.0f, 20.0f);
        // rectObj1.area();
        // rectObj1.perimeter();
        // rectObj1.circumference();
        // MyUtility muObj1 = new MyUtility();
        // MyUtility.isStrong();
        // MyUtility.maxOf3(56, 45, 156);
        // Circle cirObj1 = new Circle(5.0f);
        // cirObj1.area();
        // cirObj1.perimeter();
        // cirObj1.circumference();

        // Square sqObj1 = new Square();
        // sqObj1.area(5.0f);
        // sqObj1.perimeter(5.0f);

        // Shape shpObj[] = { new Rectangle(5.0f, 6.0f), new Square(), new Circle(5.0f)
        // };
        // for (int i = 0; i < shpObj.length; i++) {
        // shpObj[i].area();
        // }

    }
}
