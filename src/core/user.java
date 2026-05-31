package core;

/**
 * The user class represents a single user credentials record.
 * Provided directly by the student for their college project.
 */
public class user {

    private String username;
    private String password;
    private String email;

    // Constructor
    public user(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    // Getter methods

    public String getusername() {
        return username;
    }

    public String getpassword() {
        return password;
    }

    public String getemail() {
        return email;
    }
}
