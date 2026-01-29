package structural.proxy;

public interface UserService {
    void getUser(User user, User targetUser);

    void deleteUser(User user, User targetUser);
}
