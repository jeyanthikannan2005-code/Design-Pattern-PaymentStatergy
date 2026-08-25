package paymentstrategy;

public class PaymentStrategy {

    public static void main(String[] args) {

        Payment payment = new Payment();

        System.out.println("----- UPI PAYMENT -----");

        payment.setPaymentMethod(new UPIPayment());
        payment.makePayment(1000);

        System.out.println();

        System.out.println("----- CREDIT CARD PAYMENT -----");

        payment.setPaymentMethod(new CreditCardPayment());
        payment.makePayment(2000);

        System.out.println();

        System.out.println("----- NET BANKING PAYMENT -----");

        payment.setPaymentMethod(new NetBankingPayment());
        payment.makePayment(3000);
    }
}