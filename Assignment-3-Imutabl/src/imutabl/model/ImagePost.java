package imutabl.model;

public class ImagePost extends Post {
    private String imageName;

    public ImagePost() {
        super();
        imageName = "";
    }

    public ImagePost(int id, Account author, String text, String time, String imageName) {
        super(id, author, text, time);
        this.imageName = imageName;
    }

    public ImagePost(int id, Account author, String text, String time, int likes, int shares, String imageName) {
        super(id, author, text, time, likes, shares);
        this.imageName = imageName;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public String getType() {
        return "Image";
    }

    public String getSummary() {
        return "[Image: " + imageName + "] " + text;
    }

    public boolean contains(String word) {
        return super.contains(word) || imageName.toLowerCase().contains(word.toLowerCase());
    }
}
