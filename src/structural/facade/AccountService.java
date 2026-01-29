package structural.facade;

public class AccountService {

    public boolean hasSufficientFunds(String accountId, double amount) {
        System.out.println("Checking if account " + accountId + " has sufficient funds for amount: " + amount);
        return true;
    }

}
