package structural.facade;

public class SecurityService {

    public boolean authenticate(String accountId, String pin) {
        System.out.println("Authenticating account " + accountId + " with provided PIN.");
        return true;
    }

}
