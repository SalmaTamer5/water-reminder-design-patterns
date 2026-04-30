package waterintakeapp;

public class User {
    private UserState state;

    public User() {
        this.state = new BasicState();
    }

    public String getStatus() {
        return state.getStatus();
    }

    public boolean hasPremiumFeatures() {
        return state.hasPremiumFeatures();
    }

    public void setState(UserState state) {
        this.state = state;
    }
}

interface UserState {
    String getStatus();
    boolean hasPremiumFeatures();
}

class BasicState implements UserState {
    @Override
    public String getStatus() {
        return "Basic";
    }

    @Override
    public boolean hasPremiumFeatures() {
        return false;
    }
}

class PremiumState implements UserState {
    @Override
    public String getStatus() {
        return "Premium";
    }

    @Override
    public boolean hasPremiumFeatures() {
        return true;
    }
}