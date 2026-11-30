package instagram.core;

public abstract class InstagramPost {
    private String name;
    protected String caption;
    protected int likes;
    protected int shares;

    public InstagramPost(String name, String caption, int likes, int shares) {
        this.name = name;
        this.caption = caption;
        this.likes = likes;
        this.shares = shares;
    }

    public abstract double calculateEng();
    public abstract boolean validPost();

    public String getName() {
        return name;
    }

    public void display() {
        System.out.println("User: " + name + " Caption: " + caption);
        System.out.println("Likes: " + likes + " Shares: " + shares);
    }

    public void resetEngagement() {
        likes = 0;
        shares = 0;
        System.out.println("Engagement reset for " + name);
    }
}
