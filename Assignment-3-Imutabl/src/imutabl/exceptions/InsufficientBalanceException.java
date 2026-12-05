package imutabl.exceptions;

public class InsufficientBalanceException extends Exception {
    private double amount;
    private double balance;

    public InsufficientBalanceException() {
        super("Insufficient balance");
        amount = 0;
        balance = 0;
    }

    public InsufficientBalanceException(double amount, double balance) {
        super("Insufficient balance. You tried to send " + amount + " ETH but you only have " + balance + " ETH");
        this.amount = amount;
        this.balance = balance;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalance() {
        return balance;
    }
}
