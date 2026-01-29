package structural.adapter;

public class AdapterMain {

    public static void main(String[] args) {
        // Using PayPalPayment with Adapter
        PayPalPayment payPalPayment = new PayPalPayment();
        PaymentProcessor payPalAdapter = new PayPalPaymentAdapter(payPalPayment);
        payPalAdapter.pay(1500); // Paying 1500 INR

        System.out.println("-----------------------------");

        // Using StripePayment directly
        StripePayment stripePayment = new StripePayment();
        StripePaymentAdapter stripeAdapter = new StripePaymentAdapter(stripePayment);
        stripeAdapter.pay(3000); // Paying 3000 INR
    }

}
