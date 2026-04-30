package waterintakeapp;

import java.util.List;

public class RealManagementService implements ManagementService {
    private List<WaterIntakeEntry> entries;

    public RealManagementService(List<WaterIntakeEntry> entries) {
        this.entries = entries;
    }

    @Override
    public void addEntry(WaterIntakeEntry entry) {
        entries.add(entry);
    }

    @Override
    public void deleteEntry(WaterIntakeEntry entry) {
        entries.remove(entry);
    }

    @Override
    public void editEntry(WaterIntakeEntry oldEntry, WaterIntakeEntry newEntry) {
        int index = entries.indexOf(oldEntry);
        if (index != -1) {
            entries.set(index, newEntry);
        }
    }
}