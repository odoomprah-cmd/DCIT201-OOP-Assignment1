// PRAH DANIEL ODOOM
// ID: 22491789
//QUESTION 1 (ENCAPSULATION)

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (!phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Invalid phone number format");
        }
        if (!pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("Invalid PIN format");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionCount++;
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount, String pin) {
        if (amount > 0 && amount <= balance
                && withdrawnToday + amount <= DAILY_LIMIT && this.pin.equals(pin)) {
            balance -= amount;
            withdrawnToday += amount;
            transactionCount++;
            return true;
        }
        return false;
    }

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

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(phoneNumber.length() - 3);
    }
    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to != null && to != this && withdraw(amount, pin) && to.deposit(amount)) {
            return true;
        }
        return false;
    }
    public boolean changePin(String oldPin, String newPin) {
        if (this.pin.equals(oldPin) && newPin.matches("[0-9]{4}")) {
            this.pin = newPin;
            return true;
        }
        return false;
    }
    public String toString() {
        return  ownerName  +  "(" + getMaskedPhone() +"): GHS " + String.format("%.2f", balance);
    }

}
