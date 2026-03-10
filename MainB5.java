import java.util.*;

public class MainB5 {

    public static void main(String[] args) {

        List<User> users = List.of(
                new User("alexander", "alex@gmail.com", "ACTIVE"),
                new User("bob", "bob@yahoo.com", "INACTIVE"),
                new User("charlotte", "charlotte@gmail.com", "ACTIVE"),
                new User("Benjamin", "ben@gmail.com", "ACTIVE"),
                new User("anna", "anna@gmail.com", "ACTIVE"));

        users.stream()
                .sorted(Comparator.comparingInt((User user) -> user.username().length()).reversed())
                .limit(3)
                .map(User::username)
                .forEach(System.out::println);
    }
}