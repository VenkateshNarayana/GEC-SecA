package classesandobjects;

public class TestingConstructs {
    public static void main(String[] args) {
        int j = 0;
        for (int i = 0; i < 5; i++)
            ;
        {
            System.out.println(i, j++);
        }
        System.out.println("i=" + i + "j=" + j);
    }
}
