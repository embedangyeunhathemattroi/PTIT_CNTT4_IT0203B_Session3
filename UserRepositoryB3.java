import java.util.*;

public class UserRepositoryB3 {
    private List<User> users = List.of(
            new User("alice", "alice@gmail.com", "ACTIVE"),
            new User("bob", "bob@yahoo.com", "INACTIVE"),
            new User("charlie", "charlie@gmail.com", "ACTIVE"));

    // tim user theo username
    public Optional<User> findUserByUsername(String username) {
        return users.stream().filter(user -> user.username().equalsIgnoreCase(username)).findFirst();

    }
    // Trong main, tìm user "alice".
    // Nếu tồn tại: Welcome alice; Nếu không: Guest login

    public class MainB3 {
        public static void main(String[] args) {
            UserRepositoryB3 repo = new UserRepositoryB3();
            Optional<User> result = repo.findUserByUsername("alice");

            result.ifPresent(user -> System.out.println("Welcome" + user.username()));
            System.out.println(
                    result.map(user -> "Welcome " + user.username())
                            .orElse("Guest login"));

        }
    }
}