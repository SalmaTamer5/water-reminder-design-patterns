package waterintakeapp;

import javax.swing.*;
import java.awt.*;

public class SubscriptionScreen extends JPanel {
    private JComboBox<String> paymentMethod;
    private JButton upgradeButton;
    private WaterIntakeApp app;
    private JLabel headerLabel;
    private JButton backButton;

    public SubscriptionScreen(WaterIntakeApp app) {
        this.app = app;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Header
        headerLabel = new JLabel("Upgrade to Premium Membership");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        headerLabel.setForeground(UIConstants.PRIMARY_COLOR);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(headerLabel, gbc);

        // Payment Method
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel paymentLabel = new JLabel("Payment Method:");
        paymentLabel.setFont(UIConstants.MAIN_FONT);
        add(paymentLabel, gbc);
        gbc.gridx = 1;
        paymentMethod = new JComboBox<>(new String[]{"CreditCard", "PayPal"});
        paymentMethod.setFont(UIConstants.MAIN_FONT);
        add(paymentMethod, gbc);

        // Upgrade Button
        gbc.gridx = 1;
        gbc.gridy = 2;
        upgradeButton = new JButton("Upgrade Now - $9.99");
        upgradeButton.setFont(UIConstants.MAIN_FONT);
        upgradeButton.setBackground(UIConstants.PRIMARY_COLOR);
        upgradeButton.setForeground(Color.WHITE);
        add(upgradeButton, gbc);

        // Back Button
        gbc.gridx = 0;
        gbc.gridy = 3;
        backButton = new JButton("Back to Dashboard");
        backButton.setFont(UIConstants.MAIN_FONT);
        backButton.setBackground(UIConstants.PRIMARY_COLOR);
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(e -> app.switchToTab("Dashboard"));
        add(backButton, gbc);

        upgradeButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Confirm payment of $9.99 via " + paymentMethod.getSelectedItem() + "?",
                    "Confirm Upgrade",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String method = (String) paymentMethod.getSelectedItem();
                app.paymentFacade.processPayment(method, 9.99);
                app.user.setState(new PremiumState());
                JOptionPane.showMessageDialog(this, "Successfully upgraded to Premium!");
                app.switchToTab("Dashboard");
            }
        });

        // Initially update UI state
        updateUIState();
    }

    public void updateUIState() {
        UserSession session = UserSession.getInstance();
        boolean isLoggedIn = session.isLoggedIn();

        // Remove all components first
        removeAll();

        if (!isLoggedIn) {
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10, 10, 10, 10);
            gbc.gridx = 0;
            gbc.gridy = 0;
            JLabel message = new JLabel("You must be logged in to upgrade to premium!");
            message.setFont(UIConstants.MAIN_FONT);
            message.setHorizontalAlignment(SwingConstants.CENTER);
            add(message, gbc);
        } else {
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10, 10, 10, 10);

            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 2;
            add(headerLabel, gbc);

            gbc.gridwidth = 1;
            gbc.gridx = 0;
            gbc.gridy = 1;
            JLabel paymentLabel = new JLabel("Payment Method:");
            paymentLabel.setFont(UIConstants.MAIN_FONT);
            add(paymentLabel, gbc);
            gbc.gridx = 1;
            add(paymentMethod, gbc);

            gbc.gridx = 1;
            gbc.gridy = 2;
            add(upgradeButton, gbc);

            gbc.gridx = 0;
            gbc.gridy = 3;
            add(backButton, gbc);
        }

        // Refresh the panel
        revalidate();
        repaint();
    }
}