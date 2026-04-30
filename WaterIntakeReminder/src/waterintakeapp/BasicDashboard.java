package waterintakeapp;

import java.util.List;

public class BasicDashboard implements DashboardComponent {
    private List<WaterIntakeEntry> entries;
    private DashboardDisplayStrategy strategy;

    public BasicDashboard(List<WaterIntakeEntry> entries, DashboardDisplayStrategy strategy) {
        this.entries = entries;
        this.strategy = strategy;
    }

    @Override
    public String getDashboard() {
        return strategy.display(entries);
    }
}