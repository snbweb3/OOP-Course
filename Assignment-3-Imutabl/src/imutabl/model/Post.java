package imutabl.model;

import imutabl.exceptions.InvalidActionException;

public abstract class Post implements Likeable, Shareable, Reportable, Tradable, Repliable {
    protected int id;
    protected Account author;
    protected String text;
    protected String time;
    protected int likes;
    protected int shares;
    private int reports;
    private boolean liked;
    private Account owner;
    private boolean forSale;
    private double price;
    private Reply[] replies = new Reply[MAX_REPLIES];
    private int replyCount;

    public Post() {
        id = 0;
        author = null;
        text = "";
        time = "now";
        likes = 0;
        shares = 0;
        reports = 0;
        liked = false;
        owner = null;
        forSale = false;
        price = 0;
        replyCount = 0;
    }

    public Post(int id, Account author, String text, String time) {
        this.id = id;
        this.author = author;
        this.text = text;
        this.time = time;
        likes = 0;
        shares = 0;
        reports = 0;
        liked = false;
        owner = author;
        forSale = false;
        price = 0;
        replyCount = 0;
    }

    public Post(int id, Account author, String text, String time, int likes, int shares) {
        this(id, author, text, time);
        this.likes = likes;
        this.shares = shares;
    }

    public int getId() {
        return id;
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

    public abstract String getType();

    public abstract String getSummary();

    public void like() {
        if (!liked) {
            likes++;
            liked = true;
        }
    }

    public void unlike() {
        if (liked) {
            likes--;
            liked = false;
        }
    }

    public int getLikes() {
        return likes;
    }

    public void receiveLike() {
        likes++;
    }

    public boolean isLiked() {
        return liked;
    }

    public void share() {
        shares++;
    }

    public int getShares() {
        return shares;
    }

    public void report(String reason) throws InvalidActionException {
        if (reason == null || reason.trim().equalsIgnoreCase("")) {
            throw new InvalidActionException("Please give a reason for the report.");
        } else if (reports >= MAX_REPORTS) {
            throw new InvalidActionException("This post already has " + MAX_REPORTS + " reports and is under review.");
        } else {
            reports++;
        }
    }

    public int getReports() {
        return reports;
    }

    public boolean isUnderReview() {
        return reports >= MAX_REPORTS;
    }

    public boolean isForSale() {
        return forSale;
    }

    public double getPrice() {
        return price;
    }

    public Account getOwner() {
        return owner;
    }

    public void setOwner(Account owner) {
        this.owner = owner;
    }

    public boolean isCollected() {
        return owner != author;
    }

    public void putOnSale(double price) throws InvalidActionException {
        if (price < MIN_PRICE) {
            throw new InvalidActionException("Price must be at least " + MIN_PRICE + " ETH.");
        } else {
            this.price = price;
            forSale = true;
        }
    }

    public void takeOffSale() {
        forSale = false;
        price = 0;
    }

    public void addReply(Reply reply) throws InvalidActionException {
        if (reply.getText() == null || reply.getText().trim().equalsIgnoreCase("")) {
            throw new InvalidActionException("Reply cannot be empty.");
        } else if (reply.getText().trim().length() > MAX_REPLY_LENGTH) {
            throw new InvalidActionException("Reply is too long. Maximum is " + MAX_REPLY_LENGTH + " characters.");
        } else if (replyCount >= MAX_REPLIES) {
            throw new InvalidActionException("This post already has " + MAX_REPLIES + " replies.");
        } else {
            replies[replyCount] = reply;
            replyCount++;
        }
    }

    public Reply[] getReplies() {
        Reply[] list = new Reply[replyCount];
        for (int i = 0; i < replyCount; i++) {
            list[i] = replies[i];
        }
        return list;
    }

    public int getReplyCount() {
        return replyCount;
    }

    public boolean contains(String word) {
        return text.toLowerCase().contains(word.toLowerCase());
    }
}
