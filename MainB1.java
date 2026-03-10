// Tạo record User gồm username, email, status
record User(String username, String email, String status) {
}

public class MainB1 {

    public static void main(String[] args) {

        // Tạo 3 User
        User user1 = new User("alice", "alice@gmail.com", "ACTIVE");
        User user2 = new User("bob", "bob@gmail.com", "INACTIVE");
        User user3 = new User("charlie", "charlie@gmail.com", "ACTIVE");

        // In danh sách user
        System.out.println(user1);
        System.out.println(user2);
        System.out.println(user3);
        System.out.println(user1.username() + " - " + user1.status());
        System.out.println(user2.username() + " - " + user2.status());
        System.out.println(user3.username() + " - " + user3.status());
    }
}