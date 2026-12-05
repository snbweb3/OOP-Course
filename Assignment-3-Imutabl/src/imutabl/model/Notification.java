package imutabl.model;

public class Notification {
    private String type;
    private String message;
    private String time;
    private boolean read;

    public Notification() {
        type = "info";
        message = "";
        time = "now";
        read = false;
    }

    public Notification(String type, String message, String time) {
        this.type = type;
        this.message = message;
        this.time = time;
        read = false;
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
