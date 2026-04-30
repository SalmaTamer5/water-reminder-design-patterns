package waterintakeapp;

import javax.swing.*;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

public class SignupScreen extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField emailField;
    private JTextField phoneField;
    private JButton signupButton;
    private WaterIntakeApp app;

    public SignupScreen(WaterIntakeApp app) {
        this.app = app;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Add logo (placeholder)
        JLabel logo = new JLabel("Water Intake App");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        logo.setForeground(waterintakeapp.UIConstants.PRIMARY_COLOR);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(logo, gbc);

        // Username
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(waterintakeapp.UIConstants.MAIN_FONT);
        add(usernameLabel, gbc);
        gbc.gridx = 1;
        usernameField = new JTextField(20);
        usernameField.setFont(waterintakeapp.UIConstants.MAIN_FONT);
        add(usernameField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(UIConstants.MAIN_FONT);
        add(passwordLabel, gbc);
        gbc.gridx = 1;
        passwordField = new JPasswordField(20);
        passwordField.setFont(UIConstants.MAIN_FONT);
        add(passwordField, gbc);

        // Email (for show only, requires @)
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(UIConstants.MAIN_FONT);
        add(emailLabel, gbc);
        gbc.gridx = 1;
        emailField = new JTextField(20);
        emailField.setFont(UIConstants.MAIN_FONT);
        emailField.setText("Email must contain @");
        emailField.setForeground(Color.GRAY);
        emailField.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (emailField.getText().equals("Email must contain @")) {
                    emailField.setText("");
                    emailField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (emailField.getText().isEmpty()) {
                    emailField.setText("Email must contain @");
                    emailField.setForeground(Color.GRAY);
                }
            }
        });
        add(emailField, gbc);

        // Phone Number (for show only, numbers only)
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setFont(UIConstants.MAIN_FONT);
        add(phoneLabel, gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(20);
        phoneField.setFont(UIConstants.MAIN_FONT);
        phoneField.setText("Phone: numbers only");
        phoneField.setForeground(Color.GRAY);
        phoneField.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (phoneField.getText().equals("Phone: numbers only")) {
                    phoneField.setText("");
                    phoneField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (phoneField.getText().isEmpty()) {
                    phoneField.setText("Phone: numbers only");
                    phoneField.setForeground(Color.GRAY);
                }
            }
        });

        // Add DocumentFilter to restrict phone field to numbers
        ((AbstractDocument) phoneField.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                if (string == null) return;
                if (string.matches("\\d*")) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                if (text == null) return;
                if (text.matches("\\d*")) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });

        add(phoneField, gbc);

        // Sign Up Button
        gbc.gridx = 1;
        gbc.gridy = 5;
        signupButton = new JButton("Sign Up");
        signupButton.setBackground(UIConstants.PRIMARY_COLOR);
        signupButton.setForeground(Color.WHITE);
        signupButton.setFont(UIConstants.MAIN_FONT);
        add(signupButton, gbc);

        // Validate email field for @ character
        emailField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { updateButtonState(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { updateButtonState(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { updateButtonState(); }

            private void updateButtonState() {
                String emailText = emailField.getText();
                if (emailText.equals("Email must contain @")) {
                    emailText = "";
                }
                signupButton.setEnabled(emailText.contains("@") && !usernameField.getText().trim().isEmpty() && !new String(passwordField.getPassword()).trim().isEmpty());
            }
        });

        signupButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            UserSession session = UserSession.getInstance();
            String emailText = emailField.getText();
            if (emailText.equals("Email must contain @")) {
                emailText = "";
            }
            if (!emailText.contains("@")) {
                JOptionPane.showMessageDialog(this, "Email must contain @ character!");
                return;
            }
            if (session.register(username, password)) {
                JOptionPane.showMessageDialog(this, "Signup successful! Please log in.");
                app.switchToTab("Login");
                // Pre-fill the login screen's username field
                if (app.getLoginScreen() != null) {
                    app.getLoginScreen().setUsernameField(username);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Signup failed! Username may already exist or password is invalid (must be 8+ characters with at least one number).");
            }
        });

        // Initially disable button until fields are valid
        updateButtonState();
    }

    // Getter for username field (if needed by WaterIntakeApp to pre-fill LoginScreen)
    public JTextField getUsernameField() {
        return usernameField;
    }

    private void updateButtonState() {
        String emailText = emailField.getText();
        if (emailText.equals("Email must contain @")) {
            emailText = "";
        }
        signupButton.setEnabled(emailText.contains("@") && !usernameField.getText().trim().isEmpty() && !new String(passwordField.getPassword()).trim().isEmpty());
    }
}