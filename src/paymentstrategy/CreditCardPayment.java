package paymentstrategy;

public class CreditCardPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {

        System.out.println("Payment Method: Credit Card");
        System.out.println("Amount Paid: ₹" + amount);
        System.out.println("Payment processed successfully using Credit Card.");
    }
}
