package structural.facade;

public class WithdrawalService {

    public void withdraw(String accountId, double amount) {
        System.out.println("Withdrawing " + amount + " from account " + accountId);
    }

}
