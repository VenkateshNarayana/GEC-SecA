package classesandobjects;

public class ClassUseStatic {
    private static int instanceCount;

    ClassUseStatic() {
        instanceCount++;
    }

    public static void showInstance() {
        System.out.println("No of objects created:" + instanceCount);
    }

    public static void main(String[] args) {
        ClassUseStatic myObj1 = new ClassUseStatic();
        ClassUseStatic myObj2 = new ClassUseStatic();
        ClassUseStatic myObj3 = new ClassUseStatic();

        ClassUseStatic.showInstance();
    }
}
