package behavioural.strategy;

public class PaymentProcessor {

    private final PaymentGatewayInterface paymentGateway;

    public PaymentProcessor(PaymentGatewayInterface paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void processPayment(double amount) {
        paymentGateway.pay(amount);
    }

}
