package day5;

public class User {

    private static int totalUsers = 0;
    private String name;

    public User(String name) {
        this.name = name;
        totalUsers++;
    }

    public static int getTotalUsers() {
        return totalUsers;
    }

    public static void main(String[] args) {

        User u1 = new User("A");
        User u2 = new User("B");
        User u3 = new User("C");

        System.out.println(User.getTotalUsers());
    }
}
