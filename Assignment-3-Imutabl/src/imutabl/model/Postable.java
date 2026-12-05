package imutabl.model;

import imutabl.exceptions.InvalidActionException;

public interface Postable {
    int MAX_POST_LENGTH = 280;

    Post createPost(int id, String text) throws InvalidActionException;

    Post createPost(int id, String text, String imageName) throws InvalidActionException;
}
