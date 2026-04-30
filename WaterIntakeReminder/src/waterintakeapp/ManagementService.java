package waterintakeapp;

public interface ManagementService {
    void addEntry(WaterIntakeEntry entry);
    void deleteEntry(WaterIntakeEntry entry);
    void editEntry(WaterIntakeEntry oldEntry, WaterIntakeEntry newEntry);
}