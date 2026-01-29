package behavioural.strategy;

public class PayPal implements PaymentGatewayInterface {

    private final String email;

    public PayPal(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using PayPal !");
    }

}
