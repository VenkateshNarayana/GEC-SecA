package interfacepack;

public interface Payment {
    void pay(double amount);// abstact method

    default void displayPaymentDetails() {
        System.out.println("Payment Details: Generic Payment Method");
    }
}
