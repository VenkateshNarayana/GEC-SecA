package interfacepack;

public class TestMultipleInheritance {
    public static void main(String[] args) {
        StudentCoder stdObj = new StudentCoder();
        // stdObj.code();
        // stdObj.dance();
        // stdObj.play();
        // SrDeveloper srObj = stdObj;
        // srObj.dance();
        // srObj.play(); // Sr Developer doesnt has play

        Developer dvObj = stdObj;
        dvObj.play();
        dvObj.code();
        dvObj.dance(); // Developer doesnt has dance

    }
}
