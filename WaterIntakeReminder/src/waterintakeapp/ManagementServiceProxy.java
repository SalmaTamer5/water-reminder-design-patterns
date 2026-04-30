package waterintakeapp;

import java.util.List;
import javax.swing.*;

public class ManagementServiceProxy implements ManagementService {
    private RealManagementService realService;
    private UserSession session;

    public ManagementServiceProxy(List<WaterIntakeEntry> entries, UserSession session) {
        this.realService = new RealManagementService(entries);
        this.session = session;
    }

    @Override
    public void addEntry(WaterIntakeEntry entry) {
        if (session.hasManagementPermission()) {
            realService.addEntry(entry);
        } else {
            JOptionPane.showMessageDialog(null, "Access Denied: Management Permission Required");
        }
    }

    @Override
    public void deleteEntry(WaterIntakeEntry entry) {
        if (session.hasManagementPermission()) {
            realService.deleteEntry(entry);
        } else {
            JOptionPane.showMessageDialog(null, "Access Denied: Management Permission Required");
        }
    }

    @Override
    public void editEntry(WaterIntakeEntry oldEntry, WaterIntakeEntry newEntry) {
        if (session.hasManagementPermission()) {
            realService.editEntry(oldEntry, newEntry);
        } else {
            JOptionPane.showMessageDialog(null, "Access Denied: Management Permission Required");
        }
    }
}