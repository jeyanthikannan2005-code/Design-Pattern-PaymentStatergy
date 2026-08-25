package paymentstrategy;

public class NetBankingPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {

        System.out.println("Payment Method: Net Banking");
        System.out.println("Amount Paid: ₹" + amount);
        System.out.println("Payment processed successfully through Net Banking.");
    }
}
