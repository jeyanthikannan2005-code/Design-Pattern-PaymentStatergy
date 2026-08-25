package paymentstrategy;

public class UPIPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {

        System.out.println("Payment Method: UPI");
        System.out.println("Amount Paid: ₹" + amount);
        System.out.println("Payment processed successfully through UPI.");
    }
}
