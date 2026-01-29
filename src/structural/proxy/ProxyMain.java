package structural.proxy;

public class ProxyMain {

    public static void main(String[] args) {
        User adminUser = new User("Alice", Role.ADMIN);
        User regularUser = new User("Bob", Role.USER);
        User targetUser = new User("Charlie", Role.USER);

        UserService userService = new UserServiceImpl();
        UserService proxyService = new UserServiceProxy(userService);

        proxyService.getUser(adminUser, targetUser);
        proxyService.deleteUser(adminUser, targetUser);

        System.out.println("---------------------------");

        proxyService.getUser(regularUser, targetUser);
        proxyService.deleteUser(regularUser, targetUser);
    }

}
