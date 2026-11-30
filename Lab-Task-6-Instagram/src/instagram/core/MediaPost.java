package instagram.core;

public class MediaPost extends InstagramPost {
    protected int views;

    public MediaPost(String name, String caption, int likes, int shares, int views) {
        super(name, caption, likes, shares);
        this.views = views;
    }

    @Override
    public double calculateEng() {
        return likes * 1.5 + shares * 2 + views * 0.05;
    }

    @Override
    public boolean validPost() {
        return caption != null && !caption.trim().isEmpty() && caption.length() <= 150;
    }

    public void displayMedia() {
        super.display();
        System.out.println("Views: " + views);
    }

    public void addView() {
        views++;
        System.out.println("View added. Total views: " + views);
    }
}
