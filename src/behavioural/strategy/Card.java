package behavioural.strategy;

public class Card implements  PaymentGatewayInterface {

    private final String cardNumber;
    private final String cvv;
    private final String expiryDate;

    public Card(String cardNumber, String cvv, String expiryDate) {
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Card !");
    }

}
