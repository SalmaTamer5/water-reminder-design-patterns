package waterintakeapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DashboardScreen extends JPanel {
    private JComboBox<String> viewType;
    private JTable listTable;
    private DefaultTableModel listTableModel;
    private JPanel gridPanel;
    private WaterIntakeApp app;
    private JPanel viewPanel;
    private JScrollPane scrollPane;

    public DashboardScreen(WaterIntakeApp app) {
        this.app = app;
        setLayout(new BorderLayout());

        // View selection panel
        viewPanel = new JPanel(new FlowLayout());
        viewPanel.setBackground(Color.WHITE);
        JLabel viewLabel = new JLabel("Select View:");
        viewLabel.setFont(UIConstants.MAIN_FONT);
        viewType = new JComboBox<>(new String[]{"List View", "Grid View"});
        viewType.setFont(UIConstants.MAIN_FONT);
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFont(UIConstants.MAIN_FONT);
        refreshButton.setBackground(UIConstants.SECONDARY_COLOR);
        refreshButton.setForeground(Color.BLACK);
        refreshButton.addActionListener(e -> updateDisplay());

        viewPanel.add(viewLabel);
        viewPanel.add(viewType);
        viewPanel.add(refreshButton);

        // List Table for List View
        listTableModel = new DefaultTableModel(new Object[]{"Amount (ml)", "Timestamp", "Notes"}, 0);
        listTable = new JTable(listTableModel);
        listTable.setFont(UIConstants.MAIN_FONT);
        listTable.setRowHeight(25);
        listTable.setGridColor(UIConstants.PRIMARY_COLOR);
        listTable.setShowGrid(true);

        // Grid Panel for Grid View
        gridPanel = new JPanel(new GridLayout(0, 2, 10, 10)); // 2 columns, dynamic rows, with spacing
        gridPanel.setBackground(Color.WHITE);

        // Initial scroll pane (will switch between list and grid)
        scrollPane = new JScrollPane(listTable);

        // Initially update UI state
        updateUIState();
        viewType.addActionListener(e -> updateDisplay());
    }

    private void updateDisplay() {
        String view = (String) viewType.getSelectedItem();
        UserSession session = UserSession.getInstance();

        // Remove current scroll pane
        remove(scrollPane);

        if (!session.isLoggedIn()) {
            JLabel message = new JLabel("You must be logged in to view the dashboard!");
            message.setFont(UIConstants.MAIN_FONT);
            message.setHorizontalAlignment(SwingConstants.CENTER);
            scrollPane = new JScrollPane(message);
        } else {
            if ("List View".equals(view)) {
                listTableModel.setRowCount(0); // Clear table
                DashboardComponent dashboard = new BasicDashboard(app.entries, new ListViewStrategy());
                if (session.isPremium()) {
                    dashboard = new PremiumDashboardDecorator(dashboard);
                }
                String[] lines = dashboard.getDashboard().split("\n");
                for (String line : lines) {
                    if (line.contains("Amount:")) {
                        String[] parts = line.split(", ");
                        String amount = parts[0].replace("Amount: ", "").replace("ml", "").trim();
                        String timestamp = parts[1].replace("Time: ", "").trim();
                        String notes = parts.length > 2 ? parts[2].replace("Notes: ", "").trim() : "none";
                        listTableModel.addRow(new Object[]{amount, timestamp, notes});
                    }
                }
                if (session.isPremium()) {
                    listTableModel.addRow(new Object[]{"", "", "Premium Analytics: Total Intake Today: 1500ml"});
                }
                scrollPane.setViewportView(listTable);
            } else if ("Grid View".equals(view)) {
                gridPanel.removeAll(); // Clear grid panel
                DashboardComponent dashboard = new BasicDashboard(app.entries, new GridViewStrategy());
                if (session.isPremium()) {
                    dashboard = new PremiumDashboardDecorator(dashboard);
                }
                String[] lines = dashboard.getDashboard().split("\n");
                for (String line : lines) {
                    if (line.contains("[Card:")) {
                        String[] parts = line.replace("[Card: ", "").replace("]", "").split(", ");
                        String amount = parts[0].replace("Amount: ", "").replace("ml", "").trim();
                        String timestamp = parts[1].replace("Time: ", "").trim();
                        String notes = parts.length > 2 ? parts[2].replace("Notes: ", "").trim() : "none";
                        JPanel card = createCardPanel(amount, timestamp, notes);
                        gridPanel.add(card);
                    }
                }
                if (session.isPremium()) {
                    JPanel premiumCard = createCardPanel("", "", "Premium Analytics: Total Intake Today: 1500ml");
                    gridPanel.add(premiumCard);
                }
                scrollPane.setViewportView(new JScrollPane(gridPanel));
            }
        }

        // Add updated scroll pane
        add(viewPanel, BorderLayout.SOUTH);
        add(scrollPane, BorderLayout.CENTER);

        // Refresh the panel
        revalidate();
        repaint();
    }

    private JPanel createCardPanel(String amount, String timestamp, String notes) {
        JPanel card = new JPanel(new GridBagLayout());
        card.setBorder(BorderFactory.createLineBorder(UIConstants.PRIMARY_COLOR, 2));
        card.setBackground(Color.LIGHT_GRAY);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0;
        gbc.gridy = 0;

        if (!amount.isEmpty()) {
            JLabel amountLabel = new JLabel("Amount: " + amount + "ml");
            amountLabel.setFont(UIConstants.MAIN_FONT);
            card.add(amountLabel, gbc);
            gbc.gridy++;
        }
        if (!timestamp.isEmpty()) {
            JLabel timestampLabel = new JLabel("Time: " + timestamp);
            timestampLabel.setFont(UIConstants.MAIN_FONT);
            card.add(timestampLabel, gbc);
            gbc.gridy++;
        }
        if (!notes.isEmpty()) {
            JLabel notesLabel = new JLabel("Notes: " + notes);
            notesLabel.setFont(UIConstants.MAIN_FONT);
            card.add(notesLabel, gbc);
        }

        return card;
    }

    public void updateUIState() {
        UserSession session = UserSession.getInstance();
        boolean isLoggedIn = session.isLoggedIn();

        // Remove all components first
        removeAll();

        if (!isLoggedIn) {
            JLabel message = new JLabel("You must be logged in to view the dashboard!");
            message.setFont(UIConstants.MAIN_FONT);
            message.setHorizontalAlignment(SwingConstants.CENTER);
            scrollPane = new JScrollPane(message);
        } else {
            updateDisplay(); // Refresh with current view type
        }

        // Add components back
        add(viewPanel, BorderLayout.SOUTH);
        add(scrollPane, BorderLayout.CENTER);

        // Refresh the panel
        revalidate();
        repaint();
    }
}