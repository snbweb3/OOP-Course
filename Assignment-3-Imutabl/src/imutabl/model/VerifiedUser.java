package imutabl.model;

public class VerifiedUser extends User {
    private String category;

    public VerifiedUser() {
        super();
        category = "Creator";
    }

    public VerifiedUser(String username, String displayName, String password, String bio, String joined, int followers, String category) {
        super(username, displayName, password, bio, joined, followers);
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getBadge() {
        return "Verified";
    }

    public int getMaxPosts() {
        return 50;
    }

    public String getRole() {
        return "Verified " + category;
    }
}
