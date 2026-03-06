package classesandobjects;

public class ClassVsInstance {
    int instanceVar1;
    String instanceVar2;
    static int classVar;

    ClassVsInstance() {
        instanceVar1 = -1;
        instanceVar2 = "not specified";
    }

    public static void displayClassVariable() {
        System.out.println("Class Variable:" + instanceCount);
        // classVar = 100;//disallowed

    }

    public void displayInstance() {
        System.out.println("Instance Variable 1:" + instanceVar1);
        System.out.println("Instance Variable 2:" + instanceVar2);
        System.out.println("Class Variable:" + classVar);
    }

    public static void main(String[] args) {
        ClassVsInstance cvObj1 = new ClassVsInstance();
        cvObj1.displayInstance();
    }
}
