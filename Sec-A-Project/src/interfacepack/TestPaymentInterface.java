package interfacepack;

public class TestPaymentInterface {
    public static void main(String[] args) {
        Payment payment = new UPIPayment();
        // UPIPayment upiPayment = new UPIPayment();

        payment.pay(100.0);
        // upiPayment.pay(200.0);
        // upiPayment.displayUPIDetails();

        Payment netBankingPayment = new NetBanking();
        netBankingPayment.pay(150.0);
    }
}
