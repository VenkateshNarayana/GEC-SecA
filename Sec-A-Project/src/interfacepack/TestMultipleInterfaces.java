package interfacepack;

public class TestMultipleInterfaces {
    public static void main(String[] args) {
        Student student = new Student();
        Developer developer = student; // Upcasting to Developer interface
        SrDeveloper srDeveloper = student; // Upcasting to SrDeveloper interface
        student.code();
        developer.code();
        srDeveloper.code();
    }
}
