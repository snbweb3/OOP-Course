package imutabl.model;

public class Notification {
    private Account recipient;
    private String type;
    private String message;
    private String time;
    private boolean read;

    public Notification() {
        recipient = null;
        type = "info";
        message = "";
        time = "now";
        read = false;
    }

    public Notification(Account recipient, String type, String message, String time) {
        this.recipient = recipient;
        this.type = type;
        this.message = message;
        this.time = time;
        read = false;
    }

    public Account getRecipient() {
        return recipient;
    }

    public void setRecipient(Account recipient) {
        this.recipient = recipient;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }
}
