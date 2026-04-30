package waterintakeapp;

public class WaterIntakeEntry implements Cloneable {
    private int amount;
    private String timestamp;
    private String notes;

    private WaterIntakeEntry(int amount, String timestamp) {
        this.amount = amount;
        this.timestamp = timestamp;
        this.notes = "";
    }

    public int getAmount() {
        return amount;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public WaterIntakeEntry clone() {
        try {
            return (WaterIntakeEntry) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone not supported", e);
        }
    }

    public static class WaterIntakeEntryBuilder {
        private int amount;
        private String timestamp;
        private String notes;

        public WaterIntakeEntryBuilder(int amount, String timestamp) {
            this.amount = amount;
            this.timestamp = timestamp;
            this.notes = "";
        }

        public WaterIntakeEntryBuilder notes(String notes) {
            this.notes = notes;
            return this;
        }

        public WaterIntakeEntry build() {
            WaterIntakeEntry entry = new WaterIntakeEntry(amount, timestamp);
            entry.setNotes(notes);
            return entry;
        }
    }
}