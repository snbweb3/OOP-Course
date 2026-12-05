package imutabl.model;

public class Transaction {
    private String type;
    private String otherName;
    private double amount;
    private String time;

    public Transaction() {
        type = "";
        otherName = "";
        amount = 0;
        time = "now";
    }

    public Transaction(String type, String otherName, double amount, String time) {
        this.type = type;
        this.otherName = otherName;
        this.amount = amount;
        this.time = time;
    }

    public String getType() {
        return type;
    }

    public String getOtherName() {
        return otherName;
    }

    public double getAmount() {
        return amount;
    }

    public String getTime() {
        return time;
    }
}
