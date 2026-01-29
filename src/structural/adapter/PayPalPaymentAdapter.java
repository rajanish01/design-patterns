package structural.adapter;

public class PayPalPaymentAdapter implements PaymentProcessor{

    private final PayPalPayment payPalPayment;

    public PayPalPaymentAdapter(PayPalPayment payPalPayment) {
        this.payPalPayment = payPalPayment;
    }

    public void pay(double amountInINR) {
        double amountInPaise = amountInINR * 100; // Convert INR to Paise
        payPalPayment.sendPayment("123fc3f", amountInPaise);
    }

}
