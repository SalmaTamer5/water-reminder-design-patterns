package waterintakeapp;

import javax.swing.*;
import java.awt.*;

public class LoginScreen extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private WaterIntakeApp app;

    public LoginScreen(WaterIntakeApp app) {
        this.app = app;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Add logo (placeholder)
        JLabel logo = new JLabel(" Water Intake App");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        logo.setForeground(UIConstants.PRIMARY_COLOR);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(logo, gbc);

        // Username
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        usernameField = new JTextField(15);
        usernameField.setFont(UIConstants.MAIN_FONT);
        add(usernameField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        passwordField = new JPasswordField(15);
        passwordField.setFont(UIConstants.MAIN_FONT);
        add(passwordField, gbc);

        // Login Button
        gbc.gridx = 1;
        gbc.gridy = 3;
        loginButton = new JButton("Login");
        loginButton.setBackground(UIConstants.PRIMARY_COLOR);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(UIConstants.MAIN_FONT);
        add(loginButton, gbc);

        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            UserSession session = UserSession.getInstance();
            if (session.login(username, password, false, true)) {
                JOptionPane.showMessageDialog(this, "Logged in as: " + username);
                app.switchToTab("Dashboard");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password!");
            }
        });
    }

    // Method to pre-fill username field after signup
    public void setUsernameField(String username) {
        usernameField.setText(username);
    }
}