package imutabl.model;

import imutabl.exceptions.InvalidActionException;

public abstract class Post implements Likeable, Shareable, Reportable {
    protected int id;
    protected Account author;
    protected String text;
    protected String time;
    protected int likes;
    protected int shares;
    private int reports;
    private boolean liked;

    public Post() {
        id = 0;
        author = null;
        text = "";
        time = "now";
        likes = 0;
        shares = 0;
        reports = 0;
        liked = false;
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

    public boolean contains(String word) {
        return text.toLowerCase().contains(word.toLowerCase());
    }
}
