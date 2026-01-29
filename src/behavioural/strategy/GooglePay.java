package behavioural.strategy;

public class GooglePay implements PaymentGatewayInterface {

    private final String pin;

    public GooglePay(String pin) {
        this.pin = pin;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Google Pay !");
    }
}
