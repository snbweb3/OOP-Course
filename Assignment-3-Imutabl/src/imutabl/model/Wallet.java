package imutabl.model;

import imutabl.exceptions.InsufficientBalanceException;

public class Wallet implements Payable, Trackable {
    private String ownerName;
    private String address;
    private double balance;
    private Transaction[] history = new Transaction[MAX_HISTORY];
    private int historyCount;

    public Wallet() {
        ownerName = "";
        address = "0x0000";
        balance = 0;
        historyCount = 0;
    }

    public Wallet(String ownerName, String address, double balance) {
        this.ownerName = ownerName;
        this.address = address;
        this.balance = balance;
        historyCount = 0;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getShortAddress() {
        if (address.length() > 10) {
            return address.substring(0, 6) + "..." + address.substring(address.length() - 4);
        } else {
            return address;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public static double round(double value) {
        return Math.round(value * 10000) / 10000.0;
    }

    public void send(Wallet receiver, double amount) throws InsufficientBalanceException {
        if (amount < MIN_AMOUNT) {
            throw new IllegalArgumentException("Amount must be at least " + MIN_AMOUNT + " ETH.");
        } else if (amount > balance) {
            throw new InsufficientBalanceException(round(amount), round(balance));
        } else {
            balance = round(balance - amount);
            receiver.receive(ownerName, amount);
            addHistory(new Transaction(TYPE_SENT, receiver.getOwnerName(), amount, "now"));
        }
    }

    public void tip(Wallet receiver, double amount) throws InsufficientBalanceException {
        send(receiver, amount);
    }

    public void receive(String senderName, double amount) {
        balance = round(balance + amount);
        addHistory(new Transaction(TYPE_RECEIVED, senderName, amount, "now"));
    }

    public void addHistory(Transaction transaction) {
        if (historyCount < MAX_HISTORY) {
            for (int i = historyCount; i > 0; i--) {
                history[i] = history[i - 1];
            }
            history[0] = transaction;
            historyCount++;
        }
    }

    public Transaction[] getHistory() {
        return history;
    }

    public int getHistoryCount() {
        return historyCount;
    }
}
