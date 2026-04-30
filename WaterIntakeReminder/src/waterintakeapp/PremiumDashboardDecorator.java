package waterintakeapp;

import java.util.List;

public class
PremiumDashboardDecorator implements DashboardComponent {
    private DashboardComponent dashboard;

    public PremiumDashboardDecorator(DashboardComponent dashboard) {
        this.dashboard = dashboard;
    }

    @Override
    public String getDashboard() {
        return dashboard.getDashboard() + "\nPremium Analytics: Total Intake Today: 1500ml";
    }
}