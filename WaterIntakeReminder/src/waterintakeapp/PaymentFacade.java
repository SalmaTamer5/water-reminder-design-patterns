package waterintakeapp;

import javax.swing.*;

public class PaymentFacade {
    public void processPayment(String method, double amount) {
        if (method.equals("CreditCard")) {
            JOptionPane.showMessageDialog(null, "Processed CreditCard payment of $" + amount);
        } else if (method.equals("PayPal")) {
            JOptionPane.showMessageDialog(null, "Processed PayPal payment of $" + amount);
        }
    }
}