package imutabl.model;

public class Reply {
    private Account author;
    private String text;
    private String time;

    public Reply() {
        author = null;
        text = "";
        time = "now";
    }

    public Reply(Account author, String text, String time) {
        this.author = author;
        this.text = text;
        this.time = time;
    }

    public Account getAuthor() {
        return author;
    }

    public void setAuthor(Account author) {
        this.author = author;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
