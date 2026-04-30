package waterintakeapp;

import javax.swing.*;
import java.awt.*;

public class HistoryScreen extends JPanel {
    private JTextArea historyArea;
    private WaterIntakeApp app;
    private JButton refreshButton;
    private JLabel headerLabel;
    private JScrollPane historyScrollPane;

    public HistoryScreen(WaterIntakeApp app) {
        this.app = app;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        // Header
        headerLabel = new JLabel("Water Intake History");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        headerLabel.setForeground(UIConstants.PRIMARY_COLOR);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(headerLabel, gbc);

        // History Area
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        historyArea = new JTextArea(15, 40);
        historyArea.setFont(UIConstants.MAIN_FONT);
        historyArea.setEditable(false);
        historyScrollPane = new JScrollPane(historyArea);
        add(historyScrollPane, gbc);

        // Refresh Button
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.NONE;
        refreshButton = new JButton("Refresh");
        refreshButton.setFont(UIConstants.MAIN_FONT);
        refreshButton.setBackground(UIConstants.SECONDARY_COLOR);
        refreshButton.addActionListener(e -> updateHistory());
        add(refreshButton, gbc);

        // Back Button
        gbc.gridx = 0;
        gbc.gridy = 2;
        JButton backButton = new JButton("Back to Dashboard");
        backButton.setFont(UIConstants.MAIN_FONT);
        backButton.setBackground(UIConstants.PRIMARY_COLOR);
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(e -> app.switchToTab("Dashboard"));
        add(backButton, gbc);

        // Initially update UI state
        updateUIState();
    }

    private void updateHistory() {
        historyArea.setText("");
        for (WaterIntakeEntry entry : app.entries) {
            historyArea.append("Amount: " + entry.getAmount() + "ml, Time: " + entry.getTimestamp() + ", Notes: " + (entry.getNotes() != null ? entry.getNotes() : "none") + "\n");
        }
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
            JLabel message = new JLabel("You must be logged in to view history logs!");
            message.setFont(UIConstants.MAIN_FONT);
            message.setHorizontalAlignment(SwingConstants.CENTER);
            add(message, gbc);
        } else {
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10, 10, 10, 10);
            gbc.fill = GridBagConstraints.BOTH;
            gbc.weightx = 1.0;
            gbc.weighty = 1.0;

            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 2;
            add(headerLabel, gbc);

            gbc.gridy = 1;
            gbc.gridwidth = 2;
            add(historyScrollPane, gbc);

            gbc.gridy = 2;
            gbc.gridwidth = 1;
            gbc.gridx = 1;
            gbc.fill = GridBagConstraints.NONE;
            add(refreshButton, gbc);

            gbc.gridx = 0;
            JButton backButton = new JButton("Back to Dashboard");
            backButton.setFont(UIConstants.MAIN_FONT);
            backButton.setBackground(UIConstants.PRIMARY_COLOR);
            backButton.setForeground(Color.WHITE);
            backButton.addActionListener(e -> app.switchToTab("Dashboard"));
            add(backButton, gbc);

            updateHistory(); // Refresh the history data
        }

        // Refresh the panel
        revalidate();
        repaint();
    }
}