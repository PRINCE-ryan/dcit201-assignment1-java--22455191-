// Acheampong Prince Ryan   22455191   Q1

public class MoMoWallet{

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    
public MoMoWallet(String ownerName, String phoneNumber, String pin) {

    // Checking for correctness of the phone number
    if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
        throw new IllegalArgumentException(
            "Phone number must be 10 digits starting with 0"
        );
    }

    // Checking for correctness of the pin
    if (pin == null || !pin.matches("\\d{4}")) {
        throw new IllegalArgumentException(
            "PIN must contain exactly 4 digits"
        );
    }

    // Initialize wallet information
    this.ownerName = ownerName;
    this.phoneNumber = phoneNumber;
    this.pin = pin;

    // Initialize balance and transaction information
    this.balance = 0.0;
    this.withdrawnToday = 0.0;
    this.transactionCount = 0;
}

 // 1. Deposit money
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }

        balance += amount;
        transactionCount++;

        return true;
    }
// 2. Withdraw money
    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }

        if (amount <= 0 || amount > balance) {
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }

    // 3. Transfer money
    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }

        if (withdraw(amount, pin)) {
            if (to.deposit(amount)) {
                return true;
            }
        }

        return false;
    }

    // 4. Change PIN
    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin)) {
            return false;
        }

        if (newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }

        this.pin = newPin;
        return true;
    }

    // 5. Getters only
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    // 6. Mask phone number
    public String getMaskedPhone() {
        if (phoneNumber == null || phoneNumber.length() < 7) {
            return "Invalid phone number";
        }

        return phoneNumber.substring(0, 3)
                + "****"
                + phoneNumber.substring(phoneNumber.length() - 3);
    }

    // 7. Override toString()
    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}
    