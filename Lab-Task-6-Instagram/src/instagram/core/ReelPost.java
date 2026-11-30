package instagram.core;

import instagram.rules.Shareable;

public class ReelPost extends MediaPost implements Shareable {
    private int duration;
    private boolean copyright;

    public ReelPost(String name, String caption, int likes, int shares, int views, int duration, boolean copyright) {
        super(name, caption, likes, shares, views);
        this.duration = duration;
        this.copyright = copyright;
    }

    @Override
    public double calculateEng() {
        return Math.min(likes, maxLikes) * 2 + shares * 3 + views * 0.1;
    }

    @Override
    public boolean validPost() {
        return super.validPost() && duration >= 1 && duration <= 90 && copyright;
    }

    @Override
    public void like() {
        if (likes < maxLikes) {
            likes++;
            System.out.println(getName() + " liked the reel");
        } else {
            System.out.println("Likes limit reached");
        }
    }

    @Override
    public void share() {
        if (validPost() && shares < maxShares) {
            shares++;
            System.out.println("Reel shared by " + getName());
        } else {
            System.out.println("Cannot share this reel");
        }
    }

    public boolean checkPromotion() {
        return validPost() && calculateEng() >= 1000;
    }

    public int getDuration() {
        return duration;
    }

    public void setCopyright(boolean status) {
        copyright = status;
        System.out.println("Copyright set to " + status);
    }

    public boolean isViral() {
        return calculateEng() > 5000;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Views: " + views + " Duration: " + duration);
        System.out.println("Valid: " + validPost() + " Promotion: " + checkPromotion());
        System.out.println("Viral: " + isViral());
    }
}
