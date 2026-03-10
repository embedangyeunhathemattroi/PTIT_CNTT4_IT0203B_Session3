import java.util.*;

record User(String username, String email, String status) {
}

public class UserRepositoryB4 {

    public static void main(String[] args) {

        List<User> users = List.of(
                new User("alice", "alice@gmail.com", "ACTIVE"),
                new User("bob", "bob@yahoo.com", "INACTIVE"),
                new User("alice", "alice2@gmail.com", "ACTIVE"),
                new User("charlie", "charlie@gmail.com", "ACTIVE"));

        Set<String> seen = new HashSet<>();

        users.stream()
                .filter(user -> seen.add(user.username()))
                .forEach(System.out::println);
    }
}