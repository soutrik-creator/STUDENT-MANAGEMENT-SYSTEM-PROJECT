package core;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class handling admin registration and login validation.
 * Uses basic loops and standard List structures suitable for first-year explanation.
 */
public class userservice {
    // Database to hold registered admin user profiles
    private List<user> users;

    // Constructor - Initializes the list and registers a default admin user
    public userservice() {
        this.users = new ArrayList<>();
        // Default admin credentials for easy system testing
        registeruser("admin", "admin", "admin@stupro.com");
    }

    /**
     * Registers a new administrator.
     * @param username The chosen login name.
     * @param password The secret password.
     * @param email The contact email address.
     * @return Status message string.
     */
    public String registeruser(String username, String password, String email) {
        // 1. Basic loop checking if username is already taken (case-insensitive)
        for (int i = 0; i < users.size(); i++) {
            user u = users.get(i);
            if (u.getusername().equalsIgnoreCase(username)) {
                return "Username Already Taken Please try Another";
            }
        }

        // 2. Create new user object and add to list
        user newuser = new user(username, password, email);
        users.add(newuser);

        return "Registration Successful";
    }

    /**
     * Performs authentication against the registered users list.
     * @param loginKey Can be either the username or the registered email address.
     * @param password The entered password.
     * @return Status message indicating success or failure.
     */
    public String loginuser(String loginKey, String password) {
        // Basic loop to search for a matching user record
        for (int i = 0; i < users.size(); i++) {
            user u = users.get(i);
            
            // Check if entered key matches username OR email (case-insensitive)
            boolean userOrEmailMatch = u.getusername().equalsIgnoreCase(loginKey) || u.getemail().equalsIgnoreCase(loginKey);
            
            if (userOrEmailMatch) {
                // If username/email matches, verify the password (case-sensitive)
                if (u.getpassword().equals(password)) {
                    return "Login Successful";
                }
            }
        }

        return "Invalid Username or Password";
    }

    /**
     * Returns the full list of registered admin users.
     */
    public List<user> getAllUsers() {
        return this.users;
    }
}
