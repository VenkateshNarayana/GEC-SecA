package interfacepack;

public class NetBanking implements Payment {
    @Override
    public void pay(double amount) {
        System.out.printf("\nPayment of %.2f made through Net Banking.", amount);
    }

}
