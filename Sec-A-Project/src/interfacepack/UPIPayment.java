package interfacepack;

public class UPIPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.printf("\nPayment of %.2f made through UPI.", amount);
    }

    public void displayUPIDetails() {
        System.out.println("\nUPI ID: user@bank");
    }
}
