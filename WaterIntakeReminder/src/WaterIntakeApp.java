package waterintakeapp;

import javax.swing.*;
import java.awt.*;

public class WaterIntakeApp extends JFrame {
    protected java.util.List<WaterIntakeEntry> entries = new java.util.ArrayList<>();
    protected User user = new User();
    protected PaymentFacade paymentFacade = new PaymentFacade();
    protected ManagementService managementService;
    private JTabbedPane tabbedPane;
    private SignupScreen signupPanel;
    private LoginScreen loginPanel;
    private DashboardScreen dashboardPanel;
    private ManagementScreen managementPanel;
    private HistoryScreen historyPanel;
    private SubscriptionScreen subscriptionPanel;

    public WaterIntakeApp() {
        managementService = new ManagementServiceProxy(entries, UserSession.getInstance());
        setTitle("Water Intake Reminder App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(UIConstants.WINDOW_WIDTH, UIConstants.WINDOW_HEIGHT);
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();
        signupPanel = new SignupScreen(this);
        loginPanel = new LoginScreen(this);
        dashboardPanel = new DashboardScreen(this);
        managementPanel = new ManagementScreen(this);
        historyPanel = new HistoryScreen(this);
        subscriptionPanel = new SubscriptionScreen(this);

        // Add all tabs
        tabbedPane.addTab("Signup", signupPanel);
        tabbedPane.addTab("Login", loginPanel);
        tabbedPane.addTab("Dashboard", dashboardPanel);
        tabbedPane.addTab("Manage Entries", managementPanel);
        tabbedPane.addTab("History Logs", historyPanel);
        tabbedPane.addTab("Upgrade to Premium", subscriptionPanel);

        // Add tab selection listener to enforce login requirement
        tabbedPane.addChangeListener(e -> {
            Component selectedComponent = tabbedPane.getSelectedComponent();
            UserSession session = UserSession.getInstance();

            // Allow access to Signup and Login tabs without login
            if (selectedComponent == signupPanel || selectedComponent == loginPanel) {
                return; // No restriction
            }

            // Check if user is logged in for other tabs
            if (!session.isLoggedIn()) {
                JOptionPane.showMessageDialog(this, "You must be logged in to access this feature!");
                tabbedPane.setSelectedComponent(loginPanel);
                return;
            }

            // Update UI for specific screens
            if (selectedComponent == managementPanel) {
                managementPanel.updateUIState();
            } else if (selectedComponent == dashboardPanel) {
                dashboardPanel.updateUIState();
            } else if (selectedComponent == historyPanel) {
                historyPanel.updateUIState();
            } else if (selectedComponent == subscriptionPanel) {
                subscriptionPanel.updateUIState();
            }
        });

        // Initially show Login tab
        tabbedPane.setSelectedIndex(1);

        add(tabbedPane);
        setVisible(true);
    }

    public void switchToTab(String tabName) {
        int index = -1;
        if ("Signup".equals(tabName)) index = tabbedPane.indexOfComponent(signupPanel);
        else if ("Login".equals(tabName)) index = tabbedPane.indexOfComponent(loginPanel);
        else if ("Dashboard".equals(tabName)) index = tabbedPane.indexOfComponent(dashboardPanel);
        else if ("Manage Entries".equals(tabName)) index = tabbedPane.indexOfComponent(managementPanel);
        else if ("History Logs".equals(tabName)) index = tabbedPane.indexOfComponent(historyPanel);
        else if ("Upgrade to Premium".equals(tabName)) index = tabbedPane.indexOfComponent(subscriptionPanel);
        if (index != -1) {
            tabbedPane.setSelectedIndex(index);
        } else {
            System.err.println("Tab " + tabName + " not found!");
        }
    }

    public LoginScreen getLoginScreen() {
        return loginPanel;
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(WaterIntakeApp::new);
    }
}