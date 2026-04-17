package service;

import model.User;
import util.FileUtil;

import java.util.List;

/*
 * Handles authentication logic:
 * - Register
 * - Login
 */
public class AuthService {

    private final String USER_FILE = "data/users.txt";

    /*
     * REGISTER METHOD
     * Save user to file
     */
    public void register(User user) {

    // Read existing users
    List<String> users = FileUtil.readAll(USER_FILE);

    // Check if email already exists
    for (String line : users) {
        String[] parts = line.split(",");
        String existingEmail = parts[2];

        if (existingEmail.equals(user.getEmail())) {
            System.out.println("Email already exists. Try login.");
            return;
        }
    }

    // If not found → register
    FileUtil.writeLine(USER_FILE, user.toString());

    System.out.println("User registered successfully!");
}

    /*
     * LOGIN METHOD
     * Check email & password
     */
    public User login(String email, String password) {

        // Read all users from file
        List<String> users = FileUtil.readAll(USER_FILE);

        // Loop through each line
        for (String line : users) {

            // Split by comma
            String[] parts = line.split(",");

            // parts:
            // 0 = id
            // 1 = name
            // 2 = email
            // 3 = password
            // 4 = role

            String fileEmail = parts[2];
            String filePassword = parts[3];

            // Check match
            if (fileEmail.equals(email) && filePassword.equals(password)) {

                // Convert back to User object
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                String role = parts[4];

                User user = new User(id, name, fileEmail, filePassword, role);

                System.out.println("Login successful!");

                return user;
            }
        }

        System.out.println("Invalid email or password.");
        return null;
    }
}