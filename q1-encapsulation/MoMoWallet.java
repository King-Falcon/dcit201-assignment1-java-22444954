// Name: Boansi Prince Agyei
// Student ID: 22444954
// Question 1 - Encapsulation

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Invalid Phone Number");
        }
        if (pin == null || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("Invalid Pin");
        }

        this.phoneNumber = phoneNumber;
        this.ownerName = ownerName;
        this.pin = pin;
        this.balance = 0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        } else {
            balance += amount;
        }
        transactionCount++;
        return true;
    }
}