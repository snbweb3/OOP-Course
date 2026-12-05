package imutabl.model;

public class TextPost extends Post {

    public TextPost() {
        super();
    }

    public TextPost(int id, Account author, String text, String time) {
        super(id, author, text, time);
    }

    public TextPost(int id, Account author, String text, String time, int likes, int shares) {
        super(id, author, text, time, likes, shares);
    }

    public String getType() {
        return "Text";
    }

    public String getSummary() {
        return text;
    }
}
