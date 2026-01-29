package structural.proxy;

public class UserServiceProxy implements UserService {

    private final UserService realService;

    public UserServiceProxy(UserService realService) {
        this.realService = realService;
    }

    @Override
    public void getUser(User user, User targetUser) {
        realService.getUser(user, targetUser);
    }

    @Override
    public void deleteUser(User user, User targetUser) {
        if (user.getRole().equals(Role.ADMIN)) {
            realService.deleteUser(user, targetUser);
        } else {
            System.out.printf("Access Denied for %s: Only ADMIN users can delete users.\n", user.getName());
        }
    }
}
