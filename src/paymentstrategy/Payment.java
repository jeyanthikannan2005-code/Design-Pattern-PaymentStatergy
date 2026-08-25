package paymentstrategy;

public class Payment {

    private PaymentMethod paymentMethod;

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void makePayment(double amount) {

        if (paymentMethod != null) {
            paymentMethod.pay(amount);
        } else {
            System.out.println("Please select a payment method.");
        }
    }
}