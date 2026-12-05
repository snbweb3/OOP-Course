package imutabl.exceptions;

public class InvalidActionException extends Exception {

    public InvalidActionException() {
        super("This action is not allowed");
    }

    public InvalidActionException(String message) {
        super(message);
    }
}
