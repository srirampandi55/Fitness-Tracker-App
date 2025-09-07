import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        UserRegistration u1 = new UserRegistration(scan);
        System.out.println("----Welcome to the Fitness Tracker Application----");

        boolean option = true;
        while(option){
            System.out.println("\n--menu--");
            System.out.println("1. Login");
            System.out.println("2. Signup");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = scan.nextInt();
            scan.nextLine();
            switch (choice){
                case 1 :
                    User loggedInUser = u1.Login();
                    if (loggedInUser != null) {
                        Dashboard d2 = new Dashboard(loggedInUser);
                        d2.UserDisplay();
                    }
                    break;
                case 2:
                    u1.SignUp();
                    break;
                case 3:
                    option = false;
                    System.out.println("Exiting..");
                    break;
                default:
                    System.out.println("Invalid choice... Try again");
            }
        }

    }
}