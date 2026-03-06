package interfacepack;

public class Student implements Developer, SrDeveloper {
    @Override
    public void code() {
        System.out.printf("\nStudent is coding...");
    }

}
