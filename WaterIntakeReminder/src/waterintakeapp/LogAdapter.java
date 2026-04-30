package waterintakeapp;

import java.util.List;

public class LogAdapter implements ExternalLogSystem {
    private ExternalLogSystem legacySystem;
    private List<WaterIntakeEntry> entries;

    public LogAdapter(ExternalLogSystem legacySystem, List<WaterIntakeEntry> entries) {
        this.legacySystem = legacySystem;
        this.entries = entries;
    }

    @Override
    public String getLogs() {
        return legacySystem.getLogs();
    }

    public String getAdaptedLogs() {
        StringBuilder sb = new StringBuilder(legacySystem.getLogs());
        for (WaterIntakeEntry entry : entries) {
            sb.append(", Adapted Log: ").append(entry.getAmount()).append("ml at ").append(entry.getTimestamp());
        }
        return sb.toString();
    }
}