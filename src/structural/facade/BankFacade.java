package structural.facade;

public class BankFacade {

    private final AccountService accountService;
    private final WithdrawalService withdrawalService;
    private final SecurityService securityService;

    public BankFacade() {
        this.accountService = new AccountService();
        this.withdrawalService = new WithdrawalService();
        this.securityService = new SecurityService();
    }

    public void withdrawMoney(String accountId, String pin, double amount) {
        if (securityService.authenticate(accountId, pin)) {
            if (accountService.hasSufficientFunds(accountId, amount)) {
                withdrawalService.withdraw(accountId, amount);
                System.out.println("Withdrawal of " + amount + " from account " + accountId + " completed successfully.");
            } else {
                System.out.println("Insufficient funds in account " + accountId + ".");
            }
        } else {
            System.out.println("Authentication failed for account " + accountId + ".");
        }
    }

}
