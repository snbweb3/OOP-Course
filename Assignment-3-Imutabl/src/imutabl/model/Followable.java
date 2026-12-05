package imutabl.model;

import imutabl.exceptions.InvalidActionException;

public interface Followable {
    int MAX_FOLLOWING = 50;

    void follow(User other) throws InvalidActionException;

    void unfollow(User other);

    boolean isFollowing(User other);

    int getFollowers();

    int getFollowing();
}
