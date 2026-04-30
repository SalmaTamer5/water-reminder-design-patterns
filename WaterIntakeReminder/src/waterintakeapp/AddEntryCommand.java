package waterintakeapp;

public class AddEntryCommand implements Command {
    private ManagementService managementService;
    private WaterIntakeEntry entry;

    public AddEntryCommand(ManagementService managementService, WaterIntakeEntry entry) {
        this.managementService = managementService;
        this.entry = entry;
    }

    @Override
    public void execute() {
        managementService.addEntry(entry);
    }
}