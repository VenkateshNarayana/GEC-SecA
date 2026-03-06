package interfacepack;

public class StudentCoder implements Developer, SrDeveloper {
    @Override
    public void code() {
        // overriding both Sr Developer and Developer
        // System.out.printf("\nStudent coder is coding");
        // implementing Developers code
        // Developer.super.code();
        // implementing SrDevelopers code
        SrDeveloper.super.code();
    }

}
