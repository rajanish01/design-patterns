package structural.adapter;

public class StripePaymentAdapter implements PaymentProcessor {

    private final StripePayment stripePayment;

    public StripePaymentAdapter(StripePayment stripePayment) {
        this.stripePayment = stripePayment;
    }

    @Override
    public void pay(double amountInINR) {
        // Convert INR to USD (assuming 1 USD = 75 INR for this example)
        double amountInUSD = amountInINR / 75;
        stripePayment.makePayment("abc@xyz.com", amountInUSD);
    }

}
