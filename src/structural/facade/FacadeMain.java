package structural.facade;

public class FacadeMain {

    public static void main(String[] args) {
        BankFacade bankFacade = new BankFacade();
        bankFacade.withdrawMoney("123456", "7890", 500.0);
    }

}
