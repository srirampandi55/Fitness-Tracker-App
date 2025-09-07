import java.util.*;

public class UserRegistration {
    private List<User> users = new ArrayList<>();
    private Scanner scan;

    public UserRegistration(Scanner scan) {
        this.scan = scan;
    }
    public User Login() {
        System.out.println("Enter your Username: ");
        String username = scan.nextLine();
        System.out.println("Enter your Password: ");
        String password = scan.nextLine();
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                System.out.println("Login Successful! Welcome, " + username);
                return user;
            }
        }
        System.out.println("Invalid username or password. Try again.");
        return null;
    }
    public void SignUp() {
        System.out.println("Enter your Name: ");
        String username = scan.nextLine();
        System.out.println("Enter your age: ");
        int age = scan.nextInt();
        System.out.println("Enter your weight: ");
        int weight = scan.nextInt();
        scan.nextLine();
        System.out.println("Enter Your Password: ");
        String password = scan.nextLine();
        User user = new User(username, age, password, weight);
        users.add(user);
        System.out.println("Sign up successful! You can now log in.");
    }
}
