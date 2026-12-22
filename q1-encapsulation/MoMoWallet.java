// Name: ADZINYO VICTORIA
// Student ID: 22461089
// Question: 1
public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("Invalid PIN");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
    }

    public boolean deposit(double amount) {

        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;

    }
}
