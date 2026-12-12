package ua.edu.ucu.apps.orders.payment;

import java.util.regex.Pattern;

/** Pays from a PayPal account that looks like an e-mail address; counts what was charged. */
public class PayPalPaymentStrategy implements Payment {
    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private final boolean validAccount;
    private double charged;

    public PayPalPaymentStrategy(String email) {
        this.validAccount = email != null && EMAIL.matcher(email).matches();
    }

    @Override
    public boolean pay(double amount) {
        if (!validAccount || amount <= 0) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }
}
