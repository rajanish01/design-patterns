package structural.adapter;

public class PayPalPayment {

    public void sendPayment(String userId, double amountInPaise) {
        System.out.println("Processing payment of " + amountInPaise + " Paise through PayPal for user " + userId + ".");
    }

}
