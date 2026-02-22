import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PasswordManager manager = new PasswordManager();

        int choice;

        do {
            System.out.println("\n===== PASSWORD MANAGER =====");
            System.out.println("1. Add Credential");
            System.out.println("2. View All");
            System.out.println("3. Search");
            System.out.println("4. Delete");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> manager.addCredential(sc);
                case 2 -> manager.viewCredentials();
                case 3 -> manager.searchCredential(sc);
                case 4 -> manager.deleteCredential(sc);
                case 5 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice");
            }

        } while (choice != 5);
    }
}
