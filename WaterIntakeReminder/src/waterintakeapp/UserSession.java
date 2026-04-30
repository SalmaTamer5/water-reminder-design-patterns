package waterintakeapp;

import java.util.HashMap;
import java.util.Map;

public class UserSession {
    private static UserSession instance;
    private String username;
    private boolean isPremium;
    private boolean isLoggedIn;
    private Map<String, String> userCredentials;

    private UserSession() {
        this.username = null;
        this.isPremium = false;
        this.isLoggedIn = false;
        this.userCredentials = new HashMap<>();
        // Add a default user for testing
        userCredentials.put("testUser", "password123");
    }

    public static UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;
    }

    public boolean register(String username, String password) {
        // Check for null or empty username/password
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            return false;
        }
        // Check if username already exists
        if (userCredentials.containsKey(username)) {
            return false; // Username already exists
        }
        // New password validation: at least 8 characters, must contain a number
        if (password.length() < 8) {
            return false; // Password too short
        }
        if (!password.matches(".*\\d.*")) {
            return false; // Password must contain at least one number
        }
        userCredentials.put(username, password);
        return true;
    }

    public boolean login(String username, String password, boolean isPremium, boolean isLoggedIn) {
        if (!userCredentials.containsKey(username) || !userCredentials.get(username).equals(password)) {
            return false;
        }
        this.username = username;
        this.isPremium = isPremium;
        this.isLoggedIn = isLoggedIn;
        return true;
    }

    public boolean hasManagementPermission() {
        return isLoggedIn; // Permission granted if user is logged in
    }

    public String getUsername() {
        return username;
    }

    public boolean isPremium() {
        return isPremium;
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public void logout() {
        this.username = null;
        this.isPremium = false;
        this.isLoggedIn = false;
    }
}