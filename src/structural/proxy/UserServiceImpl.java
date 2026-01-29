package structural.proxy;

public class UserServiceImpl implements UserService {

    @Override
    public void getUser(User user, User targetUser) {
        System.out.printf("User %s is accessing data of user %s%n", user.getName(), targetUser.getName());
    }

    @Override
    public void deleteUser(User user, User targetUser) {
        System.out.println("User " + user.getName() + " deleted user " + targetUser.getName());
    }
}
