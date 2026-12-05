package imutabl.model;

import imutabl.exceptions.InvalidActionException;

public interface Repliable {
    int MAX_REPLIES = 10;
    int MAX_REPLY_LENGTH = 120;

    void addReply(Reply reply) throws InvalidActionException;

    Reply[] getReplies();

    int getReplyCount();
}
