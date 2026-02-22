public class Credential {

    String website;
    String username;
    String password;

    public Credential(String website, String username, String password) {
        this.website = website;
        this.username = username;
        this.password = password;
    }

    public void display() {
        System.out.println("Website: " + website);
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        System.out.println("---------------------");
    }
}
