package structural.adapter;

public class StripePayment {

    public void makePayment(String email, double amountInUSD) {
        System.out.println("Processing payment of $" + amountInUSD + " through Stripe for email - ." + email);
    }

}
