package imutabl.model;

import imutabl.exceptions.InvalidActionException;

public class User extends Account implements Reportable, Blockable, Followable {
    protected int followers;
    private User[] followingList = new User[MAX_FOLLOWING];
    private int followingCount;
    private int reports;
    private boolean blocked;

    public User() {
        super();
        followers = 0;
        followingCount = 0;
        reports = 0;
        blocked = false;
    }

    public User(String username, String displayName, String password, String bio, String joined, int followers) {
        super(username, displayName, password, bio, joined);
        this.followers = followers;
        followingCount = 0;
        reports = 0;
        blocked = false;
    }

    public String getBadge() {
        return "";
    }

    public int getMaxPosts() {
        return 20;
    }

    public String getRole() {
        return "Member";
    }

    public void follow(User other) throws InvalidActionException {
        if (other == this) {
            throw new InvalidActionException("You cannot follow yourself.");
        } else if (isFollowing(other)) {
            throw new InvalidActionException("You already follow " + other.getHandle() + ".");
        } else if (other.isBlocked()) {
            throw new InvalidActionException(other.getHandle() + " is blocked.");
        } else if (followingCount >= MAX_FOLLOWING) {
            throw new InvalidActionException("You can follow only " + MAX_FOLLOWING + " accounts.");
        } else {
            followingList[followingCount] = other;
            followingCount++;
            other.followers++;
        }
    }

    public void unfollow(User other) {
        for (int i = 0; i < followingCount; i++) {
            if (followingList[i] == other) {
                for (int j = i; j < followingCount - 1; j++) {
                    followingList[j] = followingList[j + 1];
                }
                followingCount--;
                followingList[followingCount] = null;
                other.followers--;
                break;
            }
        }
    }

    public boolean isFollowing(User other) {
        for (int i = 0; i < followingCount; i++) {
            if (followingList[i] == other) {
                return true;
            }
        }
        return false;
    }

    public int getFollowers() {
        return followers;
    }

    public void setFollowers(int followers) {
        this.followers = followers;
    }

    public int getFollowing() {
        return followingCount;
    }

    public void report(String reason) throws InvalidActionException {
        if (reason == null || reason.trim().equalsIgnoreCase("")) {
            throw new InvalidActionException("Please give a reason for the report.");
        } else if (reports >= MAX_REPORTS) {
            throw new InvalidActionException(getHandle() + " is already under review.");
        } else {
            reports++;
            if (reports >= MAX_REPORTS) {
                block();
            }
        }
    }

    public int getReports() {
        return reports;
    }

    public boolean isUnderReview() {
        return reports >= MAX_REPORTS;
    }

    public void block() {
        blocked = true;
    }

    public void unblock() {
        blocked = false;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public String getStatus() {
        if (blocked) {
            return STATUS_BLOCKED;
        } else {
            return STATUS_ACTIVE;
        }
    }
}
