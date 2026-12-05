package imutabl.model;

import imutabl.exceptions.InvalidActionException;

public abstract class Account implements Postable {
    protected String username;
    protected String displayName;
    private String password;
    protected String bio;
    protected String joined;
    protected int postCount;
    protected Wallet wallet;

    public Account() {
        username = "guest";
        displayName = "Guest";
        password = "";
        bio = "";
        joined = "";
        postCount = 0;
        wallet = new Wallet();
    }

    public Account(String username, String displayName, String password, String bio, String joined) {
        this.username = username;
        this.displayName = displayName;
        this.password = password;
        this.bio = bio;
        this.joined = joined;
        postCount = 0;
        wallet = new Wallet(displayName, "0x0000", 0);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getJoined() {
        return joined;
    }

    public void setJoined(String joined) {
        this.joined = joined;
    }

    public int getPostCount() {
        return postCount;
    }

    public void setPostCount(int postCount) {
        this.postCount = postCount;
    }

    public Wallet getWallet() {
        return wallet;
    }

    public void setWallet(Wallet wallet) {
        this.wallet = wallet;
    }

    public String getHandle() {
        return "@" + username;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public abstract String getBadge();

    public abstract int getMaxPosts();

    public abstract String getRole();

    public Post createPost(int id, String text) throws InvalidActionException {
        checkText(text);
        checkLimit();
        postCount++;
        TextPost post = new TextPost(id, this, text.trim(), "now");
        return post;
    }

    public Post createPost(int id, String text, String imageName) throws InvalidActionException {
        checkText(text);
        checkLimit();
        postCount++;
        ImagePost post = new ImagePost(id, this, text.trim(), "now", imageName);
        return post;
    }

    private void checkText(String text) throws InvalidActionException {
        if (text == null || text.trim().equalsIgnoreCase("")) {
            throw new InvalidActionException("Post cannot be empty. Write something first.");
        } else if (text.trim().length() > MAX_POST_LENGTH) {
            throw new InvalidActionException("Post is too long. Maximum is " + MAX_POST_LENGTH + " characters, yours is " + text.trim().length() + ".");
        }
    }

    private void checkLimit() throws InvalidActionException {
        if (postCount >= getMaxPosts()) {
            throw new InvalidActionException("You can post only " + getMaxPosts() + " times.");
        }
    }
}
