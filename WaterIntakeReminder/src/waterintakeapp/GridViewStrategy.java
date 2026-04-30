package waterintakeapp;

import java.util.List;

public class GridViewStrategy implements DashboardDisplayStrategy {
    @Override
    public String display(List<WaterIntakeEntry> entries) {
        StringBuilder sb = new StringBuilder();
        for (WaterIntakeEntry entry : entries) {
            String notes = entry.getNotes() != null ? entry.getNotes() : "none";
            sb.append("[Card: Amount: ").append(entry.getAmount()).append("ml, Time: ").append(entry.getTimestamp())
                    .append(", Notes: ").append(notes).append("]\n");
        }
        return sb.toString();
    }
}