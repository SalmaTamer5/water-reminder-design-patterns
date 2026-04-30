package waterintakeapp;

import java.util.List;

public interface DashboardDisplayStrategy {
    String display(List<WaterIntakeEntry> entries);
}