public class Dashboard {
    private User user;

    public Dashboard(User user) {
        this.user = user;
    }

    public void UserDisplay() {
        if (user != null) {
            System.out.println("\n--- User Details ---");
            System.out.println("Name: " + user.getUsername());
            System.out.println("Age: " + user.getAge());
            System.out.println("Weight: " + user.getWeight());
        } else {
            System.out.println("No user logged in!");
        }
    }
}
