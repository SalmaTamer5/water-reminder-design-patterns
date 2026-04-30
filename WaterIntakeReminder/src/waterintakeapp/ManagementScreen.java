package waterintakeapp;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class ManagementScreen extends JPanel {
    private JTextField amountField;
    private JTextField timestampField;
    private JTextField notesField;
    private JButton addButton;
    private JButton deleteButton;
    private JButton editButton;
    private JButton backButton;
    private JTable entryTable;
    private DefaultTableModel tableModel;
    private WaterIntakeApp app;
    private JPanel formPanel;
    private JScrollPane tableScrollPane;

    public ManagementScreen(WaterIntakeApp app) {
        this.app = app;
        this.setLayout(new BorderLayout());
        this.formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = 2;
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel amountLabel = new JLabel("Amount (ml):");
        amountLabel.setFont(UIConstants.MAIN_FONT);
        this.formPanel.add(amountLabel, gbc);
        gbc.gridx = 1;
        this.amountField = new JTextField(10);
        this.amountField.setFont(UIConstants.MAIN_FONT);
        this.formPanel.add(this.amountField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel timestampLabel = new JLabel("Timestamp (yyyy-MM-dd HH:mm):");
        timestampLabel.setFont(UIConstants.MAIN_FONT);
        this.formPanel.add(timestampLabel, gbc);
        gbc.gridx = 1;
        this.timestampField = new JTextField(15);
        this.timestampField.setFont(UIConstants.MAIN_FONT);
        this.formPanel.add(this.timestampField, gbc);
        gbc.gridx = 2;
        JButton nowButton = new JButton("Now");
        nowButton.setFont(UIConstants.MAIN_FONT);
        nowButton.setBackground(UIConstants.SECONDARY_COLOR);
        nowButton.addActionListener((e) -> {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            this.timestampField.setText(sdf.format(new Date()));
        });
        this.formPanel.add(nowButton, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel notesLabel = new JLabel("Notes:");
        notesLabel.setFont(UIConstants.MAIN_FONT);
        this.formPanel.add(notesLabel, gbc);
        gbc.gridx = 1;
        this.notesField = new JTextField(15);
        this.notesField.setFont(UIConstants.MAIN_FONT);
        this.formPanel.add(this.notesField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 3;
        this.addButton = new JButton("Add");
        this.addButton.setFont(UIConstants.MAIN_FONT);
        this.addButton.setBackground(UIConstants.PRIMARY_COLOR);
        this.addButton.setForeground(Color.WHITE);
        this.formPanel.add(this.addButton, gbc);
        gbc.gridx = 1;
        this.deleteButton = new JButton("Delete");
        this.deleteButton.setFont(UIConstants.MAIN_FONT);
        this.deleteButton.setBackground(UIConstants.PRIMARY_COLOR);
        this.deleteButton.setForeground(Color.WHITE);
        this.formPanel.add(this.deleteButton, gbc);
        gbc.gridx = 2;
        this.editButton = new JButton("Edit");
        this.editButton.setFont(UIConstants.MAIN_FONT);
        this.editButton.setBackground(UIConstants.PRIMARY_COLOR);
        this.editButton.setForeground(Color.WHITE);
        this.formPanel.add(this.editButton, gbc);
        gbc.gridx = 3; // Fixed: Moved to avoid overlap
        gbc.gridy = 3;
        gbc.weightx = 1.0; // Allow horizontal expansion
        JButton duplicateButton = new JButton("Duplicate");
        duplicateButton.setFont(UIConstants.MAIN_FONT);
        duplicateButton.setBackground(UIConstants.PRIMARY_COLOR);
        duplicateButton.setForeground(Color.WHITE);
        this.formPanel.add(duplicateButton, gbc);
        gbc.weightx = 0.0; // Reset weightx for subsequent components
        gbc.gridx = 0;
        gbc.gridy = 4;
        this.backButton = new JButton("Back to Dashboard");
        this.backButton.setFont(UIConstants.MAIN_FONT);
        this.backButton.setBackground(UIConstants.PRIMARY_COLOR);
        this.backButton.setForeground(Color.WHITE);
        this.backButton.addActionListener((e) -> app.switchToTab("Dashboard"));
        this.formPanel.add(this.backButton, gbc);
        this.tableModel = new DefaultTableModel(new Object[]{"Amount (ml)", "Timestamp", "Notes"}, 0);
        this.entryTable = new JTable(this.tableModel);
        this.entryTable.setFont(UIConstants.MAIN_FONT);
        this.entryTable.setRowHeight(25);
        this.entryTable.setGridColor(UIConstants.PRIMARY_COLOR);
        this.entryTable.setShowGrid(true);
        this.tableScrollPane = new JScrollPane(this.entryTable);
        this.addButton.addActionListener((e) -> {
            try {
                int amount = Integer.parseInt(this.amountField.getText());
                if (amount <= 0) {
                    throw new NumberFormatException("Amount must be positive");
                }
                String timestamp = this.timestampField.getText();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                sdf.parse(timestamp);
                String notes = this.notesField.getText();
                WaterIntakeEntry entry = (new WaterIntakeEntry.WaterIntakeEntryBuilder(amount, timestamp)).notes(notes).build();
                Command addCommand = new AddEntryCommand(app.managementService, entry);
                addCommand.execute();
                this.tableModel.addRow(new Object[]{amount, timestamp, notes});
                JOptionPane.showMessageDialog(this, "Entry added successfully!");
                this.clearFields();
            } catch (NumberFormatException var8) {
                JOptionPane.showMessageDialog(this, "Invalid amount! Enter a positive number.");
            } catch (Exception var9) {
                JOptionPane.showMessageDialog(this, "Invalid timestamp format! Use yyyy-MM-dd HH:mm.");
            }
        });
        this.deleteButton.addActionListener((e) -> {
            int selectedRow = this.entryTable.getSelectedRow();
            if (selectedRow >= 0) {
                String timestamp = (String) this.tableModel.getValueAt(selectedRow, 1);
                WaterIntakeEntry toDelete = app.entries.stream()
                        .filter((entry) -> entry.getTimestamp().equals(timestamp))
                        .findFirst()
                        .orElse(null);
                if (toDelete != null) {
                    app.managementService.deleteEntry(toDelete);
                    this.tableModel.removeRow(selectedRow);
                    JOptionPane.showMessageDialog(this, "Entry deleted successfully!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select an entry to delete.");
            }
        });
        this.editButton.addActionListener((e) -> {
            int selectedRow = this.entryTable.getSelectedRow();
            if (selectedRow >= 0) {
                try {
                    int amount = Integer.parseInt(this.amountField.getText());
                    if (amount <= 0) {
                        throw new NumberFormatException("Amount must be positive");
                    }
                    String timestamp = this.timestampField.getText();
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                    sdf.parse(timestamp);
                    String notes = this.notesField.getText();
                    WaterIntakeEntry oldEntry = app.entries.get(selectedRow);
                    WaterIntakeEntry newEntry = (new WaterIntakeEntry.WaterIntakeEntryBuilder(amount, timestamp)).notes(notes).build();
                    app.managementService.editEntry(oldEntry, newEntry);
                    this.tableModel.setValueAt(amount, selectedRow, 0);
                    this.tableModel.setValueAt(timestamp, selectedRow, 1);
                    this.tableModel.setValueAt(notes, selectedRow, 2);
                    JOptionPane.showMessageDialog(this, "Entry updated successfully!");
                    this.clearFields();
                } catch (NumberFormatException var10) {
                    JOptionPane.showMessageDialog(this, "Invalid amount! Enter a positive number.");
                } catch (Exception var11) {
                    JOptionPane.showMessageDialog(this, "Invalid timestamp format! Use yyyy-MM-dd HH:mm.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select an entry to edit.");
            }
        });
        duplicateButton.addActionListener((e) -> {
            int selectedRow = this.entryTable.getSelectedRow();
            if (selectedRow >= 0) {
                WaterIntakeEntry selectedEntry = app.entries.get(selectedRow);
                WaterIntakeEntry clonedEntry = selectedEntry.clone();
                clonedEntry.setNotes(clonedEntry.getNotes() + " (Copy)");
                Command duplicateCommand = new AddEntryCommand(app.managementService, clonedEntry);
                duplicateCommand.execute();
                this.tableModel.addRow(new Object[]{clonedEntry.getAmount(), clonedEntry.getTimestamp(), clonedEntry.getNotes()});
                JOptionPane.showMessageDialog(this, "Entry added successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Please select an entry to duplicate.");
            }
        });
        this.updateUIState();
    }

    public void updateUIState() {
        UserSession session = UserSession.getInstance();
        boolean hasPermission = session.hasManagementPermission();
        this.removeAll();
        if (!hasPermission) {
            JLabel message = new JLabel("You must be logged in to manage entries!");
            message.setFont(UIConstants.MAIN_FONT);
            message.setHorizontalAlignment(0);
            this.add(message, "Center");
            this.app.switchToTab("Login");
        } else {
            this.tableModel.setRowCount(0);
            for (WaterIntakeEntry entry : this.app.entries) {
                this.tableModel.addRow(new Object[]{entry.getAmount(), entry.getTimestamp(), entry.getNotes()});
            }
            this.add(this.formPanel, "North");
            this.add(this.tableScrollPane, "Center");
        }
        this.revalidate();
        this.repaint();
    }

    private void clearFields() {
        this.amountField.setText("");
        this.timestampField.setText("");
        this.notesField.setText("");
    }
}