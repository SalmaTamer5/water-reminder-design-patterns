package waterintakeapp;

public class LegacyLogSystem implements ExternalLogSystem {
    @Override
    public String getLogs() {
        return "Legacy Log: 200ml at 10:00 AM";
    }
}