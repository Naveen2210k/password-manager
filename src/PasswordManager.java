import java.util.ArrayList;
import java.util.Scanner;

public class PasswordManager {

    ArrayList<Credential> list = new ArrayList<>();

    // simple encryption
    private String encrypt(String password) {
        String result = "";
        for (char c : password.toCharArray()) {
            result += (char)(c + 2);
        }
        return result;
    }

    private String decrypt(String password) {
        String result = "";
        for (char c : password.toCharArray()) {
            result += (char)(c - 2);
        }
        return result;
    }

    public void addCredential(Scanner sc) {
        System.out.print("Website: ");
        String website = sc.next();

        System.out.print("Username: ");
        String username = sc.next();

        System.out.print("Password: ");
        String password = encrypt(sc.next());

        list.add(new Credential(website, username, password));
        System.out.println("✅ Saved Successfully!");
    }

    public void viewCredentials() {
        if (list.isEmpty()) {
            System.out.println("No saved passwords.");
            return;
        }

        for (Credential c : list) {
            System.out.println("Website: " + c.website);
            System.out.println("Username: " + c.username);
            System.out.println("Password: " + decrypt(c.password));
            System.out.println("-------------------");
        }
    }

    public void searchCredential(Scanner sc) {
        System.out.print("Enter website: ");
        String site = sc.next();

        for (Credential c : list) {
            if (c.website.equalsIgnoreCase(site)) {
                System.out.println("Password: " + decrypt(c.password));
                return;
            }
        }

        System.out.println("Not found.");
    }

    public void deleteCredential(Scanner sc) {
        System.out.print("Enter website to delete: ");
        String site = sc.next();

        list.removeIf(c -> c.website.equalsIgnoreCase(site));
        System.out.println("Deleted if existed.");
    }
}
