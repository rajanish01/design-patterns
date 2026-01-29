package behavioural.strategy;

public class StrategyMain {

    public static void main(String[] args) {

        double amount = 100.0;

        PaymentGatewayInterface googlePay = new GooglePay("1234");
        PaymentProcessor googlePayProcessor = new PaymentProcessor(googlePay);
        googlePayProcessor.processPayment(amount);

        System.out.println("-------------------------");

        PaymentGatewayInterface payPal = new PayPal("abc@xyz.com");
        PaymentProcessor payPalProcessor = new PaymentProcessor(payPal);
        payPalProcessor.processPayment(amount);

    }

}
